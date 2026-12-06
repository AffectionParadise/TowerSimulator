package net.doge.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import net.doge.constant.StorageKey;
import net.doge.constant.TrickType;
import net.doge.data.ItemData;

import java.util.*;

@Data
@AllArgsConstructor
public class Trick {
    // 类型
    private TrickType type;
    // 期望物品
    private Item itemExpected;
    // 期望数量
    private int numExpected;
    // 奖励物品
    private Item itemRewarded;
    // 扣除开盒成本前的奖励数量
    private int numRewarded;
    // 是否通过
    private boolean accepted;
    // 选择的物品
    private Item itemChosen;
    // 已完成的符合要求的开盒次数
    private long openedCount;

    public Trick(TrickType type, Item itemExpected, int numExpected, Item itemRewarded, int numRewarded) {
        this.type = type;
        this.itemExpected = itemExpected;
        this.numExpected = numExpected;
        this.itemRewarded = itemRewarded;
        this.numRewarded = numRewarded;
    }

    public String getTitle() {
        return getTitlePrefix() + type.getName();
    }

    public String getTitlePrefix() {
        return String.format("送出 %s 个%s，出现", numExpected, itemExpected.getName());
    }

    public int getCurrentRewardCount() {
        int rewardPrice = itemRewarded.getStorageKey() == StorageKey.MAGIC_BOX_NUM ? 3000 : 300;
        long openingCost = (long) numExpected * getBoxPriceInCents();
        // 最多奖励已扣除首次开盒的成本
        long chargedOpenings = Math.max(1, openedCount);
        long rewardValue = (long) numRewarded * rewardPrice;
        if (chargedOpenings > rewardValue / openingCost) return 1;
        long remainingValue = rewardValue - chargedOpenings * openingCost;
        return (int) Math.max(1, remainingValue / rewardPrice);
    }

    private int getBoxPriceInCents() {
        String key = itemExpected.getStorageKey().name();
        if (key.startsWith("BASIC_BOX_")) return 30;
        if (key.startsWith("REGULAR_BOX_")) return 300;
        if (key.startsWith("ADVANCED_BOX_")) return 3000;
        if (key.startsWith("DELUXE_BOX_")) return 8000;
        throw new IllegalStateException("未配置挑战盒子价格：" + itemExpected.getName());
    }

    public boolean accept(GiftRecord record) {
        if (accepted) return false;
        Item itemPresented = record.getItemPresented();
        int numPresented = record.getNumPresented();
        if (!itemPresented.equals(itemExpected) || numPresented != numExpected || isChoice() && !isItemChosen())
            return false;
        openedCount++;
        List<GiftResult> results = record.getResults();
        boolean accepted = false;
        switch (type) {
            // 全屏雨诺
            case A_1P1:
                accepted = hasSubGiftSequence(results, ItemData.AB1_GIFT, ItemData.AB3_GIFT);
                break;
            // 全屏倾城+63/93
            case A_CITY_63:
            case A_CITY_93:
                accepted = hasCityAndSpecial(results);
                break;
            // 辉煌河港
            case D_1P1:
                accepted = hasSubGiftSequence(results, ItemData.DB2_GIFT, ItemData.DB4_GIFT);
                break;
            // 双胞胎
            case SAME2:
                accepted = isSameN(results, 2);
                break;
            // 112 无序
            case DISORDER_112:
                accepted = isNumSequence(results, Arrays.asList(1L, 1L, 2L));
                break;
            // 123 无序
            case DISORDER_123:
                accepted = isNumSequence(results, Arrays.asList(1L, 2L, 3L));
                break;
            // 1234 无序
            case DISORDER_1234:
                accepted = isNumSequence(results, Arrays.asList(1L, 2L, 3L, 4L));
                break;
            // 222/33/15
            case DISORDER_222_33_15:
                accepted = isNumSequence(results, Arrays.asList(2L, 2L, 2L)) || isNumSequence(results, Arrays.asList(3L, 3L)) || isNumSequence(results, Arrays.asList(1L, 5L));
                break;
            // 222/33/15 含碎片
            case DISORDER_222_33_15_WF:
                accepted = (isNumSequence(results, Arrays.asList(2L, 2L, 2L)) || isNumSequence(results, Arrays.asList(3L, 3L)) || isNumSequence(results, Arrays.asList(1L, 5L))) && isWithFragment(results);
                break;
            // 3 胞胎
            case SAME3:
                accepted = isSameN(results, 3);
                break;
            // 4 胞胎
            case SAME4:
                accepted = isSameN(results, 4);
                break;
            // 3 胞胎及以下
            case SAME3_BELOW:
                accepted = isSameNBelow(results, 3);
                break;
            // 无 1
            case NONE_1:
                accepted = isNone(results, 1);
                break;
            // 111 无序
            case SUB_111:
                accepted = hasSubNumSequence(results, Arrays.asList(1L, 1L, 1L));
                break;
            // 5 胞胎及以上
            case SAME5:
                accepted = isSameN(results, 5);
                break;
            // 6 胞胎及以上
            case SAME6:
                accepted = isSameN(results, 6);
                break;
            // 7 胞胎及以上
            case SAME7:
                accepted = isSameN(results, 7);
                break;
            // 7 胞胎及以下
            case SAME7_BELOW:
                accepted = isSameNBelow(results, 7);
                break;
            // 8 胞胎及以上
            case SAME8:
                accepted = isSameN(results, 8);
                break;
            // 9 胞胎及以上
            case SAME9:
                accepted = isSameN(results, 9);
                break;
            // 10 胞胎及以上
            case SAME10:
                accepted = isSameN(results, 10);
                break;
            // 单双
            case OOE:
                accepted = isOOE(results, 1) || isOOE(results, 0);
                break;
            // 全双
            case E:
                accepted = isOOE(results, 0);
                break;
            // 全十
            case ALL10K:
                accepted = isAllValue(results, 10000);
                break;
            // 无 10k
            case NO_10K:
                accepted = notExtreme(results, 10000);
                break;
            // 爆 10k
            case EXTREME_10K:
                accepted = atLeastExtreme(results, 10000, 1);
                break;
            // 含隐藏
            case WM:
                accepted = isWithMystery(results);
                break;
            // 0 大
            case NO_100K:
                accepted = notExtreme(results, 100000);
                break;
            // 0-1 大
            case AT_MOST_1_100K:
                accepted = atMostExtreme(results, 100000, 1);
                break;
            // 爆大
            case EXTREME_100K:
                accepted = atLeastExtreme(results, 100000, 1);
                break;
            // 爆 2 大及以上
            case EXTREME_100K_2:
                accepted = atLeastExtreme(results, 100000, 2);
                break;
            // 爆 3 大及以上
            case EXTREME_100K_3:
                accepted = atLeastExtreme(results, 100000, 3);
                break;
            // 无 300k
            case NO_300K:
                accepted = notExtreme(results, 300000);
                break;
            // 爆 300k
            case EXTREME_300K:
                accepted = atLeastExtreme(results, 300000, 1);
                break;
            // 无 500k
            case NO_500K:
                accepted = notExtreme(results, 500000);
                break;
            // 爆 500k
            case EXTREME_500K:
                accepted = atLeastExtreme(results, 500000, 1);
                break;
            // 2 不同 10k
            case DIFF2_1K:
                accepted = results.size() == 2 && isAllValue(results, 1000);
                break;
            // 3 不同
            case DIFF3:
                accepted = results.size() == 3;
                break;
            // 3 不同 10k
            case DIFF3_10K:
                accepted = results.size() == 3 && isAllValue(results, 10000);
                break;
            // 3 不同 10k 不含隐藏
            case DIFF3_10K_WOM:
                accepted = results.size() == 3 && isAllValue(results, 10000) && !isWithMystery(results);
                break;
            // 3 不同 10k 含隐藏
            case DIFF3_10K_WM:
                accepted = results.size() == 3 && isAllValue(results, 10000) && isWithMystery(results);
                break;
            // 3 不同 100k
            case DIFF3_100K:
                accepted = results.size() == 3 && isAllValue(results, 100000);
                break;
            // 3 不同 300k
            case DIFF3_300K:
                accepted = results.size() == 3 && isAllValue(results, 300000);
                break;
            // 2 不同价值
            case DIFF2_VALUE:
                accepted = results.size() == 2 && isDiffValue(results);
                break;
            // 3 不同价值
            case DIFF3_VALUE:
                accepted = results.size() == 3 && isDiffValue(results);
                break;
            // 4 不同价值
            case DIFF4_VALUE:
                accepted = results.size() == 4 && isDiffValue(results);
                break;
            // 4 不同
            case DIFF4:
                accepted = results.size() == 4;
                break;
            // 5 不同
            case DIFF5:
                accepted = results.size() == 5;
                break;
            // 6 不同
            case DIFF6:
                accepted = results.size() == 6;
                break;
            // 063/093/052/082
            case NONE_63:
            case NONE_93:
            case NONE_52:
            case NONE_82:
                accepted = isAllBoxRegular(results);
                break;
            // 63/93/52/82
            case SPECIAL_63:
            case SPECIAL_93:
            case SPECIAL_52:
            case SPECIAL_82:
            case ALL_52:
            case ALL_82:
                accepted = isAllNotBoxRegular(results);
                break;
            // 双胞胎 63/93/52/82
            case SAME2_63:
            case SAME2_93:
            case SAME2_52:
            case SAME2_82:
                accepted = isSameN(results, 2) && isAllNotBoxRegular(results);
                break;
            // 二选一/三选一/四选一
            case CHOICE_21:
            case CHOICE_31:
            case CHOICE_41:
                accepted = results.get(0).getItem().equals(itemChosen);
                break;
            // 多爆
            case PACKED:
                accepted = isPacked(results, numPresented);
                break;
            // 无多爆
            case NOT_PACKED:
                accepted = !isPacked(results, numPresented);
                break;
        }
        this.accepted = accepted;
        return accepted;
    }

    // 重置
    public void reset() {
        accepted = false;
        itemChosen = null;
        openedCount = 0;
    }

    // 是否为选择类型的玩法
    public boolean isChoice() {
        return type == TrickType.CHOICE_21 || type == TrickType.CHOICE_31 || type == TrickType.CHOICE_41;
    }

    // 是否已选择
    public boolean isItemChosen() {
        return itemChosen != null;
    }

    // 是否包含指定礼物序列(无序)
    private boolean hasSubGiftSequence(List<GiftResult> results, Item... items) {
        Map<Item, Integer> freqMap = new HashMap<>();
        // 统计每种礼物出现次数
        for (GiftResult result : results) freqMap.merge(result.getItem(), 1, Integer::sum);
        // 消耗子序列中礼物次数
        for (Item item : items) {
            Integer count = freqMap.getOrDefault(item, 0);
            if (count == 0) return false;
            freqMap.put(item, count - 1);
        }
        return true;
    }

    // 是否为倾城+63/93
    private boolean hasCityAndSpecial(List<GiftResult> results) {
        long cityCount = 0;
        long specialCount = 0;
        for (GiftResult result : results) {
            Item item = result.getItem();
            if (item.equals(ItemData.AB2_GIFT)) cityCount += result.getNum();
            else if (!item.isBoxRegular()) specialCount += result.getNum();
            else return false;
        }
        return cityCount == 1 && specialCount == 1;
    }

    // 是否为 n 胞胎及以上
    private boolean isSameN(List<GiftResult> results, int n) {
        for (GiftResult result : results) {
            if (result.getNum() >= n) return true;
        }
        return false;
    }

    // 是否全为 n 胞胎及以下
    private boolean isSameNBelow(List<GiftResult> results, int n) {
        for (GiftResult result : results) {
            if (result.getNum() > n) return false;
        }
        return true;
    }

    // 是否含碎片
    private boolean isWithFragment(List<GiftResult> results) {
        for (GiftResult result : results) {
            if (result.getItem().isFragment()) return true;
        }
        return false;
    }

    // 是否为某个数字序列(无序)
    private boolean isNumSequence(List<GiftResult> results, List<Long> numsExpected) {
        List<Long> nums = new LinkedList<>();
        for (GiftResult result : results) nums.add(result.getNum());
        Collections.sort(nums);
        Collections.sort(numsExpected);
        return nums.equals(numsExpected);
    }

    // 是否不含某个数字
    private boolean isNone(List<GiftResult> results, int n) {
        for (GiftResult result : results) {
            if (result.getNum() == n) return false;
        }
        return true;
    }

    // 是否含某个数字序列(无序)
    private boolean hasSubNumSequence(List<GiftResult> results, List<Long> numsExpected) {
        Map<Long, Integer> freqMap = new HashMap<>();
        // 统计每个数字出现次数
        for (GiftResult result : results) {
            long num = result.getNum();
            freqMap.merge(num, 1, Integer::sum);
        }
        // 消耗子序列中数字次数
        for (Long num : numsExpected) {
            Integer count = freqMap.getOrDefault(num, 0);
            if (count == 0) return false;
            freqMap.put(num, count - 1);
        }
        return true;
    }

    // 是否为单/双
    private boolean isOOE(List<GiftResult> results, int mod) {
        for (GiftResult result : results) {
            if (result.getNum() % 2 != mod) return false;
        }
        return true;
    }

    // 是否含隐藏
    private boolean isWithMystery(List<GiftResult> results) {
        for (GiftResult result : results) {
            if (result.getItem().isMysterious()) return true;
        }
        return false;
    }

    // 是否为全为某个相同价值
    private boolean isAllValue(List<GiftResult> results, int value) {
        for (GiftResult result : results) {
            if (result.getItem().getValue() != value) return false;
        }
        return true;
    }

    // 判断 06/3 05/2 08/2
    private boolean isAllBoxRegular(List<GiftResult> results) {
        for (GiftResult result : results) {
            if (!result.getItem().isBoxRegular()) return false;
        }
        return true;
    }

    // 是否全部 6/3 5/2 8/2
    private boolean isAllNotBoxRegular(List<GiftResult> results) {
        for (GiftResult result : results) {
            if (result.getItem().isBoxRegular()) return false;
        }
        return true;
    }

    // 是否没爆指定价值礼物
    private boolean notExtreme(List<GiftResult> results, int value) {
        for (GiftResult result : results) {
            if (result.getItem().getValue() == value) return false;
        }
        return true;
    }

    // 是否最多爆指定数量指定价值礼物
    private boolean atMostExtreme(List<GiftResult> results, int value, int maxNum) {
        long num = 0;
        for (GiftResult result : results) {
            if (result.getItem().getValue() == value) num += result.getNum();
        }
        return num <= maxNum;
    }

    // 是否至少爆指定数量指定价值礼物
    private boolean atLeastExtreme(List<GiftResult> results, int value, int minNum) {
        long num = 0;
        for (GiftResult result : results) {
            if (result.getItem().getValue() == value) num += result.getNum();
        }
        return num >= minNum;
    }

    // 是否不同价值
    private boolean isDiffValue(List<GiftResult> results) {
        List<Integer> values = new LinkedList<>();
        for (GiftResult result : results) values.add(result.getItem().getValue());
        return values.size() == new HashSet<>(values).size();
    }

    // 是否多爆
    private boolean isPacked(List<GiftResult> results, int numPresented) {
        long num = 0;
        for (GiftResult result : results) num += result.getNum();
        return num > numPresented;
    }
}
