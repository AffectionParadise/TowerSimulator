package net.doge.data;

import net.doge.constant.IconKey;
import net.doge.constant.ItemType;
import net.doge.constant.StorageKey;
import net.doge.entity.Item;
import net.doge.entity.SampleModel;
import net.doge.entity.Sampler;
import net.doge.ui.widget.color.GColor;
import net.doge.util.ListUtil;

import java.util.LinkedList;
import java.util.List;

/**
 * 物品数据
 */
public class ItemData {
    // 一塔物品生成器
    public static Sampler<Item> basicTowerItemSampler = new Sampler<>();
    // 二塔物品生成器
    public static Sampler<Item> regularTowerItemSampler = new Sampler<>();
    // 三塔物品生成器
    public static Sampler<Item> advancedTowerItemSampler = new Sampler<>();
    public static Sampler<Item> advancedTower2ItemSampler = new Sampler<>();
    // 金塔物品生成器
    public static Sampler<Item> deluxeTowerItemSampler = new Sampler<>();
    // 中级密藏物品生成器
    public static Sampler<Item> regularTreasureItemSampler = new Sampler<>();
    public static Sampler<Item> regularTreasure2ItemSampler = new Sampler<>();
    // 高级密藏物品生成器
    public static Sampler<Item> advancedTreasureItemSampler = new Sampler<>();
    public static Sampler<Item> advancedTreasure2ItemSampler = new Sampler<>();
    // 超级密藏物品生成器
    public static Sampler<Item> deluxeTreasureItemSampler = new Sampler<>();
    public static Sampler<Item> deluxeTreasure2ItemSampler = new Sampler<>();
    // 究级密藏物品生成器
    public static Sampler<Item> ultimateTreasureItemSampler = new Sampler<>();
    public static Sampler<Item> ultimateTreasure2ItemSampler = new Sampler<>();
    // 星座密藏物品生成器
    public static Sampler<Item> constellationTreasureItemSampler = new Sampler<>();
    // 古堡密藏物品生成器
    public static Sampler<Item> castleTreasureItemSampler = new Sampler<>();
    // 嘉年密藏物品生成器
    public static Sampler<Item> carnivalTreasureItemSampler = new Sampler<>();
    // 电玩密藏物品生成器
    public static Sampler<Item> playTreasureItemSampler = new Sampler<>();
    // 沧山密藏物品生成器
    public static Sampler<Item> weatheredTreasureItemSampler = new Sampler<>();
    // 奇堡密藏物品生成器
    public static Sampler<Item> oddTreasureItemSampler = new Sampler<>();
    // 幻夜密藏物品生成器
    public static Sampler<Item> nightTreasureItemSampler = new Sampler<>();
    // 蘑菇金库物品生成器
    public static Sampler<Item> mrTreasureItemSampler = new Sampler<>();

    // 小盒子子物品生成器
    private static Sampler<Item> bbSubItemSampler = new Sampler<>();
    private static Sampler<Item> bb2SubItemSampler = new Sampler<>();
    private static Sampler<Item> bbcSubItemSampler = new Sampler<>();
    private static Sampler<Item> bbmSubItemSampler = new Sampler<>();
    private static List<Sampler<Item>> bbmExtraSubItemSamplers = new LinkedList<>();
    private static Sampler<Item> bbsSubItemSampler = new Sampler<>();
    private static Sampler<Item> bbpSubItemSampler = new Sampler<>();
    private static Sampler<Item> bbwSubItemSampler = new Sampler<>();
    private static Sampler<Item> bboSubItemSampler = new Sampler<>();
    private static Sampler<Item> bbnSubItemSampler = new Sampler<>();
    // 大盒子子物品生成器
    private static Sampler<Item> rbSubItemSampler = new Sampler<>();
    private static Sampler<Item> rb2SubItemSampler = new Sampler<>();
    private static Sampler<Item> rbcSubItemSampler = new Sampler<>();
    private static Sampler<Item> rbmSubItemSampler = new Sampler<>();
    private static List<Sampler<Item>> rbmExtraSubItemSamplers = new LinkedList<>();
    private static Sampler<Item> rbsSubItemSampler = new Sampler<>();
    private static Sampler<Item> rbpSubItemSampler = new Sampler<>();
    private static Sampler<Item> rbwSubItemSampler = new Sampler<>();
    private static Sampler<Item> rboSubItemSampler = new Sampler<>();
    private static Sampler<Item> rbnSubItemSampler = new Sampler<>();
    // 全屏子物品生成器
    private static Sampler<Item> abSubItemSampler = new Sampler<>();
    private static Sampler<Item> ab2SubItemSampler = new Sampler<>();
    private static Sampler<Item> abcSubItemSampler = new Sampler<>();
    private static Sampler<Item> abmSubItemSampler = new Sampler<>();
    private static List<Sampler<Item>> abmExtraSubItemSamplers = new LinkedList<>();
    private static Sampler<Item> absSubItemSampler = new Sampler<>();
    private static Sampler<Item> abpSubItemSampler = new Sampler<>();
    private static Sampler<Item> abwSubItemSampler = new Sampler<>();
    private static Sampler<Item> abfSubItemSampler = new Sampler<>();
    private static Sampler<Item> aboSubItemSampler = new Sampler<>();
    private static Sampler<Item> abtSubItemSampler = new Sampler<>();
    private static Sampler<Item> abnSubItemSampler = new Sampler<>();
    private static Sampler<Item> abiSubItemSampler = new Sampler<>();
    // 辉煌子物品生成器
    private static Sampler<Item> dbSubItemSampler = new Sampler<>();
    private static Sampler<Item> db2SubItemSampler = new Sampler<>();
    private static Sampler<Item> dbsSubItemSampler = new Sampler<>();
    private static Sampler<Item> dbpSubItemSampler = new Sampler<>();
    private static Sampler<Item> dbwSubItemSampler = new Sampler<>();
    private static Sampler<Item> dbfSubItemSampler = new Sampler<>();
    private static Sampler<Item> dboSubItemSampler = new Sampler<>();
    private static Sampler<Item> dbtSubItemSampler = new Sampler<>();
    private static Sampler<Item> dbnSubItemSampler = new Sampler<>();
    private static Sampler<Item> dbiSubItemSampler = new Sampler<>();

    // 物品列表
    public static List<Item> items = new LinkedList<>();

    // 碎片
    public static Item BASIC_SHARD;
    public static Item COMMON_SHARD;
    public static Item REGULAR_SHARD;
    public static Item ADVANCED_SHARD;
    // 币
    public static Item COIN;
    // 30 礼物
    public static Item BASIC_GIFT;
    public static Item BASIC_GIFT_2;
    // 300 礼物
    public static Item REGULAR_GIFT;
    public static Item REGULAR_GIFT_21;
    public static Item REGULAR_GIFT_M;
    // 10k 小件
    public static Item REGULAR_GIFT_2;
    // 赠送金蘑菇
    public static Item REGULAR_COIN;
    // 雕像
    public static Item STATUE;
    // 金蘑菇
    public static Item ADVANCED_COIN;
    // 一塔牌子
    public static Item BASIC_STEP;
    // 二塔牌子
    public static Item REGULAR_STEP;
    // 三塔牌子
    public static Item ADVANCED_STEP;
    // 金塔牌子
    public static Item DELUXE_STEP;
    // 魔盒
    public static Item MAGIC_BOX;
    // 钥匙
    public static Item REGULAR_KEY;
    public static Item ADVANCED_KEY;
    public static Item DELUXE_KEY;
    // 小盒子
    public static Item BASIC_BOX;
    public static Item BASIC_BOX_2;
    public static Item BASIC_BOX_C;
    public static Item BASIC_BOX_M;
    public static Item BASIC_BOX_S;
    public static Item BASIC_BOX_P;
    public static Item BASIC_BOX_W;
    public static Item BASIC_BOX_O;
    public static Item BASIC_BOX_N;
    // 大盒子
    public static Item REGULAR_BOX;
    public static Item REGULAR_BOX_2;
    public static Item REGULAR_BOX_C;
    public static Item REGULAR_BOX_M;
    public static Item REGULAR_BOX_S;
    public static Item REGULAR_BOX_P;
    public static Item REGULAR_BOX_W;
    public static Item REGULAR_BOX_O;
    public static Item REGULAR_BOX_N;
    // 全屏
    public static Item ADVANCED_BOX;
    public static Item ADVANCED_BOX_2;
    public static Item ADVANCED_BOX_C;
    public static Item ADVANCED_BOX_M;
    public static Item ADVANCED_BOX_S;
    public static Item ADVANCED_BOX_P;
    public static Item ADVANCED_BOX_W;
    public static Item ADVANCED_BOX_F;
    public static Item ADVANCED_BOX_O;
    public static Item ADVANCED_BOX_T;
    public static Item ADVANCED_BOX_N;
    public static Item ADVANCED_BOX_I;
    // 辉煌
    public static Item DELUXE_BOX;
    public static Item DELUXE_BOX_2;
    public static Item DELUXE_BOX_S;
    public static Item DELUXE_BOX_P;
    public static Item DELUXE_BOX_W;
    public static Item DELUXE_BOX_F;
    public static Item DELUXE_BOX_O;
    public static Item DELUXE_BOX_T;
    public static Item DELUXE_BOX_N;
    public static Item DELUXE_BOX_I;
    // 大件
    public static Item ADVANCED_GIFT;
    public static Item ADVANCED_GIFT_21;
    public static Item ADVANCED_GIFT_C;
    public static Item ADVANCED_GIFT_M;
    public static Item ADVANCED_GIFT_S;
    public static Item ADVANCED_GIFT_P;
    public static Item ADVANCED_GIFT_W;
    public static Item ADVANCED_GIFT_O;
    public static Item ADVANCED_GIFT_N;
    public static Item ADVANCED_GIFT_2;
    public static Item ADVANCED_GIFT_22;
    public static Item ADVANCED_GIFT_S2;
    public static Item ADVANCED_GIFT_P2;
    public static Item ADVANCED_GIFT_W2;
    public static Item ADVANCED_GIFT_W22;
    public static Item ADVANCED_GIFT_O2;
    public static Item ADVANCED_GIFT_N2;
    public static Item ADVANCED_GIFT_N22;
    public static Item ADVANCED_GIFT_23;
    // 情定爱琴海
    public static Item DELUXE_GIFT;
    // 爱之天使号
    public static Item DELUXE_GIFT_2;
    // 青花瓷跑车
    public static Item DELUXE_GIFT_3;
    // 玫瑰跑车
    public static Item DELUXE_GIFT_4;
    // 玫瑰跑车-神龙
    public static Item DELUXE_GIFT_5;
    // 玫瑰跑车-银河
    public static Item DELUXE_GIFT_6;
    // 玫瑰跑车-玄凤
    public static Item DELUXE_GIFT_7;
    // 玫瑰跑车-天狼
    public static Item DELUXE_GIFT_8;
    // 玫瑰跑车-金乌
    public static Item DELUXE_GIFT_9;
    // 太乙·皆为虚妄
    public static Item DELUXE_GIFT_10;

    // 起源·应龙
    public static Item ULTIMATE_GIFT;
    // 起源·黑洞
    public static Item ULTIMATE_GIFT_2;
    // 起源·银河
    public static Item ULTIMATE_GIFT_3;
    // 起源·星陨
    public static Item ULTIMATE_GIFT_4;

    // 兑换券
    public static Item TICKET;
    // 皮肤
    public static Item SKIN1;
    public static Item SKIN2;
    public static Item SKIN3;
    public static Item SKIN4;

    // 小盒子子物品
    public static Item BB4_GIFT;
    public static Item BB5_GIFT;
    public static Item BB6_GIFT;
    public static Item BB7_GIFT;
    public static Item BB8_GIFT;
    public static Item BB9_GIFT;
    // 大盒子子物品
    public static Item RB1_GIFT;
    public static Item RB2_GIFT;
    public static Item RB3_GIFT;
    public static Item RB4_GIFT;
    public static Item RB5_GIFT;
    public static Item RB6_GIFT;
    public static Item RB7_GIFT;
    public static Item RB8_GIFT;

    public static Item RB21_GIFT;
    public static Item RB22_GIFT;
    public static Item RB23_GIFT;
    public static Item RB24_GIFT;
    public static Item RB25_GIFT;
    public static Item RB26_GIFT;
    public static Item RB27_GIFT;
    public static Item RB28_GIFT;
    public static Item RB29_GIFT;
    public static Item RB210_GIFT;

    public static Item RBC1_GIFT;
    public static Item RBC2_GIFT;
    public static Item RBC3_GIFT;
    public static Item RBC4_GIFT;
    public static Item RBC8_GIFT;

    public static Item RBM1_GIFT;
    public static Item RBM2_GIFT;
    public static Item RBM3_GIFT;
    public static Item RBM4_GIFT;
    public static Item RBM8_GIFT;

    public static Item RBS1_GIFT;
    public static Item RBS2_GIFT;
    public static Item RBS3_GIFT;
    public static Item RBS4_GIFT;
    public static Item RBS8_GIFT;

    public static Item RBP1_GIFT;
    public static Item RBP2_GIFT;
    public static Item RBP3_GIFT;
    public static Item RBP4_GIFT;
    public static Item RBP8_GIFT;

    public static Item RBW1_GIFT;
    public static Item RBW2_GIFT;
    public static Item RBW3_GIFT;
    public static Item RBW4_GIFT;
    public static Item RBW8_GIFT;

    public static Item RBO1_GIFT;
    public static Item RBO2_GIFT;
    public static Item RBO3_GIFT;
    public static Item RBO4_GIFT;
    public static Item RBO8_GIFT;
    
    public static Item RBN1_GIFT;
    public static Item RBN2_GIFT;
    public static Item RBN3_GIFT;
    public static Item RBN4_GIFT;
    public static Item RBN8_GIFT;
    // 全屏子物品
    public static Item AB1_GIFT;
    public static Item AB2_GIFT;
    public static Item AB3_GIFT;
    public static Item AB5_GIFT;
    public static Item AB6_GIFT;

    public static Item AB25_GIFT;
    public static Item AB26_GIFT;
    public static Item AB27_GIFT;
    public static Item AB28_GIFT;

    public static Item ABC5_GIFT;

    public static Item ABM6_GIFT;
    public static Item ABM7_GIFT;

    public static Item ABS5_GIFT;

    public static Item ABP5_GIFT;

    public static Item ABW5_GIFT;

    public static Item ABF4_GIFT;
    public static Item ABF5_GIFT;

    public static Item ABO5_GIFT;
    public static Item ABT4_GIFT;
    public static Item ABT5_GIFT;

    public static Item ABN5_GIFT;
    public static Item ABI4_GIFT;
    public static Item ABI5_GIFT;
    // 辉煌子物品
    public static Item DB1_GIFT;
    public static Item DB2_GIFT;
    public static Item DB4_GIFT;
    public static Item DB5_GIFT;
    public static Item DB22_GIFT;

    static {
        initData();
    }

    private static void initData() {
        initItem();
        initBoxSubItem();

        initAdvancedTowerItemSampler();
        initDeluxeTowerItemSampler();
        initRegularTowerItemSampler();
        initBasicTowerItemSampler();

        initRegularTreasureItemSampler();
        initAdvancedTreasureItemSampler();
        initDeluxeTreasureItemSampler();
        initUltimateTreasureItemSampler();
        initConstellationTreasureItemSampler();
        initCastleTreasureItemSampler();
        initCarnivalTreasureItemSampler();
        initPlayTreasureItemSampler();
        initWeatheredTreasureItemSampler();
        initOddTreasureItemSampler();
        initNightTreasureItemSampler();
        initMRTreasureItemSampler();

        initBBSubItemSampler();
        initBB2SubItemSampler();
        initBBCSubItemSampler();
        initBBMSubItemSampler();
        initBBSSubItemSampler();
        initBBPSubItemSampler();
        initBBWSubItemSampler();
        initBBOSubItemSampler();
        initBBNSubItemSampler();

        initRBSubItemSampler();
        initRB2SubItemSampler();
        initRBCSubItemSampler();
        initRBMSubItemSampler();
        initRBSSubItemSampler();
        initRBPSubItemSampler();
        initRBWSubItemSampler();
        initRBOSubItemSampler();
        initRBNSubItemSampler();

        initABSubItemSampler();
        initAB2SubItemSampler();
        initABCSubItemSampler();
        initABMSubItemSampler();
        initABSSubItemSampler();
        initABPSubItemSampler();
        initABWSubItemSampler();
        initABFSubItemSampler();
        initABOSubItemSampler();
        initABTSubItemSampler();
        initABNSubItemSampler();
        initABISubItemSampler();

        initDBSubItemSampler();
        initDB2SubItemSampler();
        initDBSSubItemSampler();
        initDBPSubItemSampler();
        initDBWSubItemSampler();
        initDBFSubItemSampler();
        initDBOSubItemSampler();
        initDBTSubItemSampler();
        initDBNSubItemSampler();
        initDBISubItemSampler();
    }

    // 所有物品
    private static void initItem() {
        BASIC_SHARD = new Item("引航碎片", ItemType.CURRENCY, IconKey.BASIC_SHARD, StorageKey.BASIC_SHARD_NUM);
        BASIC_SHARD.setHighlightColor(GColor.BASIC_QUALITY);
        items.add(BASIC_SHARD);

        COMMON_SHARD = new Item("神圣星核", ItemType.CURRENCY, IconKey.COMMON_SHARD, StorageKey.COMMON_SHARD_NUM);
        COMMON_SHARD.setHighlightColor(GColor.BASIC_QUALITY);
        items.add(COMMON_SHARD);

        REGULAR_SHARD = new Item("星门碎片", ItemType.CURRENCY, IconKey.REGULAR_SHARD, StorageKey.REGULAR_SHARD_NUM);
        REGULAR_SHARD.setHighlightColor(GColor.BASIC_QUALITY);
        items.add(REGULAR_SHARD);

        ADVANCED_SHARD = new Item("圣殿碎片", ItemType.CURRENCY, IconKey.ADVANCED_SHARD, StorageKey.ADVANCED_SHARD_NUM);
        ADVANCED_SHARD.setHighlightColor(GColor.BASIC_QUALITY);
        items.add(ADVANCED_SHARD);

        BASIC_STEP = new Item("一塔牌子", ItemType.CURRENCY, IconKey.BASIC_STEP, StorageKey.BASIC_STEP_NUM);
        BASIC_STEP.setIconThumbKey(IconKey.BASIC_STEP_THUMB);
        BASIC_STEP.setHighlightColor(GColor.BASIC_QUALITY);
        BASIC_STEP.setPreferential(true);
        items.add(BASIC_STEP);

        COIN = new Item("金币", ItemType.CURRENCY, IconKey.COIN, StorageKey.COIN_NUM);
        COIN.setIconThumbKey(IconKey.COIN_THUMB);
        COIN.setHighlightColor(GColor.REGULAR_QUALITY);
        COIN.setValue(66);
        COIN.setGuessable(true);
        items.add(COIN);

        BASIC_GIFT = new Item("小情书", ItemType.GIFT, IconKey.BASIC_GIFT, StorageKey.BASIC_GIFT_NUM);
        BASIC_GIFT.setHighlightColor(GColor.BASIC_QUALITY);
        BASIC_GIFT.setValue(30);
        BASIC_GIFT.setExchangeable(true);
        BASIC_GIFT.setExchangeCost(1);
        BASIC_GIFT.setGuessable(true);
        items.add(BASIC_GIFT);

        BASIC_GIFT_2 = new Item("虹猫玩偶", ItemType.GIFT, IconKey.BASIC_GIFT_2, StorageKey.BASIC_GIFT_2_NUM);
        BASIC_GIFT_2.setHighlightColor(GColor.BASIC_QUALITY);
        BASIC_GIFT_2.setValue(30);
        BASIC_GIFT_2.setExchangeable(true);
        BASIC_GIFT_2.setExchangeCost(1);
        BASIC_GIFT_2.setGuessable(true);
        items.add(BASIC_GIFT_2);

        REGULAR_GIFT = new Item("送花小狗", ItemType.GIFT, IconKey.REGULAR_GIFT, StorageKey.REGULAR_GIFT_NUM);
        REGULAR_GIFT.setHighlightColor(GColor.BASIC_QUALITY);
        REGULAR_GIFT.setValue(300);
        REGULAR_GIFT.setGiftPoints(48);
        REGULAR_GIFT.setExchangeable(true);
        REGULAR_GIFT.setExchangeCost(5);
        REGULAR_GIFT.setGuessable(true);
        items.add(REGULAR_GIFT);

        REGULAR_GIFT_21 = new Item("麒麟", ItemType.GIFT, IconKey.REGULAR_GIFT_21, StorageKey.REGULAR_GIFT_21_NUM);
        REGULAR_GIFT_21.setHighlightColor(GColor.BASIC_QUALITY);
        REGULAR_GIFT_21.setValue(300);
        REGULAR_GIFT_21.setGiftPoints(48);
        REGULAR_GIFT_21.setExchangeable(true);
        REGULAR_GIFT_21.setExchangeCost(5);
        REGULAR_GIFT_21.setGuessable(true);
        items.add(REGULAR_GIFT_21);

        REGULAR_GIFT_M = new Item("南瓜黑猫", ItemType.GIFT, IconKey.REGULAR_GIFT_M, StorageKey.REGULAR_GIFT_M_NUM);
        REGULAR_GIFT_M.setHighlightColor(GColor.BASIC_QUALITY);
        REGULAR_GIFT_M.setValue(300);
        REGULAR_GIFT_M.setGiftPoints(48);
        REGULAR_GIFT_M.setPreferential(true);
        REGULAR_GIFT_M.setExchangeable(true);
        REGULAR_GIFT_M.setExchangeCost(5);
        items.add(REGULAR_GIFT_M);

        REGULAR_COIN = new Item("赠送金蘑菇", ItemType.CURRENCY, IconKey.REGULAR_COIN, StorageKey.REGULAR_COIN_NUM);
        REGULAR_COIN.setIconThumbKey(IconKey.REGULAR_COIN_THUMB);
        REGULAR_COIN.setHighlightColor(GColor.BASIC_QUALITY);
        REGULAR_COIN.setGuessable(true);
        items.add(REGULAR_COIN);

        STATUE = new Item("初代塔坦王雕像", ItemType.CURRENCY, IconKey.STATUE, StorageKey.STATUE_NUM);
        STATUE.setHighlightColor(GColor.ADVANCED_QUALITY);
        STATUE.setGuessable(true);
        items.add(STATUE);

        REGULAR_GIFT_2 = new Item("居士汪", ItemType.GIFT, IconKey.REGULAR_GIFT_2, StorageKey.REGULAR_GIFT_2_NUM);
        REGULAR_GIFT_2.setHighlightColor(GColor.DELUXE_QUALITY);
        REGULAR_GIFT_2.setValue(10000);
        REGULAR_GIFT_2.setGiftPoints(1600);
        REGULAR_GIFT_2.setExchangeable(true);
        REGULAR_GIFT_2.setExchangeCost(100);
        items.add(REGULAR_GIFT_2);

        REGULAR_STEP = new Item("二塔牌子", ItemType.CURRENCY, IconKey.REGULAR_STEP, StorageKey.REGULAR_STEP_NUM);
        REGULAR_STEP.setIconThumbKey(IconKey.REGULAR_STEP_THUMB);
        REGULAR_STEP.setHighlightColor(GColor.REGULAR_QUALITY);
        REGULAR_STEP.setGuessable(true);
        items.add(REGULAR_STEP);

        ADVANCED_STEP = new Item("三塔牌子", ItemType.CURRENCY, IconKey.ADVANCED_STEP, StorageKey.ADVANCED_STEP_NUM);
        ADVANCED_STEP.setIconThumbKey(IconKey.ADVANCED_STEP_THUMB);
        ADVANCED_STEP.setHighlightColor(GColor.ADVANCED_QUALITY);
        ADVANCED_STEP.setGuessable(true);
        ADVANCED_STEP.setPreferential(true);
        items.add(ADVANCED_STEP);

        DELUXE_STEP = new Item("金塔牌子", ItemType.CURRENCY, IconKey.DELUXE_STEP, StorageKey.DELUXE_STEP_NUM);
        DELUXE_STEP.setIconThumbKey(IconKey.DELUXE_STEP_THUMB);
        DELUXE_STEP.setHighlightColor(GColor.DELUXE_QUALITY);
        DELUXE_STEP.setPreferential(true);
        items.add(DELUXE_STEP);

        MAGIC_BOX = new Item("应龙珍宝魔盒", ItemType.CURRENCY, IconKey.MAGIC_BOX, StorageKey.MAGIC_BOX_NUM);
        MAGIC_BOX.setIconThumbKey(IconKey.MAGIC_BOX_THUMB);
        MAGIC_BOX.setHighlightColor(GColor.ULTIMATE_QUALITY);
        MAGIC_BOX.setPreferential(true);
        items.add(MAGIC_BOX);

        REGULAR_KEY = new Item("应龙传说钥匙", ItemType.CURRENCY, IconKey.REGULAR_KEY, StorageKey.REGULAR_KEY_NUM);
        REGULAR_KEY.setHighlightColor(GColor.ADVANCED_QUALITY);
        REGULAR_KEY.setPreferential(true);
        items.add(REGULAR_KEY);

        ADVANCED_KEY = new Item("应龙至臻钥匙", ItemType.CURRENCY, IconKey.ADVANCED_KEY, StorageKey.ADVANCED_KEY_NUM);
        ADVANCED_KEY.setHighlightColor(GColor.DELUXE_QUALITY);
        ADVANCED_KEY.setPreferential(true);
        items.add(ADVANCED_KEY);

        DELUXE_KEY = new Item("应龙辉煌钥匙", ItemType.CURRENCY, IconKey.DELUXE_KEY, StorageKey.DELUXE_KEY_NUM);
        DELUXE_KEY.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_KEY.setPreferential(true);
        items.add(DELUXE_KEY);

        ADVANCED_COIN = new Item("金蘑菇", ItemType.CURRENCY, IconKey.ADVANCED_COIN, StorageKey.ADVANCED_COIN_NUM);
        ADVANCED_COIN.setIconThumbKey(IconKey.ADVANCED_COIN_THUMB);
        ADVANCED_COIN.setHighlightColor(GColor.DELUXE_QUALITY);
        ADVANCED_COIN.setPreferential(true);
        items.add(ADVANCED_COIN);

        // 小盒子
        BASIC_BOX = new Item("木兰小盒子", ItemType.BOX, IconKey.BASIC_BOX, StorageKey.BASIC_BOX_NUM);
        BASIC_BOX.setHighlightColor(GColor.REGULAR_QUALITY);
        BASIC_BOX.setValue(1000);
        BASIC_BOX.setExchangeable(true);
        BASIC_BOX.setExchangeCost(15);
        BASIC_BOX.setGuessable(true);
        BASIC_BOX.setGiftExp(20);
        BASIC_BOX.setSubItemSampler(bbSubItemSampler);
        items.add(BASIC_BOX);

        BASIC_BOX_2 = new Item("宏梦小盒子", ItemType.BOX, IconKey.BASIC_BOX_2, StorageKey.BASIC_BOX_2_NUM);
        BASIC_BOX_2.setHighlightColor(GColor.REGULAR_QUALITY);
        BASIC_BOX_2.setValue(1000);
        BASIC_BOX_2.setExchangeable(true);
        BASIC_BOX_2.setExchangeCost(15);
        BASIC_BOX_2.setGuessable(true);
        BASIC_BOX_2.setGiftExp(20);
        BASIC_BOX_2.setSubItemSampler(bb2SubItemSampler);
        items.add(BASIC_BOX_2);

        BASIC_BOX_C = new Item("星座小盒子", ItemType.BOX, IconKey.BASIC_BOX_C, StorageKey.BASIC_BOX_C_NUM);
        BASIC_BOX_C.setHighlightColor(GColor.REGULAR_QUALITY);
        BASIC_BOX_C.setValue(1000);
        BASIC_BOX_C.setExchangeable(true);
        BASIC_BOX_C.setExchangeCost(15);
        BASIC_BOX_C.setGiftExp(20);
        BASIC_BOX_C.setPreferential(true);
        BASIC_BOX_C.setSubItemSampler(bbcSubItemSampler);
        items.add(BASIC_BOX_C);

        BASIC_BOX_M = new Item("古堡小盒子", ItemType.BOX, IconKey.BASIC_BOX_M, StorageKey.BASIC_BOX_M_NUM);
        BASIC_BOX_M.setHighlightColor(GColor.REGULAR_QUALITY);
        // 多爆盒子
        BASIC_BOX_M.setPackedBox(true);
        BASIC_BOX_M.setValue(1000);
        BASIC_BOX_M.setExchangeable(true);
        BASIC_BOX_M.setExchangeCost(15);
        BASIC_BOX_M.setGiftExp(20);
        BASIC_BOX_M.setPreferential(true);
        BASIC_BOX_M.setSubItemSampler(bbmSubItemSampler);
        BASIC_BOX_M.setExtraSubItemSamplers(bbmExtraSubItemSamplers);
        items.add(BASIC_BOX_M);

        BASIC_BOX_S = new Item("嘉年小盒子", ItemType.BOX, IconKey.BASIC_BOX_S, StorageKey.BASIC_BOX_S_NUM);
        BASIC_BOX_S.setHighlightColor(GColor.REGULAR_QUALITY);
        BASIC_BOX_S.setValue(1000);
        BASIC_BOX_S.setExchangeable(true);
        BASIC_BOX_S.setExchangeCost(15);
        BASIC_BOX_S.setGiftExp(20);
        BASIC_BOX_S.setPreferential(true);
        BASIC_BOX_S.setSubItemSampler(bbsSubItemSampler);
        items.add(BASIC_BOX_S);

        BASIC_BOX_P = new Item("电玩小盒子", ItemType.BOX, IconKey.BASIC_BOX_P, StorageKey.BASIC_BOX_P_NUM);
        BASIC_BOX_P.setHighlightColor(GColor.REGULAR_QUALITY);
        BASIC_BOX_P.setValue(1000);
        BASIC_BOX_P.setExchangeable(true);
        BASIC_BOX_P.setExchangeCost(15);
        BASIC_BOX_P.setGiftExp(20);
        BASIC_BOX_P.setPreferential(true);
        BASIC_BOX_P.setSubItemSampler(bbpSubItemSampler);
        items.add(BASIC_BOX_P);

        BASIC_BOX_W = new Item("沧山小盒子", ItemType.BOX, IconKey.BASIC_BOX_W, StorageKey.BASIC_BOX_W_NUM);
        BASIC_BOX_W.setHighlightColor(GColor.REGULAR_QUALITY);
        BASIC_BOX_W.setValue(1000);
        BASIC_BOX_W.setExchangeable(true);
        BASIC_BOX_W.setExchangeCost(15);
        BASIC_BOX_W.setGiftExp(20);
        BASIC_BOX_W.setPreferential(true);
        BASIC_BOX_W.setSubItemSampler(bbwSubItemSampler);
        items.add(BASIC_BOX_W);

        BASIC_BOX_O = new Item("奇堡小盒子", ItemType.BOX, IconKey.BASIC_BOX_O, StorageKey.BASIC_BOX_O_NUM);
        BASIC_BOX_O.setHighlightColor(GColor.REGULAR_QUALITY);
        BASIC_BOX_O.setValue(1000);
        BASIC_BOX_O.setExchangeable(true);
        BASIC_BOX_O.setExchangeCost(15);
        BASIC_BOX_O.setGiftExp(20);
        BASIC_BOX_O.setPreferential(true);
        BASIC_BOX_O.setSubItemSampler(bboSubItemSampler);
        items.add(BASIC_BOX_O);

        BASIC_BOX_N = new Item("幻夜小盒子", ItemType.BOX, IconKey.BASIC_BOX_N, StorageKey.BASIC_BOX_N_NUM);
        BASIC_BOX_N.setHighlightColor(GColor.REGULAR_QUALITY);
        BASIC_BOX_N.setValue(1000);
        BASIC_BOX_N.setExchangeable(true);
        BASIC_BOX_N.setExchangeCost(15);
        BASIC_BOX_N.setGiftExp(20);
        BASIC_BOX_N.setPreferential(true);
        BASIC_BOX_N.setSubItemSampler(bbnSubItemSampler);
        items.add(BASIC_BOX_N);

        // 大盒子
        REGULAR_BOX = new Item("木兰大盒子", ItemType.BOX, IconKey.REGULAR_BOX, StorageKey.REGULAR_BOX_NUM);
        REGULAR_BOX.setHighlightColor(GColor.DELUXE_QUALITY);
        REGULAR_BOX.setValue(10000);
        REGULAR_BOX.setExchangeable(true);
        REGULAR_BOX.setExchangeCost(120);
        REGULAR_BOX.setGuessable(true);
        REGULAR_BOX.setGiftExp(150);
        REGULAR_BOX.setPreferential(true);
        REGULAR_BOX.setSubItemSampler(rbSubItemSampler);
        items.add(REGULAR_BOX);

        REGULAR_BOX_2 = new Item("宏梦大盒子", ItemType.BOX, IconKey.REGULAR_BOX_2, StorageKey.REGULAR_BOX_2_NUM);
        REGULAR_BOX_2.setHighlightColor(GColor.DELUXE_QUALITY);
        REGULAR_BOX_2.setValue(10000);
        REGULAR_BOX_2.setExchangeable(true);
        REGULAR_BOX_2.setExchangeCost(120);
        REGULAR_BOX_2.setGuessable(true);
        REGULAR_BOX_2.setGiftExp(150);
        REGULAR_BOX_2.setPreferential(true);
        REGULAR_BOX_2.setSubItemSampler(rb2SubItemSampler);
        items.add(REGULAR_BOX_2);

        REGULAR_BOX_C = new Item("星座大盒子", ItemType.BOX, IconKey.REGULAR_BOX_C, StorageKey.REGULAR_BOX_C_NUM);
        REGULAR_BOX_C.setHighlightColor(GColor.DELUXE_QUALITY);
        REGULAR_BOX_C.setValue(10000);
        REGULAR_BOX_C.setExchangeable(true);
        REGULAR_BOX_C.setExchangeCost(120);
        REGULAR_BOX_C.setGiftExp(150);
        REGULAR_BOX_C.setPreferential(true);
        REGULAR_BOX_C.setSubItemSampler(rbcSubItemSampler);
        items.add(REGULAR_BOX_C);

        REGULAR_BOX_M = new Item("古堡大盒子", ItemType.BOX, IconKey.REGULAR_BOX_M, StorageKey.REGULAR_BOX_M_NUM);
        REGULAR_BOX_M.setHighlightColor(GColor.DELUXE_QUALITY);
        // 多爆盒子
        REGULAR_BOX_M.setPackedBox(true);
        REGULAR_BOX_M.setValue(10000);
        REGULAR_BOX_M.setExchangeable(true);
        REGULAR_BOX_M.setExchangeCost(120);
        REGULAR_BOX_M.setGiftExp(150);
        REGULAR_BOX_M.setPreferential(true);
        REGULAR_BOX_M.setSubItemSampler(rbmSubItemSampler);
        REGULAR_BOX_M.setExtraSubItemSamplers(rbmExtraSubItemSamplers);
        items.add(REGULAR_BOX_M);

        REGULAR_BOX_S = new Item("嘉年大盒子", ItemType.BOX, IconKey.REGULAR_BOX_S, StorageKey.REGULAR_BOX_S_NUM);
        REGULAR_BOX_S.setHighlightColor(GColor.DELUXE_QUALITY);
        REGULAR_BOX_S.setValue(10000);
        REGULAR_BOX_S.setExchangeable(true);
        REGULAR_BOX_S.setExchangeCost(120);
        REGULAR_BOX_S.setGiftExp(150);
        REGULAR_BOX_S.setPreferential(true);
        REGULAR_BOX_S.setSubItemSampler(rbsSubItemSampler);
        items.add(REGULAR_BOX_S);

        REGULAR_BOX_P = new Item("电玩大盒子", ItemType.BOX, IconKey.REGULAR_BOX_P, StorageKey.REGULAR_BOX_P_NUM);
        REGULAR_BOX_P.setHighlightColor(GColor.DELUXE_QUALITY);
        REGULAR_BOX_P.setValue(10000);
        REGULAR_BOX_P.setExchangeable(true);
        REGULAR_BOX_P.setExchangeCost(120);
        REGULAR_BOX_P.setGiftExp(150);
        REGULAR_BOX_P.setPreferential(true);
        REGULAR_BOX_P.setSubItemSampler(rbpSubItemSampler);
        items.add(REGULAR_BOX_P);

        REGULAR_BOX_W = new Item("沧山大盒子", ItemType.BOX, IconKey.REGULAR_BOX_W, StorageKey.REGULAR_BOX_W_NUM);
        REGULAR_BOX_W.setHighlightColor(GColor.DELUXE_QUALITY);
        REGULAR_BOX_W.setValue(10000);
        REGULAR_BOX_W.setExchangeable(true);
        REGULAR_BOX_W.setExchangeCost(120);
        REGULAR_BOX_W.setGiftExp(150);
        REGULAR_BOX_W.setPreferential(true);
        REGULAR_BOX_W.setSubItemSampler(rbwSubItemSampler);
        items.add(REGULAR_BOX_W);

        REGULAR_BOX_O = new Item("奇堡大盒子", ItemType.BOX, IconKey.REGULAR_BOX_O, StorageKey.REGULAR_BOX_O_NUM);
        REGULAR_BOX_O.setHighlightColor(GColor.DELUXE_QUALITY);
        REGULAR_BOX_O.setValue(10000);
        REGULAR_BOX_O.setExchangeable(true);
        REGULAR_BOX_O.setExchangeCost(120);
        REGULAR_BOX_O.setGiftExp(150);
        REGULAR_BOX_O.setPreferential(true);
        REGULAR_BOX_O.setSubItemSampler(rboSubItemSampler);
        items.add(REGULAR_BOX_O);

        REGULAR_BOX_N = new Item("幻夜大盒子", ItemType.BOX, IconKey.REGULAR_BOX_N, StorageKey.REGULAR_BOX_N_NUM);
        REGULAR_BOX_N.setHighlightColor(GColor.DELUXE_QUALITY);
        REGULAR_BOX_N.setValue(10000);
        REGULAR_BOX_N.setExchangeable(true);
        REGULAR_BOX_N.setExchangeCost(120);
        REGULAR_BOX_N.setGiftExp(150);
        REGULAR_BOX_N.setPreferential(true);
        REGULAR_BOX_N.setSubItemSampler(rbnSubItemSampler);
        items.add(REGULAR_BOX_N);

        // 全屏
        ADVANCED_BOX = new Item("木兰全屏", ItemType.BOX, IconKey.ADVANCED_BOX, StorageKey.ADVANCED_BOX_NUM);
        ADVANCED_BOX.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX.setValue(100000);
        ADVANCED_BOX.setExchangeable(true);
        ADVANCED_BOX.setExchangeCost(1500);
        ADVANCED_BOX.setGuessable(true);
        ADVANCED_BOX.setGiftExp(1500);
        ADVANCED_BOX.setPreferential(true);
        ADVANCED_BOX.setSubItemSampler(abSubItemSampler);
        items.add(ADVANCED_BOX);

        ADVANCED_BOX_2 = new Item("宏梦全屏", ItemType.BOX, IconKey.ADVANCED_BOX_2, StorageKey.ADVANCED_BOX_2_NUM);
        ADVANCED_BOX_2.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX_2.setValue(100000);
        ADVANCED_BOX_2.setExchangeable(true);
        ADVANCED_BOX_2.setExchangeCost(1500);
        ADVANCED_BOX_2.setGuessable(true);
        ADVANCED_BOX_2.setGiftExp(1500);
        ADVANCED_BOX_2.setPreferential(true);
        ADVANCED_BOX_2.setSubItemSampler(ab2SubItemSampler);
        items.add(ADVANCED_BOX_2);

        ADVANCED_BOX_C = new Item("星座全屏", ItemType.BOX, IconKey.ADVANCED_BOX_C, StorageKey.ADVANCED_BOX_C_NUM);
        ADVANCED_BOX_C.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX_C.setValue(100000);
        ADVANCED_BOX_C.setExchangeable(true);
        ADVANCED_BOX_C.setExchangeCost(1500);
        ADVANCED_BOX_C.setGiftExp(1500);
        ADVANCED_BOX_C.setPreferential(true);
        ADVANCED_BOX_C.setSubItemSampler(abcSubItemSampler);
        items.add(ADVANCED_BOX_C);

        ADVANCED_BOX_M = new Item("古堡全屏", ItemType.BOX, IconKey.ADVANCED_BOX_M, StorageKey.ADVANCED_BOX_M_NUM);
        // 多爆盒子
        ADVANCED_BOX_M.setPackedBox(true);
        ADVANCED_BOX_M.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX_M.setValue(100000);
        ADVANCED_BOX_M.setExchangeable(true);
        ADVANCED_BOX_M.setExchangeCost(1500);
        ADVANCED_BOX_M.setGiftExp(1500);
        ADVANCED_BOX_M.setPreferential(true);
        ADVANCED_BOX_M.setSubItemSampler(abmSubItemSampler);
        ADVANCED_BOX_M.setExtraSubItemSamplers(abmExtraSubItemSamplers);
        items.add(ADVANCED_BOX_M);

        ADVANCED_BOX_S = new Item("嘉年全屏", ItemType.BOX, IconKey.ADVANCED_BOX_S, StorageKey.ADVANCED_BOX_S_NUM);
        ADVANCED_BOX_S.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX_S.setValue(100000);
        ADVANCED_BOX_S.setExchangeable(true);
        ADVANCED_BOX_S.setExchangeCost(1500);
        ADVANCED_BOX_S.setGiftExp(1500);
        ADVANCED_BOX_S.setPreferential(true);
        ADVANCED_BOX_S.setSubItemSampler(absSubItemSampler);
        items.add(ADVANCED_BOX_S);

        ADVANCED_BOX_P = new Item("电玩全屏", ItemType.BOX, IconKey.ADVANCED_BOX_P, StorageKey.ADVANCED_BOX_P_NUM);
        ADVANCED_BOX_P.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX_P.setValue(100000);
        ADVANCED_BOX_P.setExchangeable(true);
        ADVANCED_BOX_P.setExchangeCost(1500);
        ADVANCED_BOX_P.setGiftExp(1500);
        ADVANCED_BOX_P.setPreferential(true);
        ADVANCED_BOX_P.setSubItemSampler(abpSubItemSampler);
        items.add(ADVANCED_BOX_P);

        ADVANCED_BOX_W = new Item("沧山全屏", ItemType.BOX, IconKey.ADVANCED_BOX_W, StorageKey.ADVANCED_BOX_W_NUM);
        ADVANCED_BOX_W.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX_W.setValue(100000);
        ADVANCED_BOX_W.setExchangeable(true);
        ADVANCED_BOX_W.setExchangeCost(1500);
        ADVANCED_BOX_W.setGiftExp(1500);
        ADVANCED_BOX_W.setPreferential(true);
        ADVANCED_BOX_W.setSubItemSampler(abwSubItemSampler);
        items.add(ADVANCED_BOX_W);

        ADVANCED_BOX_F = new Item("流华全屏", ItemType.BOX, IconKey.ADVANCED_BOX_F, StorageKey.ADVANCED_BOX_F_NUM);
        ADVANCED_BOX_F.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX_F.setValue(100000);
        ADVANCED_BOX_F.setExchangeable(true);
        ADVANCED_BOX_F.setExchangeCost(1500);
        ADVANCED_BOX_F.setGiftExp(1500);
        ADVANCED_BOX_F.setPreferential(true);
        ADVANCED_BOX_F.setSubItemSampler(abfSubItemSampler);
        items.add(ADVANCED_BOX_F);

        ADVANCED_BOX_O = new Item("奇堡全屏", ItemType.BOX, IconKey.ADVANCED_BOX_O, StorageKey.ADVANCED_BOX_O_NUM);
        ADVANCED_BOX_O.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX_O.setValue(100000);
        ADVANCED_BOX_O.setExchangeable(true);
        ADVANCED_BOX_O.setExchangeCost(1500);
        ADVANCED_BOX_O.setGiftExp(1500);
        ADVANCED_BOX_O.setPreferential(true);
        ADVANCED_BOX_O.setSubItemSampler(aboSubItemSampler);
        items.add(ADVANCED_BOX_O);

        ADVANCED_BOX_T = new Item("童话全屏", ItemType.BOX, IconKey.ADVANCED_BOX_T, StorageKey.ADVANCED_BOX_T_NUM);
        ADVANCED_BOX_T.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX_T.setValue(100000);
        ADVANCED_BOX_T.setExchangeable(true);
        ADVANCED_BOX_T.setExchangeCost(1500);
        ADVANCED_BOX_T.setGiftExp(1500);
        ADVANCED_BOX_T.setPreferential(true);
        ADVANCED_BOX_T.setSubItemSampler(abtSubItemSampler);
        items.add(ADVANCED_BOX_T);

        ADVANCED_BOX_N = new Item("幻夜全屏", ItemType.BOX, IconKey.ADVANCED_BOX_N, StorageKey.ADVANCED_BOX_N_NUM);
        ADVANCED_BOX_N.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX_N.setValue(100000);
        ADVANCED_BOX_N.setExchangeable(true);
        ADVANCED_BOX_N.setExchangeCost(1500);
        ADVANCED_BOX_N.setGiftExp(1500);
        ADVANCED_BOX_N.setPreferential(true);
        ADVANCED_BOX_N.setSubItemSampler(abnSubItemSampler);
        items.add(ADVANCED_BOX_N);

        ADVANCED_BOX_I = new Item("幻晶全屏", ItemType.BOX, IconKey.ADVANCED_BOX_I, StorageKey.ADVANCED_BOX_I_NUM);
        ADVANCED_BOX_I.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_BOX_I.setValue(100000);
        ADVANCED_BOX_I.setExchangeable(true);
        ADVANCED_BOX_I.setExchangeCost(1500);
        ADVANCED_BOX_I.setGiftExp(1500);
        ADVANCED_BOX_I.setPreferential(true);
        ADVANCED_BOX_I.setSubItemSampler(abiSubItemSampler);
        items.add(ADVANCED_BOX_I);

        // 辉煌
        DELUXE_BOX = new Item("木兰辉煌", ItemType.BOX, IconKey.DELUXE_BOX, StorageKey.DELUXE_BOX_NUM);
        DELUXE_BOX.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_BOX.setValue(300000);
        DELUXE_BOX.setExchangeable(true);
        DELUXE_BOX.setExchangeCost(4500);
        DELUXE_BOX.setGiftExp(4500);
        DELUXE_BOX.setPreferential(true);
        DELUXE_BOX.setSubItemSampler(dbSubItemSampler);
        items.add(DELUXE_BOX);

        DELUXE_BOX_2 = new Item("宏梦辉煌", ItemType.BOX, IconKey.DELUXE_BOX_2, StorageKey.DELUXE_BOX_2_NUM);
        DELUXE_BOX_2.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_BOX_2.setValue(300000);
        DELUXE_BOX_2.setExchangeable(true);
        DELUXE_BOX_2.setExchangeCost(4500);
        DELUXE_BOX_2.setGiftExp(4500);
        DELUXE_BOX_2.setPreferential(true);
        DELUXE_BOX_2.setSubItemSampler(db2SubItemSampler);
        items.add(DELUXE_BOX_2);

        DELUXE_BOX_S = new Item("嘉年辉煌", ItemType.BOX, IconKey.DELUXE_BOX_S, StorageKey.DELUXE_BOX_S_NUM);
        DELUXE_BOX_S.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_BOX_S.setValue(300000);
        DELUXE_BOX_S.setExchangeable(true);
        DELUXE_BOX_S.setExchangeCost(4500);
        DELUXE_BOX_S.setGiftExp(4500);
        DELUXE_BOX_S.setPreferential(true);
        DELUXE_BOX_S.setSubItemSampler(dbsSubItemSampler);
        items.add(DELUXE_BOX_S);

        DELUXE_BOX_P = new Item("电玩辉煌", ItemType.BOX, IconKey.DELUXE_BOX_P, StorageKey.DELUXE_BOX_P_NUM);
        DELUXE_BOX_P.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_BOX_P.setValue(300000);
        DELUXE_BOX_P.setExchangeable(true);
        DELUXE_BOX_P.setExchangeCost(4500);
        DELUXE_BOX_P.setGiftExp(4500);
        DELUXE_BOX_P.setPreferential(true);
        DELUXE_BOX_P.setSubItemSampler(dbpSubItemSampler);
        items.add(DELUXE_BOX_P);

        DELUXE_BOX_W = new Item("沧山辉煌", ItemType.BOX, IconKey.DELUXE_BOX_W, StorageKey.DELUXE_BOX_W_NUM);
        DELUXE_BOX_W.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_BOX_W.setValue(300000);
        DELUXE_BOX_W.setExchangeable(true);
        DELUXE_BOX_W.setExchangeCost(4500);
        DELUXE_BOX_W.setGiftExp(4500);
        DELUXE_BOX_W.setPreferential(true);
        DELUXE_BOX_W.setSubItemSampler(dbwSubItemSampler);
        items.add(DELUXE_BOX_W);

        DELUXE_BOX_F = new Item("流华辉煌", ItemType.BOX, IconKey.DELUXE_BOX_F, StorageKey.DELUXE_BOX_F_NUM);
        DELUXE_BOX_F.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_BOX_F.setValue(300000);
        DELUXE_BOX_F.setExchangeable(true);
        DELUXE_BOX_F.setExchangeCost(4500);
        DELUXE_BOX_F.setGiftExp(4500);
        DELUXE_BOX_F.setPreferential(true);
        DELUXE_BOX_F.setSubItemSampler(dbfSubItemSampler);
        items.add(DELUXE_BOX_F);

        DELUXE_BOX_O = new Item("奇堡辉煌", ItemType.BOX, IconKey.DELUXE_BOX_O, StorageKey.DELUXE_BOX_O_NUM);
        DELUXE_BOX_O.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_BOX_O.setValue(300000);
        DELUXE_BOX_O.setExchangeable(true);
        DELUXE_BOX_O.setExchangeCost(4500);
        DELUXE_BOX_O.setGiftExp(4500);
        DELUXE_BOX_O.setPreferential(true);
        DELUXE_BOX_O.setSubItemSampler(dboSubItemSampler);
        items.add(DELUXE_BOX_O);

        DELUXE_BOX_T = new Item("童话辉煌", ItemType.BOX, IconKey.DELUXE_BOX_T, StorageKey.DELUXE_BOX_T_NUM);
        DELUXE_BOX_T.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_BOX_T.setValue(300000);
        DELUXE_BOX_T.setExchangeable(true);
        DELUXE_BOX_T.setExchangeCost(4500);
        DELUXE_BOX_T.setGiftExp(4500);
        DELUXE_BOX_T.setPreferential(true);
        DELUXE_BOX_T.setSubItemSampler(dbtSubItemSampler);
        items.add(DELUXE_BOX_T);

        DELUXE_BOX_N = new Item("幻夜辉煌", ItemType.BOX, IconKey.DELUXE_BOX_N, StorageKey.DELUXE_BOX_N_NUM);
        DELUXE_BOX_N.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_BOX_N.setValue(300000);
        DELUXE_BOX_N.setExchangeable(true);
        DELUXE_BOX_N.setExchangeCost(4500);
        DELUXE_BOX_N.setGiftExp(4500);
        DELUXE_BOX_N.setPreferential(true);
        DELUXE_BOX_N.setSubItemSampler(dbnSubItemSampler);
        items.add(DELUXE_BOX_N);

        DELUXE_BOX_I = new Item("幻晶辉煌", ItemType.BOX, IconKey.DELUXE_BOX_I, StorageKey.DELUXE_BOX_I_NUM);
        DELUXE_BOX_I.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_BOX_I.setValue(300000);
        DELUXE_BOX_I.setExchangeable(true);
        DELUXE_BOX_I.setExchangeCost(4500);
        DELUXE_BOX_I.setGiftExp(4500);
        DELUXE_BOX_I.setPreferential(true);
        DELUXE_BOX_I.setSubItemSampler(dbiSubItemSampler);
        items.add(DELUXE_BOX_I);

        ADVANCED_GIFT = new Item("无暇天使", ItemType.GIFT, IconKey.ADVANCED_GIFT, StorageKey.ADVANCED_GIFT_NUM);
        ADVANCED_GIFT.setValue(1000000);
        ADVANCED_GIFT.setGiftPoints(160000);
        ADVANCED_GIFT.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT.setPreferential(true);
        items.add(ADVANCED_GIFT);

        ADVANCED_GIFT_21 = new Item("天地为笼", ItemType.GIFT, IconKey.ADVANCED_GIFT_21, StorageKey.ADVANCED_GIFT_21_NUM);
        ADVANCED_GIFT_21.setValue(1000000);
        ADVANCED_GIFT_21.setGiftPoints(160000);
        ADVANCED_GIFT_21.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_21.setPreferential(true);
        items.add(ADVANCED_GIFT_21);

        ADVANCED_GIFT_C = new Item("圣辉使徒", ItemType.GIFT, IconKey.ADVANCED_GIFT_C, StorageKey.ADVANCED_GIFT_C_NUM);
        ADVANCED_GIFT_C.setValue(1000000);
        ADVANCED_GIFT_C.setGiftPoints(160000);
        ADVANCED_GIFT_C.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_C.setPreferential(true);
        items.add(ADVANCED_GIFT_C);

        ADVANCED_GIFT_M = new Item("大漠灵狐", ItemType.GIFT, IconKey.ADVANCED_GIFT_M, StorageKey.ADVANCED_GIFT_M_NUM);
        ADVANCED_GIFT_M.setValue(1000000);
        ADVANCED_GIFT_M.setGiftPoints(160000);
        ADVANCED_GIFT_M.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_M.setPreferential(true);
        items.add(ADVANCED_GIFT_M);

        ADVANCED_GIFT_S = new Item("荣光女王", ItemType.GIFT, IconKey.ADVANCED_GIFT_S, StorageKey.ADVANCED_GIFT_S_NUM);
        ADVANCED_GIFT_S.setValue(1000000);
        ADVANCED_GIFT_S.setGiftPoints(160000);
        ADVANCED_GIFT_S.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_S.setPreferential(true);
        items.add(ADVANCED_GIFT_S);

        ADVANCED_GIFT_P = new Item("霓虹偶像", ItemType.GIFT, IconKey.ADVANCED_GIFT_P, StorageKey.ADVANCED_GIFT_P_NUM);
        ADVANCED_GIFT_P.setValue(1000000);
        ADVANCED_GIFT_P.setGiftPoints(160000);
        ADVANCED_GIFT_P.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_P.setPreferential(true);
        items.add(ADVANCED_GIFT_P);

        ADVANCED_GIFT_W = new Item("太虚圣主", ItemType.GIFT, IconKey.ADVANCED_GIFT_W, StorageKey.ADVANCED_GIFT_W_NUM);
        ADVANCED_GIFT_W.setValue(1000000);
        ADVANCED_GIFT_W.setGiftPoints(160000);
        ADVANCED_GIFT_W.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_W.setPreferential(true);
        items.add(ADVANCED_GIFT_W);

        ADVANCED_GIFT_O = new Item("万圣魔女", ItemType.GIFT, IconKey.ADVANCED_GIFT_O, StorageKey.ADVANCED_GIFT_O_NUM);
        ADVANCED_GIFT_O.setValue(1000000);
        ADVANCED_GIFT_O.setGiftPoints(160000);
        ADVANCED_GIFT_O.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_O.setPreferential(true);
        items.add(ADVANCED_GIFT_O);

        ADVANCED_GIFT_N = new Item("幻夜星轮", ItemType.GIFT, IconKey.ADVANCED_GIFT_N, StorageKey.ADVANCED_GIFT_N_NUM);
        ADVANCED_GIFT_N.setValue(1000000);
        ADVANCED_GIFT_N.setGiftPoints(160000);
        ADVANCED_GIFT_N.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_N.setPreferential(true);
        items.add(ADVANCED_GIFT_N);

        ADVANCED_GIFT_2 = new Item("白炽龙裔", ItemType.GIFT, IconKey.ADVANCED_GIFT_2, StorageKey.ADVANCED_GIFT_2_NUM);
        ADVANCED_GIFT_2.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_2.setValue(500000);
        ADVANCED_GIFT_2.setGiftPoints(80000);
        ADVANCED_GIFT_2.setPreferential(true);
        items.add(ADVANCED_GIFT_2);

        ADVANCED_GIFT_22 = new Item("伞下遨游", ItemType.GIFT, IconKey.ADVANCED_GIFT_22, StorageKey.ADVANCED_GIFT_22_NUM);
        ADVANCED_GIFT_22.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_22.setValue(500000);
        ADVANCED_GIFT_22.setGiftPoints(80000);
        ADVANCED_GIFT_22.setPreferential(true);
        items.add(ADVANCED_GIFT_22);

        ADVANCED_GIFT_S2 = new Item("星辰少女", ItemType.GIFT, IconKey.ADVANCED_GIFT_S2, StorageKey.ADVANCED_GIFT_S2_NUM);
        ADVANCED_GIFT_S2.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_S2.setValue(500000);
        ADVANCED_GIFT_S2.setGiftPoints(80000);
        ADVANCED_GIFT_S2.setPreferential(true);
        items.add(ADVANCED_GIFT_S2);

        ADVANCED_GIFT_P2 = new Item("暗裔门扉", ItemType.GIFT, IconKey.ADVANCED_GIFT_P2, StorageKey.ADVANCED_GIFT_P2_NUM);
        ADVANCED_GIFT_P2.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_P2.setValue(500000);
        ADVANCED_GIFT_P2.setGiftPoints(80000);
        ADVANCED_GIFT_P2.setPreferential(true);
        items.add(ADVANCED_GIFT_P2);

        ADVANCED_GIFT_W2 = new Item("火凤鎏金", ItemType.GIFT, IconKey.ADVANCED_GIFT_W2, StorageKey.ADVANCED_GIFT_W2_NUM);
        ADVANCED_GIFT_W2.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_W2.setValue(500000);
        ADVANCED_GIFT_W2.setGiftPoints(80000);
        ADVANCED_GIFT_W2.setPreferential(true);
        items.add(ADVANCED_GIFT_W2);

        ADVANCED_GIFT_W22 = new Item("渊晶之蝎", ItemType.GIFT, IconKey.ADVANCED_GIFT_W22, StorageKey.ADVANCED_GIFT_W22_NUM);
        ADVANCED_GIFT_W22.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_W22.setValue(500000);
        ADVANCED_GIFT_W22.setGiftPoints(80000);
        ADVANCED_GIFT_W22.setPreferential(true);
        items.add(ADVANCED_GIFT_W22);

        ADVANCED_GIFT_O2 = new Item("绯月女爵", ItemType.GIFT, IconKey.ADVANCED_GIFT_O2, StorageKey.ADVANCED_GIFT_O2_NUM);
        ADVANCED_GIFT_O2.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_O2.setValue(500000);
        ADVANCED_GIFT_O2.setGiftPoints(80000);
        ADVANCED_GIFT_O2.setPreferential(true);
        items.add(ADVANCED_GIFT_O2);

        ADVANCED_GIFT_N2 = new Item("星云之箭", ItemType.GIFT, IconKey.ADVANCED_GIFT_N2, StorageKey.ADVANCED_GIFT_N2_NUM);
        ADVANCED_GIFT_N2.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_N2.setValue(500000);
        ADVANCED_GIFT_N2.setGiftPoints(80000);
        ADVANCED_GIFT_N2.setPreferential(true);
        items.add(ADVANCED_GIFT_N2);

        ADVANCED_GIFT_N22 = new Item("星海夜航", ItemType.GIFT, IconKey.ADVANCED_GIFT_N22, StorageKey.ADVANCED_GIFT_N22_NUM);
        ADVANCED_GIFT_N22.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_N22.setValue(500000);
        ADVANCED_GIFT_N22.setGiftPoints(80000);
        ADVANCED_GIFT_N22.setPreferential(true);
        items.add(ADVANCED_GIFT_N22);

        ADVANCED_GIFT_23 = new Item("棋逢对手", ItemType.GIFT, IconKey.ADVANCED_GIFT_23, StorageKey.ADVANCED_GIFT_23_NUM);
        ADVANCED_GIFT_23.setValue(1500000);
        ADVANCED_GIFT_23.setGiftPoints(240000);
        ADVANCED_GIFT_23.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ADVANCED_GIFT_23.setPreferential(true);
        items.add(ADVANCED_GIFT_23);

        DELUXE_GIFT = new Item("情定爱琴海", ItemType.GIFT, IconKey.DELUXE_GIFT, StorageKey.DELUXE_GIFT_NUM);
        DELUXE_GIFT.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_GIFT.setValue(1888888);
        DELUXE_GIFT.setGiftPoints(666666);
        DELUXE_GIFT.setPreferential(true);
        items.add(DELUXE_GIFT);

        DELUXE_GIFT_2 = new Item("爱之天使号", ItemType.GIFT, IconKey.DELUXE_GIFT_2, StorageKey.DELUXE_GIFT_2_NUM);
        DELUXE_GIFT_2.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_GIFT_2.setValue(1888888);
        DELUXE_GIFT_2.setGiftPoints(566666);
        DELUXE_GIFT_2.setPreferential(true);
        items.add(DELUXE_GIFT_2);

        DELUXE_GIFT_3 = new Item("玫瑰跑车-青花瓷", ItemType.GIFT, IconKey.DELUXE_GIFT_3, StorageKey.DELUXE_GIFT_3_NUM);
        DELUXE_GIFT_3.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_GIFT_3.setValue(1888888);
        DELUXE_GIFT_3.setGiftPoints(666666);
        DELUXE_GIFT_3.setPreferential(true);
        items.add(DELUXE_GIFT_3);

        DELUXE_GIFT_4 = new Item("玫瑰跑车", ItemType.GIFT, IconKey.DELUXE_GIFT_4, StorageKey.DELUXE_GIFT_4_NUM);
        DELUXE_GIFT_4.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_GIFT_4.setValue(1888888);
        DELUXE_GIFT_4.setGiftPoints(299999);
        DELUXE_GIFT_4.setPreferential(true);
        items.add(DELUXE_GIFT_4);

        DELUXE_GIFT_5 = new Item("玫瑰跑车-神龙", ItemType.GIFT, IconKey.DELUXE_GIFT_5, StorageKey.DELUXE_GIFT_5_NUM);
        DELUXE_GIFT_5.setValue(1888888);
        DELUXE_GIFT_5.setGiftPoints(666666);
        DELUXE_GIFT_5.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_GIFT_5.setPreferential(true);
        items.add(DELUXE_GIFT_5);

        DELUXE_GIFT_6 = new Item("玫瑰跑车-银河", ItemType.GIFT, IconKey.DELUXE_GIFT_6, StorageKey.DELUXE_GIFT_6_NUM);
        DELUXE_GIFT_6.setValue(5200000);
        DELUXE_GIFT_6.setGiftPoints(1688888);
        DELUXE_GIFT_6.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_GIFT_6.setPreferential(true);
        items.add(DELUXE_GIFT_6);

        DELUXE_GIFT_7 = new Item("玫瑰跑车-玄凤", ItemType.GIFT, IconKey.DELUXE_GIFT_7, StorageKey.DELUXE_GIFT_7_NUM);
        DELUXE_GIFT_7.setValue(1888888);
        DELUXE_GIFT_7.setGiftPoints(666666);
        DELUXE_GIFT_7.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_GIFT_7.setPreferential(true);
        items.add(DELUXE_GIFT_7);

        DELUXE_GIFT_8 = new Item("玫瑰跑车-天狼", ItemType.GIFT, IconKey.DELUXE_GIFT_8, StorageKey.DELUXE_GIFT_8_NUM);
        DELUXE_GIFT_8.setValue(1888888);
        DELUXE_GIFT_8.setGiftPoints(666666);
        DELUXE_GIFT_8.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_GIFT_8.setPreferential(true);
        items.add(DELUXE_GIFT_8);

        DELUXE_GIFT_9 = new Item("玫瑰跑车-金乌", ItemType.GIFT, IconKey.DELUXE_GIFT_9, StorageKey.DELUXE_GIFT_9_NUM);
        DELUXE_GIFT_9.setValue(1888888);
        DELUXE_GIFT_9.setGiftPoints(666666);
        DELUXE_GIFT_9.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_GIFT_9.setPreferential(true);
        items.add(DELUXE_GIFT_9);

        DELUXE_GIFT_10 = new Item("太乙·皆为虚妄", ItemType.GIFT, IconKey.DELUXE_GIFT_10, StorageKey.DELUXE_GIFT_10_NUM);
        DELUXE_GIFT_10.setValue(1888888);
        DELUXE_GIFT_10.setGiftPoints(666666);
        DELUXE_GIFT_10.setHighlightColor(GColor.ULTIMATE_QUALITY);
        DELUXE_GIFT_10.setPreferential(true);
        items.add(DELUXE_GIFT_10);

        ULTIMATE_GIFT = new Item("起源·应龙", ItemType.GIFT, IconKey.ULTIMATE_GIFT, StorageKey.ULTIMATE_GIFT_NUM);
        ULTIMATE_GIFT.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ULTIMATE_GIFT.setValue(2888888);
        ULTIMATE_GIFT.setGiftPoints(888888);
        ULTIMATE_GIFT.setPreferential(true);
        items.add(ULTIMATE_GIFT);

        ULTIMATE_GIFT_2 = new Item("起源·黑洞", ItemType.GIFT, IconKey.ULTIMATE_GIFT_2, StorageKey.ULTIMATE_GIFT_2_NUM);
        ULTIMATE_GIFT_2.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ULTIMATE_GIFT_2.setValue(2888888);
        ULTIMATE_GIFT_2.setGiftPoints(888888);
        ULTIMATE_GIFT_2.setPreferential(true);
        items.add(ULTIMATE_GIFT_2);

        ULTIMATE_GIFT_3 = new Item("起源·银河", ItemType.GIFT, IconKey.ULTIMATE_GIFT_3, StorageKey.ULTIMATE_GIFT_3_NUM);
        ULTIMATE_GIFT_3.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ULTIMATE_GIFT_3.setValue(2888888);
        ULTIMATE_GIFT_3.setGiftPoints(888888);
        ULTIMATE_GIFT_3.setPreferential(true);
        items.add(ULTIMATE_GIFT_3);

        ULTIMATE_GIFT_4 = new Item("起源·星陨", ItemType.GIFT, IconKey.ULTIMATE_GIFT_4, StorageKey.ULTIMATE_GIFT_4_NUM);
        ULTIMATE_GIFT_4.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ULTIMATE_GIFT_4.setValue(2888888);
        ULTIMATE_GIFT_4.setGiftPoints(888888);
        ULTIMATE_GIFT_4.setPreferential(true);
        items.add(ULTIMATE_GIFT_4);

        TICKET = new Item("嘉年华孢子兑换券", ItemType.SKIN, IconKey.TICKET, StorageKey.TICKET);
        TICKET.setHighlightColor(GColor.ULTIMATE_QUALITY);
        TICKET.setShowExp(16888);
        TICKET.setPreferential(true);
        items.add(TICKET);

        SKIN1 = new Item("好吃的骨头", ItemType.SKIN, IconKey.SKIN1, StorageKey.SKIN1_NUM);
        SKIN1.setHighlightColor(GColor.ULTIMATE_QUALITY);
        SKIN1.setShowExp(6666);
        SKIN1.setPreferential(true);
        items.add(SKIN1);

        SKIN2 = new Item("丘比特", ItemType.SKIN, IconKey.SKIN2, StorageKey.SKIN2_NUM);
        SKIN2.setHighlightColor(GColor.ULTIMATE_QUALITY);
        SKIN2.setShowExp(8888);
        SKIN2.setPreferential(true);
        items.add(SKIN2);

        SKIN3 = new Item("王子", ItemType.SKIN, IconKey.SKIN3, StorageKey.SKIN3_NUM);
        SKIN3.setHighlightColor(GColor.ULTIMATE_QUALITY);
        SKIN3.setShowExp(3333);
        SKIN3.setPreferential(true);
        items.add(SKIN3);

        SKIN4 = new Item("公主", ItemType.SKIN, IconKey.SKIN4, StorageKey.SKIN4_NUM);
        SKIN4.setHighlightColor(GColor.ULTIMATE_QUALITY);
        SKIN4.setShowExp(3333);
        SKIN4.setPreferential(true);
        items.add(SKIN4);
    }

    // 盲盒物品
    private static void initBoxSubItem() {
        // 小盒子
        BB4_GIFT = new Item("胡萝卜软糖", ItemType.GIFT, IconKey.BB4_GIFT, StorageKey.BB4_GIFT_NUM);
        BB4_GIFT.setValue(400);
        BB4_GIFT.setGiftPoints(64);
        items.add(BB4_GIFT);

        BB5_GIFT = new Item("爱心信号枪", ItemType.GIFT, IconKey.BB5_GIFT, StorageKey.BB5_GIFT_NUM);
        BB5_GIFT.setValue(400);
        BB5_GIFT.setGiftPoints(64);
        items.add(BB5_GIFT);

        BB6_GIFT = new Item("甜蜜小熊", ItemType.GIFT, IconKey.BB6_GIFT, StorageKey.BB6_GIFT_NUM);
        BB6_GIFT.setValue(1000);
        BB6_GIFT.setGiftPoints(160);
        items.add(BB6_GIFT);

        BB7_GIFT = new Item("星愿熊熊", ItemType.GIFT, IconKey.BB7_GIFT, StorageKey.BB7_GIFT_NUM);
        BB7_GIFT.setValue(1000);
        BB7_GIFT.setGiftPoints(160);
        items.add(BB7_GIFT);

        BB8_GIFT = new Item("玫瑰小熊", ItemType.GIFT, IconKey.BB8_GIFT, StorageKey.BB8_GIFT_NUM);
        BB8_GIFT.setValue(2000);
        BB8_GIFT.setGiftPoints(320);
        items.add(BB8_GIFT);

        BB9_GIFT = new Item("樱花伞", ItemType.GIFT, IconKey.BB9_GIFT, StorageKey.BB9_GIFT_NUM);
        BB9_GIFT.setValue(4000);
        BB9_GIFT.setGiftPoints(640);
        items.add(BB9_GIFT);

        // 大盒子
        RB1_GIFT = new Item("爱心飞艇", ItemType.GIFT, IconKey.RB1_GIFT, StorageKey.RB1_GIFT_NUM);
        RB1_GIFT.setValue(10000);
        RB1_GIFT.setGiftPoints(1600);
        items.add(RB1_GIFT);

        RB2_GIFT = new Item("爱心电话亭", ItemType.GIFT, IconKey.RB2_GIFT, StorageKey.RB2_GIFT_NUM);
        RB2_GIFT.setValue(10000);
        RB2_GIFT.setGiftPoints(1600);
        items.add(RB2_GIFT);

        RB3_GIFT = new Item("爱心魔法棒", ItemType.GIFT, IconKey.RB3_GIFT, StorageKey.RB3_GIFT_NUM);
        RB3_GIFT.setValue(10000);
        RB3_GIFT.setGiftPoints(1600);
        items.add(RB3_GIFT);

        RB4_GIFT = new Item("金丝雀爱巢", ItemType.GIFT, IconKey.RB4_GIFT, StorageKey.RB4_GIFT_NUM);
        RB4_GIFT.setValue(10000);
        RB4_GIFT.setGiftPoints(1600);
        items.add(RB4_GIFT);

        RB5_GIFT = new Item("游艇", ItemType.GIFT, IconKey.RB5_GIFT, StorageKey.RB5_GIFT_NUM);
        RB5_GIFT.setValue(20000);
        RB5_GIFT.setGiftPoints(3200);
        RB5_GIFT.setFragment(true);
        items.add(RB5_GIFT);

        RB6_GIFT = new Item("钻石手表", ItemType.GIFT, IconKey.RB6_GIFT, StorageKey.RB6_GIFT_NUM);
        RB6_GIFT.setValue(20000);
        RB6_GIFT.setGiftPoints(3200);
        RB6_GIFT.setFragment(true);
        items.add(RB6_GIFT);

        RB7_GIFT = new Item("水晶竖琴", ItemType.GIFT, IconKey.RB7_GIFT, StorageKey.RB7_GIFT_NUM);
        RB7_GIFT.setValue(30000);
        RB7_GIFT.setGiftPoints(4800);
        RB7_GIFT.setFragment(true);
        items.add(RB7_GIFT);

        RB8_GIFT = new Item("理想国", ItemType.GIFT, IconKey.RB8_GIFT, StorageKey.RB8_GIFT_NUM);
        RB8_GIFT.setValue(100000);
        RB8_GIFT.setGiftPoints(16000);
        items.add(RB8_GIFT);

        RB21_GIFT = new Item("虹猫", ItemType.GIFT, IconKey.RB21_GIFT, StorageKey.RB21_GIFT_NUM);
        RB21_GIFT.setValue(10000);
        RB21_GIFT.setGiftPoints(1600);
        items.add(RB21_GIFT);

        RB22_GIFT = new Item("蓝兔", ItemType.GIFT, IconKey.RB22_GIFT, StorageKey.RB22_GIFT_NUM);
        RB22_GIFT.setValue(10000);
        RB22_GIFT.setGiftPoints(1600);
        items.add(RB22_GIFT);

        RB23_GIFT = new Item("大奔", ItemType.GIFT, IconKey.RB23_GIFT, StorageKey.RB23_GIFT_NUM);
        RB23_GIFT.setValue(10000);
        RB23_GIFT.setGiftPoints(1600);
        items.add(RB23_GIFT);

        RB24_GIFT = new Item("黑小虎", ItemType.GIFT, IconKey.RB24_GIFT, StorageKey.RB24_GIFT_NUM);
        RB24_GIFT.setValue(10000);
        RB24_GIFT.setGiftPoints(1600);
        items.add(RB24_GIFT);

        RB25_GIFT = new Item("莎丽", ItemType.GIFT, IconKey.RB25_GIFT, StorageKey.RB25_GIFT_NUM);
        RB25_GIFT.setValue(20000);
        RB25_GIFT.setGiftPoints(3200);
        items.add(RB25_GIFT);

        RB26_GIFT = new Item("逗逗", ItemType.GIFT, IconKey.RB26_GIFT, StorageKey.RB26_GIFT_NUM);
        RB26_GIFT.setValue(20000);
        RB26_GIFT.setGiftPoints(3200);
        items.add(RB26_GIFT);

        RB27_GIFT = new Item("跳跳", ItemType.GIFT, IconKey.RB27_GIFT, StorageKey.RB27_GIFT_NUM);
        RB27_GIFT.setValue(30000);
        RB27_GIFT.setGiftPoints(4800);
        items.add(RB27_GIFT);

        RB28_GIFT = new Item("达达", ItemType.GIFT, IconKey.RB28_GIFT, StorageKey.RB28_GIFT_NUM);
        RB28_GIFT.setValue(30000);
        RB28_GIFT.setGiftPoints(4800);
        items.add(RB28_GIFT);

        RB29_GIFT = new Item("紫兔", ItemType.GIFT, IconKey.RB29_GIFT, StorageKey.RB29_GIFT_NUM);
        RB29_GIFT.setValue(50000);
        RB29_GIFT.setGiftPoints(8000);
        items.add(RB29_GIFT);

        RB210_GIFT = new Item("七剑合璧", ItemType.GIFT, IconKey.RB210_GIFT, StorageKey.RB210_GIFT_NUM);
        RB210_GIFT.setValue(100000);
        RB210_GIFT.setGiftPoints(16000);
        items.add(RB210_GIFT);

        RBC1_GIFT = new Item("幻光序章", ItemType.GIFT, IconKey.RBC1_GIFT, StorageKey.RBC1_GIFT_NUM);
        RBC1_GIFT.setValue(10000);
        RBC1_GIFT.setGiftPoints(1600);
        items.add(RBC1_GIFT);

        RBC2_GIFT = new Item("星穹棋域", ItemType.GIFT, IconKey.RBC2_GIFT, StorageKey.RBC2_GIFT_NUM);
        RBC2_GIFT.setValue(10000);
        RBC2_GIFT.setGiftPoints(1600);
        items.add(RBC2_GIFT);

        RBC3_GIFT = new Item("幻夜绮宴", ItemType.GIFT, IconKey.RBC3_GIFT, StorageKey.RBC3_GIFT_NUM);
        RBC3_GIFT.setValue(10000);
        RBC3_GIFT.setGiftPoints(1600);
        items.add(RBC3_GIFT);

        RBC4_GIFT = new Item("圣谕星镰", ItemType.GIFT, IconKey.RBC4_GIFT, StorageKey.RBC4_GIFT_NUM);
        RBC4_GIFT.setValue(10000);
        RBC4_GIFT.setGiftPoints(1600);
        items.add(RBC4_GIFT);

        RBC8_GIFT = new Item("月翎惊弦", ItemType.GIFT, IconKey.RBC8_GIFT, StorageKey.RBC8_GIFT_NUM);
        RBC8_GIFT.setValue(100000);
        RBC8_GIFT.setGiftPoints(16000);
        items.add(RBC8_GIFT);

        RBM1_GIFT = new Item("尊贵南瓜爵", ItemType.GIFT, IconKey.RBM1_GIFT, StorageKey.RBM1_GIFT_NUM);
        RBM1_GIFT.setValue(10000);
        RBM1_GIFT.setGiftPoints(1600);
        items.add(RBM1_GIFT);

        RBM2_GIFT = new Item("南瓜鬼骑士", ItemType.GIFT, IconKey.RBM2_GIFT, StorageKey.RBM2_GIFT_NUM);
        RBM2_GIFT.setValue(10000);
        RBM2_GIFT.setGiftPoints(1600);
        items.add(RBM2_GIFT);

        RBM3_GIFT = new Item("南瓜捣蛋鬼", ItemType.GIFT, IconKey.RBM3_GIFT, StorageKey.RBM3_GIFT_NUM);
        RBM3_GIFT.setValue(10000);
        RBM3_GIFT.setGiftPoints(1600);
        items.add(RBM3_GIFT);

        RBM4_GIFT = new Item("净灵南瓜巫", ItemType.GIFT, IconKey.RBM4_GIFT, StorageKey.RBM4_GIFT_NUM);
        RBM4_GIFT.setValue(10000);
        RBM4_GIFT.setGiftPoints(1600);
        items.add(RBM4_GIFT);

        RBM8_GIFT = new Item("梦魇之灾", ItemType.GIFT, IconKey.RBM8_GIFT, StorageKey.RBM8_GIFT_NUM);
        RBM8_GIFT.setValue(100000);
        RBM8_GIFT.setGiftPoints(16000);
        items.add(RBM8_GIFT);

        RBS1_GIFT = new Item("嘉年小船", ItemType.GIFT, IconKey.RBS1_GIFT, StorageKey.RBS1_GIFT_NUM);
        RBS1_GIFT.setValue(10000);
        RBS1_GIFT.setGiftPoints(1600);
        items.add(RBS1_GIFT);

        RBS2_GIFT = new Item("嘉年木马", ItemType.GIFT, IconKey.RBS2_GIFT, StorageKey.RBS2_GIFT_NUM);
        RBS2_GIFT.setValue(10000);
        RBS2_GIFT.setGiftPoints(1600);
        items.add(RBS2_GIFT);

        RBS3_GIFT = new Item("嘉年圣杯", ItemType.GIFT, IconKey.RBS3_GIFT, StorageKey.RBS3_GIFT_NUM);
        RBS3_GIFT.setValue(10000);
        RBS3_GIFT.setGiftPoints(1600);
        items.add(RBS3_GIFT);

        RBS4_GIFT = new Item("嘉年金冠", ItemType.GIFT, IconKey.RBS4_GIFT, StorageKey.RBS4_GIFT_NUM);
        RBS4_GIFT.setValue(10000);
        RBS4_GIFT.setGiftPoints(1600);
        items.add(RBS4_GIFT);

        RBS8_GIFT = new Item("殿堂之舞", ItemType.GIFT, IconKey.RBS8_GIFT, StorageKey.RBS8_GIFT_NUM);
        RBS8_GIFT.setValue(100000);
        RBS8_GIFT.setGiftPoints(16000);
        items.add(RBS8_GIFT);

        RBP1_GIFT = new Item("电玩王冠", ItemType.GIFT, IconKey.RBP1_GIFT, StorageKey.RBP1_GIFT_NUM);
        RBP1_GIFT.setValue(10000);
        RBP1_GIFT.setGiftPoints(1600);
        items.add(RBP1_GIFT);

        RBP2_GIFT = new Item("电玩宝箱", ItemType.GIFT, IconKey.RBP2_GIFT, StorageKey.RBP2_GIFT_NUM);
        RBP2_GIFT.setValue(10000);
        RBP2_GIFT.setGiftPoints(1600);
        items.add(RBP2_GIFT);

        RBP3_GIFT = new Item("电玩机", ItemType.GIFT, IconKey.RBP3_GIFT, StorageKey.RBP3_GIFT_NUM);
        RBP3_GIFT.setValue(10000);
        RBP3_GIFT.setGiftPoints(1600);
        items.add(RBP3_GIFT);

        RBP4_GIFT = new Item("电玩机器人", ItemType.GIFT, IconKey.RBP4_GIFT, StorageKey.RBP4_GIFT_NUM);
        RBP4_GIFT.setValue(10000);
        RBP4_GIFT.setGiftPoints(1600);
        items.add(RBP4_GIFT);

        RBP8_GIFT = new Item("幻界远征", ItemType.GIFT, IconKey.RBP8_GIFT, StorageKey.RBP8_GIFT_NUM);
        RBP8_GIFT.setValue(100000);
        RBP8_GIFT.setGiftPoints(16000);
        items.add(RBP8_GIFT);

        RBW1_GIFT = new Item("青玉令", ItemType.GIFT, IconKey.RBW1_GIFT, StorageKey.RBW1_GIFT_NUM);
        RBW1_GIFT.setValue(10000);
        RBW1_GIFT.setGiftPoints(1600);
        items.add(RBW1_GIFT);

        RBW2_GIFT = new Item("星枢匣", ItemType.GIFT, IconKey.RBW2_GIFT, StorageKey.RBW2_GIFT_NUM);
        RBW2_GIFT.setValue(10000);
        RBW2_GIFT.setGiftPoints(1600);
        items.add(RBW2_GIFT);

        RBW3_GIFT = new Item("流光刃", ItemType.GIFT, IconKey.RBW3_GIFT, StorageKey.RBW3_GIFT_NUM);
        RBW3_GIFT.setValue(10000);
        RBW3_GIFT.setGiftPoints(1600);
        items.add(RBW3_GIFT);

        RBW4_GIFT = new Item("天机仪", ItemType.GIFT, IconKey.RBW4_GIFT, StorageKey.RBW4_GIFT_NUM);
        RBW4_GIFT.setValue(10000);
        RBW4_GIFT.setGiftPoints(1600);
        items.add(RBW4_GIFT);

        RBW8_GIFT = new Item("山河卷", ItemType.GIFT, IconKey.RBW8_GIFT, StorageKey.RBW8_GIFT_NUM);
        RBW8_GIFT.setValue(100000);
        RBW8_GIFT.setGiftPoints(16000);
        items.add(RBW8_GIFT);

        RBO1_GIFT = new Item("喵喵巫师", ItemType.GIFT, IconKey.RBO1_GIFT, StorageKey.RBO1_GIFT_NUM);
        RBO1_GIFT.setValue(10000);
        RBO1_GIFT.setGiftPoints(1600);
        items.add(RBO1_GIFT);

        RBO2_GIFT = new Item("魔典幽灵", ItemType.GIFT, IconKey.RBO2_GIFT, StorageKey.RBO2_GIFT_NUM);
        RBO2_GIFT.setValue(10000);
        RBO2_GIFT.setGiftPoints(1600);
        items.add(RBO2_GIFT);

        RBO3_GIFT = new Item("小魂灯", ItemType.GIFT, IconKey.RBO3_GIFT, StorageKey.RBO3_GIFT_NUM);
        RBO3_GIFT.setValue(10000);
        RBO3_GIFT.setGiftPoints(1600);
        items.add(RBO3_GIFT);

        RBO4_GIFT = new Item("南瓜马车", ItemType.GIFT, IconKey.RBO4_GIFT, StorageKey.RBO4_GIFT_NUM);
        RBO4_GIFT.setValue(10000);
        RBO4_GIFT.setGiftPoints(1600);
        items.add(RBO4_GIFT);

        RBO8_GIFT = new Item("秋夜守卫", ItemType.GIFT, IconKey.RBO8_GIFT, StorageKey.RBO8_GIFT_NUM);
        RBO8_GIFT.setValue(100000);
        RBO8_GIFT.setGiftPoints(16000);
        items.add(RBO8_GIFT);

        RBN1_GIFT = new Item("星海指南", ItemType.GIFT, IconKey.RBN1_GIFT, StorageKey.RBN1_GIFT_NUM);
        RBN1_GIFT.setValue(10000);
        RBN1_GIFT.setGiftPoints(1600);
        items.add(RBN1_GIFT);

        RBN2_GIFT = new Item("璀璨星徽", ItemType.GIFT, IconKey.RBN2_GIFT, StorageKey.RBN2_GIFT_NUM);
        RBN2_GIFT.setValue(10000);
        RBN2_GIFT.setGiftPoints(1600);
        items.add(RBN2_GIFT);

        RBN3_GIFT = new Item("琉璃伞", ItemType.GIFT, IconKey.RBN3_GIFT, StorageKey.RBN3_GIFT_NUM);
        RBN3_GIFT.setValue(10000);
        RBN3_GIFT.setGiftPoints(1600);
        items.add(RBN3_GIFT);

        RBN4_GIFT = new Item("银河特快", ItemType.GIFT, IconKey.RBN4_GIFT, StorageKey.RBN4_GIFT_NUM);
        RBN4_GIFT.setValue(10000);
        RBN4_GIFT.setGiftPoints(1600);
        items.add(RBN4_GIFT);

        RBN8_GIFT = new Item("时空枢纽", ItemType.GIFT, IconKey.RBN8_GIFT, StorageKey.RBN8_GIFT_NUM);
        RBN8_GIFT.setValue(100000);
        RBN8_GIFT.setGiftPoints(16000);
        items.add(RBN8_GIFT);

        // 全屏
        AB1_GIFT = new Item("陪你去看流星雨", ItemType.GIFT, IconKey.AB1_GIFT, StorageKey.AB1_GIFT_NUM);
        AB1_GIFT.setValue(100000);
        AB1_GIFT.setGiftPoints(16000);
        items.add(AB1_GIFT);

        AB2_GIFT = new Item("倾城绝恋", ItemType.GIFT, IconKey.AB2_GIFT, StorageKey.AB2_GIFT_NUM);
        AB2_GIFT.setValue(100000);
        AB2_GIFT.setGiftPoints(30000);
        items.add(AB2_GIFT);

        AB3_GIFT = new Item("倾世一诺", ItemType.GIFT, IconKey.AB3_GIFT, StorageKey.AB3_GIFT_NUM);
        AB3_GIFT.setValue(100000);
        AB3_GIFT.setGiftPoints(16000);
        items.add(AB3_GIFT);

        AB5_GIFT = new Item("战争女王", ItemType.GIFT, IconKey.AB5_GIFT, StorageKey.AB5_GIFT_NUM);
        AB5_GIFT.setValue(300000);
        AB5_GIFT.setGiftPoints(48000);
        items.add(AB5_GIFT);

        AB6_GIFT = new Item("招福舞狮", ItemType.GIFT, IconKey.AB6_GIFT, StorageKey.AB6_GIFT_NUM);
        AB6_GIFT.setValue(50000);
        AB6_GIFT.setGiftPoints(8000);
        items.add(AB6_GIFT);

        AB25_GIFT = new Item("威风祥麟", ItemType.GIFT, IconKey.AB25_GIFT, StorageKey.AB25_GIFT_NUM);
        AB25_GIFT.setValue(188888);
        AB25_GIFT.setGiftPoints(30000);
        items.add(AB25_GIFT);

        AB26_GIFT = new Item("父爱如山", ItemType.GIFT, IconKey.AB26_GIFT, StorageKey.AB26_GIFT_NUM);
        AB26_GIFT.setValue(188888);
        AB26_GIFT.setGiftPoints(30000);
        items.add(AB26_GIFT);

        AB27_GIFT = new Item("七侠团聚", ItemType.GIFT, IconKey.AB27_GIFT, StorageKey.AB27_GIFT_NUM);
        AB27_GIFT.setValue(300000);
        AB27_GIFT.setGiftPoints(48000);
        items.add(AB27_GIFT);

        AB28_GIFT = new Item("虹运当头", ItemType.GIFT, IconKey.AB28_GIFT, StorageKey.AB28_GIFT_NUM);
        AB28_GIFT.setValue(300000);
        AB28_GIFT.setGiftPoints(48000);
        items.add(AB28_GIFT);

        ABC5_GIFT = new Item("永锢星蝎", ItemType.GIFT, IconKey.ABC5_GIFT, StorageKey.ABC5_GIFT_NUM);
        ABC5_GIFT.setValue(500000);
        ABC5_GIFT.setGiftPoints(80000);
        ABC5_GIFT.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ABC5_GIFT.setPreferential(true);
        items.add(ABC5_GIFT);

        ABM6_GIFT = new Item("塞北夜游", ItemType.GIFT, IconKey.ABM6_GIFT, StorageKey.ABM6_GIFT_NUM);
        ABM6_GIFT.setValue(300000);
        ABM6_GIFT.setGiftPoints(48000);
        items.add(ABM6_GIFT);

        ABM7_GIFT = new Item("丝绸之路", ItemType.GIFT, IconKey.ABM7_GIFT, StorageKey.ABM7_GIFT_NUM);
        ABM7_GIFT.setValue(500000);
        ABM7_GIFT.setGiftPoints(80000);
        ABM7_GIFT.setHighlightColor(GColor.ULTIMATE_QUALITY);
        ABM7_GIFT.setPreferential(true);
        items.add(ABM7_GIFT);

        ABS5_GIFT = new Item("黄眼白龙", ItemType.GIFT, IconKey.ABS5_GIFT, StorageKey.ABS5_GIFT_NUM);
        ABS5_GIFT.setValue(300000);
        ABS5_GIFT.setGiftPoints(48000);
        items.add(ABS5_GIFT);

        ABP5_GIFT = new Item("电玩之城", ItemType.GIFT, IconKey.ABP5_GIFT, StorageKey.ABP5_GIFT_NUM);
        ABP5_GIFT.setValue(300000);
        ABP5_GIFT.setGiftPoints(48000);
        items.add(ABP5_GIFT);

        ABW5_GIFT = new Item("鸿蒙钟", ItemType.GIFT, IconKey.ABW5_GIFT, StorageKey.ABW5_GIFT_NUM);
        ABW5_GIFT.setValue(300000);
        ABW5_GIFT.setGiftPoints(48000);
        items.add(ABW5_GIFT);

        ABF4_GIFT = new Item("心弦恋歌", ItemType.GIFT, IconKey.ABF4_GIFT, StorageKey.ABF4_GIFT_NUM);
        ABF4_GIFT.setValue(100000);
        ABF4_GIFT.setGiftPoints(16000);
        items.add(ABF4_GIFT);

        ABF5_GIFT = new Item("红月夜曲", ItemType.GIFT, IconKey.ABF5_GIFT, StorageKey.ABF5_GIFT_NUM);
        ABF5_GIFT.setValue(300000);
        ABF5_GIFT.setGiftPoints(48000);
        items.add(ABF5_GIFT);

        ABO5_GIFT = new Item("霜月蛛后", ItemType.GIFT, IconKey.ABO5_GIFT, StorageKey.ABO5_GIFT_NUM);
        ABO5_GIFT.setValue(300000);
        ABO5_GIFT.setGiftPoints(48000);
        items.add(ABO5_GIFT);

        ABT4_GIFT = new Item("星海寻踪", ItemType.GIFT, IconKey.ABT4_GIFT, StorageKey.ABT4_GIFT_NUM);
        ABT4_GIFT.setValue(100000);
        ABT4_GIFT.setGiftPoints(16000);
        items.add(ABT4_GIFT);

        ABT5_GIFT = new Item("幻夜茶会", ItemType.GIFT, IconKey.ABT5_GIFT, StorageKey.ABT5_GIFT_NUM);
        ABT5_GIFT.setValue(300000);
        ABT5_GIFT.setGiftPoints(48000);
        items.add(ABT5_GIFT);

        ABN5_GIFT = new Item("星夜领航员", ItemType.GIFT, IconKey.ABN5_GIFT, StorageKey.ABN5_GIFT_NUM);
        ABN5_GIFT.setValue(300000);
        ABN5_GIFT.setGiftPoints(48000);
        items.add(ABN5_GIFT);

        ABI4_GIFT = new Item("轨道假日", ItemType.GIFT, IconKey.ABI4_GIFT, StorageKey.ABI4_GIFT_NUM);
        ABI4_GIFT.setValue(100000);
        ABI4_GIFT.setGiftPoints(16000);
        items.add(ABI4_GIFT);

        ABI5_GIFT = new Item("星辰解码", ItemType.GIFT, IconKey.ABI5_GIFT, StorageKey.ABI5_GIFT_NUM);
        ABI5_GIFT.setValue(300000);
        ABI5_GIFT.setGiftPoints(48000);
        items.add(ABI5_GIFT);

        // 辉煌
        DB1_GIFT = new Item("命乾无极", ItemType.GIFT, IconKey.DB1_GIFT, StorageKey.DB1_GIFT_NUM);
        DB1_GIFT.setValue(500000);
        DB1_GIFT.setGiftPoints(80000);
        items.add(DB1_GIFT);

        DB2_GIFT = new Item("嘉年星港", ItemType.GIFT, IconKey.DB2_GIFT, StorageKey.DB2_GIFT_NUM);
        DB2_GIFT.setValue(300000);
        DB2_GIFT.setGiftPoints(48000);
        items.add(DB2_GIFT);

        DB4_GIFT = new Item("锦绣山河", ItemType.GIFT, IconKey.DB4_GIFT, StorageKey.DB4_GIFT_NUM);
        DB4_GIFT.setValue(300000);
        DB4_GIFT.setGiftPoints(48000);
        items.add(DB4_GIFT);

        DB5_GIFT = new Item("魔灵古堡", ItemType.GIFT, IconKey.DB5_GIFT, StorageKey.DB5_GIFT_NUM);
        DB5_GIFT.setValue(188888);
        DB5_GIFT.setGiftPoints(30000);
        items.add(DB5_GIFT);

        DB22_GIFT = new Item("天魔乱舞", ItemType.GIFT, IconKey.DB22_GIFT, StorageKey.DB22_GIFT_NUM);
        DB22_GIFT.setValue(500000);
        DB22_GIFT.setGiftPoints(80000);
        items.add(DB22_GIFT);
    }

    // 一塔物品
    private static void initBasicTowerItemSampler() {
        Sampler<Integer> basicGiftNS = new Sampler<>();
        basicGiftNS.addModel(new SampleModel<>(1, 2000));
        basicGiftNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 50, 10);
        Item basicGift = BASIC_GIFT.clone();
        basicGift.setNumSampler(basicGiftNS);
        basicTowerItemSampler.addModel(new SampleModel<>(basicGift, 1000));

        Sampler<Integer> regularGiftNS = new Sampler<>();
        basicGiftNS.addModel(new SampleModel<>(1, 2000));
        regularGiftNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 50, 10);
        Item regularGift = REGULAR_GIFT.clone();
        regularGift.setNumSampler(regularGiftNS);
        basicTowerItemSampler.addModel(new SampleModel<>(regularGift, 50));

        Sampler<Integer> regularCoinNS = new Sampler<>();
        regularCoinNS.addModelsLinearWeights(ListUtil.ofRange(10, 40), 200, 10);
        Item regularCoin = REGULAR_COIN.clone();
        regularCoin.setNumSampler(regularCoinNS);
        basicTowerItemSampler.addModel(new SampleModel<>(regularCoin, 2000));

        Sampler<Integer> basicShardNS = new Sampler<>();
        basicShardNS.addModelsLinearWeights(ListUtil.ofRange(1, 2), 2000, 1000);
        basicShardNS.addModelsLinearWeights(ListUtil.ofRange(3, 5), 50, 10);
        Item basicShard = BASIC_SHARD.clone();
        basicShard.setNumSampler(basicShardNS);
        basicTowerItemSampler.addModel(new SampleModel<>(basicShard, 1500));

        Sampler<Integer> commonShardNS = new Sampler<>();
        commonShardNS.addModel(new SampleModel<>(1, 2000));
        commonShardNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 50, 10);
        Item commonShard = COMMON_SHARD.clone();
        commonShard.setNumSampler(commonShardNS);
        basicTowerItemSampler.addModel(new SampleModel<>(commonShard, 1000));

        basicTowerItemSampler.addModel(new SampleModel<>(BASIC_STEP, 100));

        Item regularStep = REGULAR_STEP.clone();
        regularStep.setPreferential(true);
        basicTowerItemSampler.addModel(new SampleModel<>(regularStep, 10));
    }

    // 二塔物品
    private static void initRegularTowerItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 1000);
        coinNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 50, 10);
        Item coin = COIN.clone();
        coin.setNumSampler(coinNS);
        regularTowerItemSampler.addModel(new SampleModel<>(coin, 1500));

        Sampler<Integer> basicGiftNS = new Sampler<>();
        basicGiftNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 1000);
        basicGiftNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 50, 10);
        Item basicGift = BASIC_GIFT.clone();
        basicGift.setNumSampler(basicGiftNS);
        regularTowerItemSampler.addModel(new SampleModel<>(basicGift, 2000));

        Sampler<Integer> regularGiftNS = new Sampler<>();
        regularGiftNS.addModel(new SampleModel<>(1, 2000));
        regularGiftNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 50, 100);
        Item regularGift = REGULAR_GIFT.clone();
        regularGift.setNumSampler(regularGiftNS);
        regularTowerItemSampler.addModel(new SampleModel<>(regularGift, 500));

        Sampler<Integer> regularCoinNS = new Sampler<>();
        regularCoinNS.addModelsLinearWeights(ListUtil.ofRange(30, 60), 200, 10);
        Item regularCoin = REGULAR_COIN.clone();
        regularCoin.setNumSampler(regularCoinNS);
        regularTowerItemSampler.addModel(new SampleModel<>(regularCoin, 2000));

        Sampler<Integer> regularShardNS = new Sampler<>();
        regularShardNS.addModelsLinearWeights(ListUtil.ofRange(1, 4), 2000, 1000);
        regularShardNS.addModelsLinearWeights(ListUtil.ofRange(5, 10), 50, 10);
        Item regularShard = REGULAR_SHARD.clone();
        regularShard.setNumSampler(regularShardNS);
        regularTowerItemSampler.addModel(new SampleModel<>(regularShard, 1500));

        Sampler<Integer> commonShardNS = new Sampler<>();
        commonShardNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 1000);
        commonShardNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 50, 10);
        Item commonShard = COMMON_SHARD.clone();
        commonShard.setNumSampler(commonShardNS);
        regularTowerItemSampler.addModel(new SampleModel<>(commonShard, 1500));

        Item regularGift2 = REGULAR_GIFT_2.clone();
        regularGift2.setPreferential(true);
        regularTowerItemSampler.addModel(new SampleModel<>(regularGift2, 100));

        regularTowerItemSampler.addModel(new SampleModel<>(DELUXE_STEP, 10));

        regularTowerItemSampler.addModel(new SampleModel<>(ADVANCED_BOX, 2));
    }

    // 三塔物品
    private static void initAdvancedTowerItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModelsLinearWeights(ListUtil.ofRange(10, 30), 200, 100);
        coinNS.addModelsLinearWeights(ListUtil.ofRange(31, 40), 50, 10);
        coinNS.addModel(new SampleModel<>(66, 30));
        Item coin = COIN.clone();
        coin.setNumSampler(coinNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(coin, 2000));
        advancedTower2ItemSampler.addModel(new SampleModel<>(coin, 2000));

        Sampler<Integer> largeCoinNS = new Sampler<>();
        largeCoinNS.addModel(new SampleModel<>(99, 200));
        largeCoinNS.addModel(new SampleModel<>(199, 10));
        Item largeCoin = COIN.clone();
        largeCoin.setHighlightColor(GColor.DELUXE_QUALITY);
        largeCoin.setPreferential(true);
        largeCoin.setNumSampler(largeCoinNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(largeCoin, 100));
        advancedTower2ItemSampler.addModel(new SampleModel<>(largeCoin, 100));

        Sampler<Integer> basicGiftNS = new Sampler<>();
        basicGiftNS.addModelsLinearWeights(ListUtil.ofRange(3, 6), 2000, 1000);
        basicGiftNS.addModelsLinearWeights(ListUtil.ofRange(7, 10), 50, 10);
        Item basicGift = BASIC_GIFT.clone();
        basicGift.setNumSampler(basicGiftNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(basicGift, 1500));

        Sampler<Integer> basicGift2NS = new Sampler<>();
        basicGift2NS.addModelsLinearWeights(ListUtil.ofRange(3, 6), 2000, 1000);
        basicGift2NS.addModelsLinearWeights(ListUtil.ofRange(7, 10), 50, 10);
        Item basicGift2 = BASIC_GIFT_2.clone();
        basicGift2.setNumSampler(basicGift2NS);
        advancedTower2ItemSampler.addModel(new SampleModel<>(basicGift2, 1500));

        Sampler<Integer> regularGiftNS = new Sampler<>();
        regularGiftNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 1000);
        regularGiftNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 50, 10);
        Item regularGift = REGULAR_GIFT.clone();
        regularGift.setNumSampler(regularGiftNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(regularGift, 2000));

        Sampler<Integer> regularGift21NS = new Sampler<>();
        regularGift21NS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 1000);
        regularGift21NS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 50, 10);
        Item regularGift21 = REGULAR_GIFT_21.clone();
        regularGift21.setNumSampler(regularGift21NS);
        advancedTower2ItemSampler.addModel(new SampleModel<>(regularGift21, 2000));

        Sampler<Integer> regularCoinNS = new Sampler<>();
        regularCoinNS.addModel(new SampleModel<>(333, 60));
        regularCoinNS.addModel(new SampleModel<>(666, 40));
        Item regularCoin = REGULAR_COIN.clone();
        regularCoin.setNumSampler(regularCoinNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(regularCoin, 1500));
        advancedTower2ItemSampler.addModel(new SampleModel<>(regularCoin, 1500));

        Sampler<Integer> statueNS = new Sampler<>();
        statueNS.addModelsLinearWeights(ListUtil.ofRange(2, 5), 2000, 1000);
        statueNS.addModelsLinearWeights(ListUtil.ofRange(6, 8), 50, 10);
        Item statue = STATUE.clone();
        statue.setNumSampler(statueNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(statue, 1000));
        advancedTower2ItemSampler.addModel(new SampleModel<>(statue, 1000));

        advancedTowerItemSampler.addModel(new SampleModel<>(REGULAR_STEP, 450));
        advancedTower2ItemSampler.addModel(new SampleModel<>(REGULAR_STEP, 450));

        advancedTowerItemSampler.addModel(new SampleModel<>(ADVANCED_STEP, 250));
        advancedTower2ItemSampler.addModel(new SampleModel<>(ADVANCED_STEP, 250));

        advancedTowerItemSampler.addModel(new SampleModel<>(DELUXE_STEP, 30));
        advancedTower2ItemSampler.addModel(new SampleModel<>(DELUXE_STEP, 30));

        advancedTowerItemSampler.addModel(new SampleModel<>(MAGIC_BOX, 5));
        advancedTower2ItemSampler.addModel(new SampleModel<>(MAGIC_BOX, 5));

        advancedTowerItemSampler.addModel(new SampleModel<>(REGULAR_KEY, 45));
        advancedTower2ItemSampler.addModel(new SampleModel<>(REGULAR_KEY, 45));

        advancedTowerItemSampler.addModel(new SampleModel<>(ADVANCED_KEY, 15));
        advancedTower2ItemSampler.addModel(new SampleModel<>(ADVANCED_KEY, 15));

        advancedTowerItemSampler.addModel(new SampleModel<>(DELUXE_KEY, 3));
        advancedTower2ItemSampler.addModel(new SampleModel<>(DELUXE_KEY, 3));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(9999, 990));
        advancedCoinNS.addModel(new SampleModel<>(99999, 10));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(advancedCoin, 3));
        advancedTower2ItemSampler.addModel(new SampleModel<>(advancedCoin, 3));

        Sampler<Integer> basicBoxNS = new Sampler<>();
        basicBoxNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 1000);
        basicBoxNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 50, 10);
        Item basicBox = BASIC_BOX.clone();
        basicBox.setNumSampler(basicBoxNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(basicBox, 600));

        Sampler<Integer> basicBox2NS = new Sampler<>();
        basicBox2NS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 1000);
        basicBox2NS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 50, 10);
        Item basicBox2 = BASIC_BOX_2.clone();
        basicBox2.setNumSampler(basicBox2NS);
        advancedTower2ItemSampler.addModel(new SampleModel<>(basicBox2, 600));

        Sampler<Integer> regularBoxNS = new Sampler<>();
        regularBoxNS.addModel(new SampleModel<>(1, 2000));
        regularBoxNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 50, 1);
        Item regularBox = REGULAR_BOX.clone();
        regularBox.setNumSampler(regularBoxNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(regularBox, 100));

        Sampler<Integer> regularBox2NS = new Sampler<>();
        regularBox2NS.addModel(new SampleModel<>(1, 2000));
        regularBox2NS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 50, 1);
        Item regularBox2 = REGULAR_BOX_2.clone();
        regularBox2.setNumSampler(regularBox2NS);
        advancedTower2ItemSampler.addModel(new SampleModel<>(regularBox2, 100));

        Sampler<Integer> advancedBoxNS = new Sampler<>();
        advancedBoxNS.addModel(new SampleModel<>(1, 2000));
        advancedBoxNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 30, 1);
        Item advancedBox = ADVANCED_BOX.clone();
        advancedBox.setNumSampler(advancedBoxNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(advancedBox, 40));

        Sampler<Integer> advancedBox2NS = new Sampler<>();
        advancedBox2NS.addModel(new SampleModel<>(1, 2000));
        advancedBox2NS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 30, 1);
        Item advancedBox2 = ADVANCED_BOX_2.clone();
        advancedBox2.setNumSampler(advancedBox2NS);
        advancedTower2ItemSampler.addModel(new SampleModel<>(advancedBox2, 40));

        Sampler<Integer> deluxeBoxNS = new Sampler<>();
        deluxeBoxNS.addModel(new SampleModel<>(1, 2000));
        deluxeBoxNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 15, 1);
        Item deluxeBox = DELUXE_BOX.clone();
        deluxeBox.setNumSampler(deluxeBoxNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(deluxeBox, 20));

        Sampler<Integer> deluxeBox2NS = new Sampler<>();
        deluxeBox2NS.addModel(new SampleModel<>(1, 2000));
        deluxeBox2NS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 15, 1);
        Item deluxeBox2 = DELUXE_BOX_2.clone();
        deluxeBox2.setNumSampler(deluxeBox2NS);
        advancedTower2ItemSampler.addModel(new SampleModel<>(deluxeBox2, 20));

        Sampler<Integer> advancedGiftNS = new Sampler<>();
        advancedGiftNS.addModel(new SampleModel<>(1, 2000));
        advancedGiftNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 5, 1);
        Item advancedGift = ADVANCED_GIFT.clone();
        advancedGift.setNumSampler(advancedGiftNS);
        advancedTowerItemSampler.addModel(new SampleModel<>(advancedGift, 5));

        Sampler<Integer> advancedGift21NS = new Sampler<>();
        advancedGift21NS.addModel(new SampleModel<>(1, 2000));
        advancedGift21NS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 5, 1);
        Item advancedGift21 = ADVANCED_GIFT_21.clone();
        advancedGift21.setNumSampler(advancedGift21NS);
        advancedTower2ItemSampler.addModel(new SampleModel<>(advancedGift21, 5));

        Sampler<Integer> advancedGift2NS = new Sampler<>();
        advancedGift2NS.addModel(new SampleModel<>(1, 2000));
        advancedGift2NS.addModelsLinearWeights(ListUtil.ofRange(2, 5), 10, 1);
        Item advancedGift2 = ADVANCED_GIFT_2.clone();
        advancedGift2.setNumSampler(advancedGift2NS);
        advancedTowerItemSampler.addModel(new SampleModel<>(advancedGift2, 8));

        Sampler<Integer> advancedGift22NS = new Sampler<>();
        advancedGift22NS.addModel(new SampleModel<>(1, 2000));
        advancedGift22NS.addModelsLinearWeights(ListUtil.ofRange(2, 5), 10, 1);
        Item advancedGift22 = ADVANCED_GIFT_22.clone();
        advancedGift22.setNumSampler(advancedGift22NS);
        advancedTower2ItemSampler.addModel(new SampleModel<>(advancedGift22, 8));

        Sampler<Integer> advancedGift23NS = new Sampler<>();
        advancedGift23NS.addModel(new SampleModel<>(1, 2000));
        advancedGift23NS.addModel(new SampleModel<>(2, 2));
        Item advancedGift23 = ADVANCED_GIFT_23.clone();
        advancedGift23.setNumSampler(advancedGiftNS);
        advancedTower2ItemSampler.addModel(new SampleModel<>(advancedGift23, 3));

        advancedTowerItemSampler.addModel(new SampleModel<>(DELUXE_GIFT, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_2, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_2, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_4, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_4, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_10, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_10, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_2, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_2, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_3, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_3, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_4, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_4, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(TICKET, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(TICKET, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(SKIN1, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(SKIN1, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(SKIN2, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(SKIN2, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(SKIN3, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(SKIN3, 1));

        advancedTowerItemSampler.addModel(new SampleModel<>(SKIN4, 1));
        advancedTower2ItemSampler.addModel(new SampleModel<>(SKIN4, 1));
    }

    // 金塔物品
    private static void initDeluxeTowerItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModel(new SampleModel<>(99, 400));
        coinNS.addModel(new SampleModel<>(199, 500));
        Item coin = COIN.clone();
        coin.setHighlightColor(GColor.DELUXE_QUALITY);
        coin.setNumSampler(coinNS);
        deluxeTowerItemSampler.addModel(new SampleModel<>(coin, 2000));

        Sampler<Integer> largeCoinNS = new Sampler<>();
        largeCoinNS.addModel(new SampleModel<>(899, 300));
        largeCoinNS.addModel(new SampleModel<>(999, 200));
        Item largeCoin = COIN.clone();
        largeCoin.setHighlightColor(GColor.DELUXE_QUALITY);
        largeCoin.setPreferential(true);
        largeCoin.setNumSampler(largeCoinNS);
        deluxeTowerItemSampler.addModel(new SampleModel<>(largeCoin, 1000));

        Sampler<Integer> regularGiftNS = new Sampler<>();
        regularGiftNS.addModelsLinearWeights(ListUtil.ofRange(3, 6), 2000, 1000);
        regularGiftNS.addModelsLinearWeights(ListUtil.ofRange(7, 10), 200, 100);
        Item regularGift = REGULAR_GIFT.clone();
        regularGift.setNumSampler(regularGiftNS);
        deluxeTowerItemSampler.addModel(new SampleModel<>(regularGift, 1200));

        Sampler<Integer> statueNS = new Sampler<>();
        statueNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 2000, 1000);
        statueNS.addModelsLinearWeights(ListUtil.ofRange(11, 16), 50, 10);
        Item statue = STATUE.clone();
        statue.setNumSampler(statueNS);
        deluxeTowerItemSampler.addModel(new SampleModel<>(statue, 1500));

        Sampler<Integer> advancedShardNS = new Sampler<>();
        advancedShardNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 2000, 1000);
        advancedShardNS.addModelsLinearWeights(ListUtil.ofRange(11, 16), 50, 10);
        Item advancedShard = ADVANCED_SHARD.clone();
        advancedShard.setNumSampler(advancedShardNS);
        deluxeTowerItemSampler.addModel(new SampleModel<>(advancedShard, 1500));

        Sampler<Integer> commonShardNS = new Sampler<>();
        commonShardNS.addModelsLinearWeights(ListUtil.ofRange(30, 100), 2000, 1000);
        commonShardNS.addModelsLinearWeights(ListUtil.ofRange(101, 200), 50, 10);
        Item commonShard = COMMON_SHARD.clone();
        commonShard.setNumSampler(commonShardNS);
        deluxeTowerItemSampler.addModel(new SampleModel<>(commonShard, 1500));

        Sampler<Integer> basicBoxNS = new Sampler<>();
        basicBoxNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 1000);
        basicBoxNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 50, 10);
        Item basicBox = BASIC_BOX.clone();
        basicBox.setNumSampler(basicBoxNS);
        deluxeTowerItemSampler.addModel(new SampleModel<>(basicBox, 1500));

        Sampler<Integer> regularBoxNS = new Sampler<>();
        regularBoxNS.addModel(new SampleModel<>(1, 2000));
        regularBoxNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 50, 1);
        Item regularBox = REGULAR_BOX.clone();
        regularBox.setNumSampler(regularBoxNS);
        deluxeTowerItemSampler.addModel(new SampleModel<>(regularBox, 400));

        Sampler<Integer> regularGift2NS = new Sampler<>();
        regularGift2NS.addModel(new SampleModel<>(1, 2000));
        regularGift2NS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 50, 1);
        Item regularGift2 = REGULAR_GIFT_2.clone();
        regularGift2.setNumSampler(regularGift2NS);
        deluxeTowerItemSampler.addModel(new SampleModel<>(regularGift2, 1000));

        Sampler<Integer> advancedBoxNS = new Sampler<>();
        advancedBoxNS.addModel(new SampleModel<>(1, 2000));
        advancedBoxNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 30, 1);
        Item advancedBox = ADVANCED_BOX.clone();
        advancedBox.setNumSampler(advancedBoxNS);
        deluxeTowerItemSampler.addModel(new SampleModel<>(advancedBox, 50));

        deluxeTowerItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_3, 1));

        deluxeTowerItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_7, 1));

        deluxeTowerItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_8, 1));

        deluxeTowerItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_9, 1));

        deluxeTowerItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_6, 1));

        deluxeTowerItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT, 1));

        deluxeTowerItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_2, 1));

        deluxeTowerItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_3, 1));

        deluxeTowerItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_4, 1));
    }

    // 中级密藏物品
    private static void initRegularTreasureItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModel(new SampleModel<>(199, 200));
        coinNS.addModel(new SampleModel<>(399, 50));
        coinNS.addModel(new SampleModel<>(699, 10));
        Item coin = COIN.clone();
        coin.setHighlightColor(GColor.DELUXE_QUALITY);
        coin.setPreferential(true);
        coin.setNumSampler(coinNS);
        regularTreasureItemSampler.addModel(new SampleModel<>(coin, 2000));
        regularTreasure2ItemSampler.addModel(new SampleModel<>(coin, 2000));

        Sampler<Integer> regularBoxNS = new Sampler<>();
        regularBoxNS.addModel(new SampleModel<>(1, 200));
        regularBoxNS.addModel(new SampleModel<>(2, 160));
        regularBoxNS.addModel(new SampleModel<>(4, 10));
        Item regularBox = REGULAR_BOX.clone();
        regularBox.setNumSampler(regularBoxNS);
        regularTreasureItemSampler.addModel(new SampleModel<>(regularBox, 2000));

        Sampler<Integer> regularBox2NS = new Sampler<>();
        regularBox2NS.addModel(new SampleModel<>(1, 200));
        regularBox2NS.addModel(new SampleModel<>(2, 160));
        regularBox2NS.addModel(new SampleModel<>(4, 10));
        Item regularBox2 = REGULAR_BOX_2.clone();
        regularBox2.setNumSampler(regularBox2NS);
        regularTreasure2ItemSampler.addModel(new SampleModel<>(regularBox2, 2000));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(1888, 980));
        advancedCoinNS.addModel(new SampleModel<>(6666, 20));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        regularTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 40));
        regularTreasure2ItemSampler.addModel(new SampleModel<>(advancedCoin, 40));

        Sampler<Integer> advancedBoxNS = new Sampler<>();
        advancedBoxNS.addModel(new SampleModel<>(1, 2000));
        advancedBoxNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 30, 1);
        Item advancedBox = ADVANCED_BOX.clone();
        advancedBox.setNumSampler(advancedBoxNS);
        regularTreasureItemSampler.addModel(new SampleModel<>(advancedBox, 60));

        Sampler<Integer> advancedBox2NS = new Sampler<>();
        advancedBox2NS.addModel(new SampleModel<>(1, 2000));
        advancedBox2NS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 30, 1);
        Item advancedBox2 = REGULAR_BOX_2.clone();
        advancedBox2.setNumSampler(advancedBox2NS);
        regularTreasure2ItemSampler.addModel(new SampleModel<>(advancedBox2, 60));

        Sampler<Integer> deluxeBoxNS = new Sampler<>();
        deluxeBoxNS.addModel(new SampleModel<>(1, 2000));
        deluxeBoxNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 15, 1);
        Item deluxeBox = DELUXE_BOX.clone();
        deluxeBox.setNumSampler(deluxeBoxNS);
        regularTreasureItemSampler.addModel(new SampleModel<>(deluxeBox, 20));

        Sampler<Integer> deluxeBox2NS = new Sampler<>();
        deluxeBox2NS.addModel(new SampleModel<>(1, 2000));
        deluxeBox2NS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 15, 1);
        Item deluxeBox2 = DELUXE_BOX_2.clone();
        deluxeBox2.setNumSampler(deluxeBox2NS);
        regularTreasure2ItemSampler.addModel(new SampleModel<>(deluxeBox2, 20));

        Sampler<Integer> advancedGiftNS = new Sampler<>();
        advancedGiftNS.addModel(new SampleModel<>(1, 2000));
        advancedGiftNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 5, 1);
        Item advancedGift = ADVANCED_GIFT.clone();
        advancedGift.setNumSampler(advancedGiftNS);
        regularTreasureItemSampler.addModel(new SampleModel<>(advancedGift, 5));

        Sampler<Integer> advancedGift21NS = new Sampler<>();
        advancedGift21NS.addModel(new SampleModel<>(1, 2000));
        advancedGift21NS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 5, 1);
        Item advancedGift21 = ADVANCED_GIFT_21.clone();
        advancedGift21.setNumSampler(advancedGift21NS);
        regularTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift21, 5));

        Sampler<Integer> advancedGift2NS = new Sampler<>();
        advancedGift2NS.addModel(new SampleModel<>(1, 2000));
        advancedGift2NS.addModelsLinearWeights(ListUtil.ofRange(2, 5), 10, 1);
        Item advancedGift2 = ADVANCED_GIFT_2.clone();
        advancedGift2.setNumSampler(advancedGift2NS);
        regularTreasureItemSampler.addModel(new SampleModel<>(advancedGift2, 10));

        Sampler<Integer> advancedGift22NS = new Sampler<>();
        advancedGift22NS.addModel(new SampleModel<>(1, 2000));
        advancedGift22NS.addModelsLinearWeights(ListUtil.ofRange(2, 5), 10, 1);
        Item advancedGift22 = ADVANCED_GIFT_22.clone();
        advancedGift22.setNumSampler(advancedGift22NS);
        regularTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift22, 10));

        Sampler<Integer> advancedGift23NS = new Sampler<>();
        advancedGift23NS.addModel(new SampleModel<>(1, 2000));
        advancedGift23NS.addModel(new SampleModel<>(2, 2));
        Item advancedGift23 = ADVANCED_GIFT_23.clone();
        advancedGift23.setNumSampler(advancedGiftNS);
        regularTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift23, 3));

        regularTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_3, 1));
        regularTreasure2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_3, 1));
    }

    // 高级密藏物品
    private static void initAdvancedTreasureItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModel(new SampleModel<>(199, 200));
        coinNS.addModel(new SampleModel<>(399, 150));
        coinNS.addModel(new SampleModel<>(699, 100));
        Item coin = COIN.clone();
        coin.setHighlightColor(GColor.DELUXE_QUALITY);
        coin.setPreferential(true);
        coin.setNumSampler(coinNS);
        advancedTreasureItemSampler.addModel(new SampleModel<>(coin, 2000));
        advancedTreasure2ItemSampler.addModel(new SampleModel<>(coin, 2000));

        Sampler<Integer> regularBoxNS = new Sampler<>();
        regularBoxNS.addModel(new SampleModel<>(2, 200));
        regularBoxNS.addModel(new SampleModel<>(4, 150));
        regularBoxNS.addModel(new SampleModel<>(8, 10));
        Item regularBox = REGULAR_BOX.clone();
        regularBox.setNumSampler(regularBoxNS);
        advancedTreasureItemSampler.addModel(new SampleModel<>(regularBox, 2000));

        Sampler<Integer> regularBox2NS = new Sampler<>();
        regularBox2NS.addModel(new SampleModel<>(2, 200));
        regularBox2NS.addModel(new SampleModel<>(4, 150));
        regularBox2NS.addModel(new SampleModel<>(8, 10));
        Item regularBox2 = REGULAR_BOX_2.clone();
        regularBox2.setNumSampler(regularBox2NS);
        advancedTreasure2ItemSampler.addModel(new SampleModel<>(regularBox2, 2000));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(1888, 920));
        advancedCoinNS.addModel(new SampleModel<>(6666, 60));
        advancedCoinNS.addModel(new SampleModel<>(9999, 20));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        advancedTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 50));
        advancedTreasure2ItemSampler.addModel(new SampleModel<>(advancedCoin, 50));

        Sampler<Integer> advancedBoxNS = new Sampler<>();
        advancedBoxNS.addModel(new SampleModel<>(1, 2000));
        advancedBoxNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 35, 1);
        Item advancedBox = ADVANCED_BOX.clone();
        advancedBox.setNumSampler(advancedBoxNS);
        advancedTreasureItemSampler.addModel(new SampleModel<>(advancedBox, 70));

        Sampler<Integer> advancedBox2NS = new Sampler<>();
        advancedBox2NS.addModel(new SampleModel<>(1, 2000));
        advancedBox2NS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 35, 1);
        Item advancedBox2 = ADVANCED_BOX_2.clone();
        advancedBox2.setNumSampler(advancedBox2NS);
        advancedTreasure2ItemSampler.addModel(new SampleModel<>(advancedBox2, 70));

        Sampler<Integer> deluxeBoxNS = new Sampler<>();
        deluxeBoxNS.addModel(new SampleModel<>(1, 2000));
        deluxeBoxNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 20, 1);
        Item deluxeBox = DELUXE_BOX.clone();
        deluxeBox.setNumSampler(deluxeBoxNS);
        advancedTreasureItemSampler.addModel(new SampleModel<>(deluxeBox, 25));

        Sampler<Integer> deluxeBox2NS = new Sampler<>();
        deluxeBox2NS.addModel(new SampleModel<>(1, 2000));
        deluxeBox2NS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 20, 1);
        Item deluxeBox2 = DELUXE_BOX_2.clone();
        deluxeBox2.setNumSampler(deluxeBox2NS);
        advancedTreasure2ItemSampler.addModel(new SampleModel<>(deluxeBox2, 25));

        Sampler<Integer> advancedGiftNS = new Sampler<>();
        advancedGiftNS.addModel(new SampleModel<>(1, 2000));
        advancedGiftNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGift = ADVANCED_GIFT.clone();
        advancedGift.setNumSampler(advancedGiftNS);
        advancedTreasureItemSampler.addModel(new SampleModel<>(advancedGift, 8));

        Sampler<Integer> advancedGift21NS = new Sampler<>();
        advancedGift21NS.addModel(new SampleModel<>(1, 2000));
        advancedGift21NS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGift21 = ADVANCED_GIFT_21.clone();
        advancedGift21.setNumSampler(advancedGift21NS);
        advancedTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift21, 8));

        Sampler<Integer> advancedGift2NS = new Sampler<>();
        advancedGift2NS.addModel(new SampleModel<>(1, 2000));
        advancedGift2NS.addModelsLinearWeights(ListUtil.ofRange(2, 5), 15, 1);
        Item advancedGift2 = ADVANCED_GIFT_2.clone();
        advancedGift2.setNumSampler(advancedGift2NS);
        advancedTreasureItemSampler.addModel(new SampleModel<>(advancedGift2, 16));

        Sampler<Integer> advancedGift22NS = new Sampler<>();
        advancedGift22NS.addModel(new SampleModel<>(1, 2000));
        advancedGift22NS.addModelsLinearWeights(ListUtil.ofRange(2, 5), 15, 1);
        Item advancedGift22 = ADVANCED_GIFT_22.clone();
        advancedGift22.setNumSampler(advancedGift22NS);
        advancedTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift22, 16));

        Sampler<Integer> advancedGift23NS = new Sampler<>();
        advancedGift23NS.addModel(new SampleModel<>(1, 2000));
        advancedGift23NS.addModel(new SampleModel<>(2, 4));
        Item advancedGift23 = ADVANCED_GIFT_23.clone();
        advancedGift23.setNumSampler(advancedGiftNS);
        advancedTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift23, 5));

        advancedTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_3, 1));
        advancedTreasure2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_3, 1));
    }

    // 超级密藏物品
    private static void initDeluxeTreasureItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModel(new SampleModel<>(199, 150));
        coinNS.addModel(new SampleModel<>(399, 200));
        coinNS.addModel(new SampleModel<>(699, 100));
        Item coin = COIN.clone();
        coin.setHighlightColor(GColor.DELUXE_QUALITY);
        coin.setPreferential(true);
        coin.setNumSampler(coinNS);
        deluxeTreasureItemSampler.addModel(new SampleModel<>(coin, 2000));
        deluxeTreasure2ItemSampler.addModel(new SampleModel<>(coin, 2000));

        Sampler<Integer> regularBoxNS = new Sampler<>();
        regularBoxNS.addModel(new SampleModel<>(4, 200));
        regularBoxNS.addModel(new SampleModel<>(8, 20));
        Item regularBox = REGULAR_BOX.clone();
        regularBox.setNumSampler(regularBoxNS);
        deluxeTreasureItemSampler.addModel(new SampleModel<>(regularBox, 2000));

        Sampler<Integer> regularBox2NS = new Sampler<>();
        regularBox2NS.addModel(new SampleModel<>(4, 200));
        regularBox2NS.addModel(new SampleModel<>(8, 20));
        Item regularBox2 = REGULAR_BOX_2.clone();
        regularBox2.setNumSampler(regularBox2NS);
        deluxeTreasure2ItemSampler.addModel(new SampleModel<>(regularBox2, 2000));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(1888, 900));
        advancedCoinNS.addModel(new SampleModel<>(6666, 80));
        advancedCoinNS.addModel(new SampleModel<>(9999, 20));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        deluxeTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 60));
        deluxeTreasure2ItemSampler.addModel(new SampleModel<>(advancedCoin, 60));

        Sampler<Integer> advancedBoxNS = new Sampler<>();
        advancedBoxNS.addModel(new SampleModel<>(1, 2000));
        advancedBoxNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 40, 1);
        Item advancedBox = ADVANCED_BOX.clone();
        advancedBox.setNumSampler(advancedBoxNS);
        deluxeTreasureItemSampler.addModel(new SampleModel<>(advancedBox, 80));

        Sampler<Integer> advancedBox2NS = new Sampler<>();
        advancedBox2NS.addModel(new SampleModel<>(1, 2000));
        advancedBox2NS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 40, 1);
        Item advancedBox2 = ADVANCED_BOX_2.clone();
        advancedBox2.setNumSampler(advancedBox2NS);
        deluxeTreasure2ItemSampler.addModel(new SampleModel<>(advancedBox2, 80));

        Sampler<Integer> deluxeBoxNS = new Sampler<>();
        deluxeBoxNS.addModel(new SampleModel<>(1, 2000));
        deluxeBoxNS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 25, 1);
        Item deluxeBox = DELUXE_BOX.clone();
        deluxeBox.setNumSampler(deluxeBoxNS);
        deluxeTreasureItemSampler.addModel(new SampleModel<>(deluxeBox, 30));

        Sampler<Integer> deluxeBox2NS = new Sampler<>();
        deluxeBox2NS.addModel(new SampleModel<>(1, 2000));
        deluxeBox2NS.addModelsLinearWeights(ListUtil.ofRange(2, 10), 25, 1);
        Item deluxeBox2 = DELUXE_BOX_2.clone();
        deluxeBox2.setNumSampler(deluxeBox2NS);
        deluxeTreasure2ItemSampler.addModel(new SampleModel<>(deluxeBox2, 30));

        Sampler<Integer> advancedGiftNS = new Sampler<>();
        advancedGiftNS.addModel(new SampleModel<>(1, 2000));
        advancedGiftNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 15, 1);
        Item advancedGift = ADVANCED_GIFT.clone();
        advancedGift.setNumSampler(advancedGiftNS);
        deluxeTreasureItemSampler.addModel(new SampleModel<>(advancedGift, 10));

        Sampler<Integer> advancedGift21NS = new Sampler<>();
        advancedGift21NS.addModel(new SampleModel<>(1, 2000));
        advancedGift21NS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 15, 1);
        Item advancedGift21 = ADVANCED_GIFT_21.clone();
        advancedGift21.setNumSampler(advancedGift21NS);
        deluxeTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift21, 10));

        Sampler<Integer> advancedGift2NS = new Sampler<>();
        advancedGift2NS.addModel(new SampleModel<>(1, 2000));
        advancedGift2NS.addModelsLinearWeights(ListUtil.ofRange(2, 5), 20, 1);
        Item advancedGift2 = ADVANCED_GIFT_2.clone();
        advancedGift2.setNumSampler(advancedGift2NS);
        deluxeTreasureItemSampler.addModel(new SampleModel<>(advancedGift2, 20));

        Sampler<Integer> advancedGift22NS = new Sampler<>();
        advancedGift22NS.addModel(new SampleModel<>(1, 2000));
        advancedGift22NS.addModelsLinearWeights(ListUtil.ofRange(2, 5), 20, 1);
        Item advancedGift22 = ADVANCED_GIFT_22.clone();
        advancedGift22.setNumSampler(advancedGift22NS);
        deluxeTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift22, 20));

        Sampler<Integer> advancedGift23NS = new Sampler<>();
        advancedGift23NS.addModel(new SampleModel<>(1, 2000));
        advancedGift23NS.addModel(new SampleModel<>(2, 6));
        Item advancedGift23 = ADVANCED_GIFT_23.clone();
        advancedGift23.setNumSampler(advancedGiftNS);
        deluxeTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift23, 8));

        deluxeTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_3, 1));
        deluxeTreasure2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_3, 1));
    }

    // 究级密藏物品
    private static void initUltimateTreasureItemSampler() {
        Sampler<Integer> regularBoxNS = new Sampler<>();
        regularBoxNS.addModel(new SampleModel<>(30, 60));
        regularBoxNS.addModel(new SampleModel<>(50, 100));
        regularBoxNS.addModel(new SampleModel<>(80, 40));
        Item regularBox = REGULAR_BOX.clone();
        regularBox.setNumSampler(regularBoxNS);
        ultimateTreasureItemSampler.addModel(new SampleModel<>(regularBox, 2000));

        Sampler<Integer> regularBox2NS = new Sampler<>();
        regularBox2NS.addModel(new SampleModel<>(30, 60));
        regularBox2NS.addModel(new SampleModel<>(50, 100));
        regularBox2NS.addModel(new SampleModel<>(80, 40));
        Item regularBox2 = REGULAR_BOX_2.clone();
        regularBox2.setNumSampler(regularBox2NS);
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(regularBox2, 2000));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(9999, 900));
        advancedCoinNS.addModel(new SampleModel<>(99999, 100));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        ultimateTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 2000));
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(advancedCoin, 2000));

        Sampler<Integer> advancedBoxNS = new Sampler<>();
        advancedBoxNS.addModel(new SampleModel<>(3, 200));
        advancedBoxNS.addModel(new SampleModel<>(5, 500));
        advancedBoxNS.addModel(new SampleModel<>(8, 150));
        advancedBoxNS.addModel(new SampleModel<>(10, 100));
        Item advancedBox = ADVANCED_BOX.clone();
        advancedBox.setNumSampler(advancedBoxNS);
        ultimateTreasureItemSampler.addModel(new SampleModel<>(advancedBox, 2000));

        Sampler<Integer> advancedBox2NS = new Sampler<>();
        advancedBox2NS.addModel(new SampleModel<>(3, 200));
        advancedBox2NS.addModel(new SampleModel<>(5, 500));
        advancedBox2NS.addModel(new SampleModel<>(8, 150));
        advancedBox2NS.addModel(new SampleModel<>(10, 100));
        Item advancedBox2 = ADVANCED_BOX_2.clone();
        advancedBox2.setNumSampler(advancedBox2NS);
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(advancedBox2, 2000));

        Sampler<Integer> deluxeBoxNS = new Sampler<>();
        deluxeBoxNS.addModel(new SampleModel<>(1, 100));
        deluxeBoxNS.addModel(new SampleModel<>(2, 500));
        deluxeBoxNS.addModel(new SampleModel<>(3, 300));
        Item deluxeBox = DELUXE_BOX.clone();
        deluxeBox.setNumSampler(deluxeBoxNS);
        ultimateTreasureItemSampler.addModel(new SampleModel<>(deluxeBox, 2000));

        Sampler<Integer> deluxeBox2NS = new Sampler<>();
        deluxeBox2NS.addModel(new SampleModel<>(1, 100));
        deluxeBox2NS.addModel(new SampleModel<>(2, 500));
        deluxeBox2NS.addModel(new SampleModel<>(3, 300));
        Item deluxeBox2 = DELUXE_BOX_2.clone();
        deluxeBox2.setNumSampler(deluxeBox2NS);
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(deluxeBox2, 2000));

        Sampler<Integer> advancedGiftNS = new Sampler<>();
        advancedGiftNS.addModel(new SampleModel<>(1, 900));
        advancedGiftNS.addModel(new SampleModel<>(2, 100));
        Item advancedGift = ADVANCED_GIFT.clone();
        advancedGift.setNumSampler(advancedGiftNS);
        ultimateTreasureItemSampler.addModel(new SampleModel<>(advancedGift, 600));

        Sampler<Integer> advancedGift21NS = new Sampler<>();
        advancedGift21NS.addModel(new SampleModel<>(1, 900));
        advancedGift21NS.addModel(new SampleModel<>(2, 100));
        Item advancedGift21 = ADVANCED_GIFT_21.clone();
        advancedGift21.setNumSampler(advancedGift21NS);
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift21, 600));

        Sampler<Integer> advancedGift2NS = new Sampler<>();
        advancedGift2NS.addModel(new SampleModel<>(1, 500));
        advancedGift2NS.addModel(new SampleModel<>(2, 200));
        advancedGift2NS.addModel(new SampleModel<>(3, 20));
        Item advancedGift2 = ADVANCED_GIFT_2.clone();
        advancedGift2.setNumSampler(advancedGift2NS);
        ultimateTreasureItemSampler.addModel(new SampleModel<>(advancedGift2, 1200));

        Sampler<Integer> advancedGift22NS = new Sampler<>();
        advancedGift22NS.addModel(new SampleModel<>(1, 500));
        advancedGift22NS.addModel(new SampleModel<>(2, 200));
        advancedGift22NS.addModel(new SampleModel<>(3, 20));
        Item advancedGift22 = ADVANCED_GIFT_22.clone();
        advancedGift22.setNumSampler(advancedGift22NS);
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift22, 1200));

        Sampler<Integer> advancedGift23NS = new Sampler<>();
        advancedGift23NS.addModel(new SampleModel<>(1, 980));
        advancedGift23NS.addModel(new SampleModel<>(2, 20));
        Item advancedGift23 = ADVANCED_GIFT_23.clone();
        advancedGift23.setNumSampler(advancedGiftNS);
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(advancedGift23, 300));

        ultimateTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT, 200));
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT, 200));

        ultimateTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_2, 300));
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_2, 300));

        ultimateTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_3, 200));
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_3, 200));

        ultimateTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_10, 200));
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_10, 200));

        ultimateTreasureItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT, 100));
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT, 100));

        ultimateTreasureItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_2, 100));
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_2, 100));

        ultimateTreasureItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_3, 100));
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_3, 100));

        ultimateTreasureItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_4, 100));
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_4, 100));

        ultimateTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_6, 30));
        ultimateTreasure2ItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_6, 30));
    }

    // 星座密藏物品
    private static void initConstellationTreasureItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModel(new SampleModel<>(199, 200));
        coinNS.addModel(new SampleModel<>(399, 50));
        coinNS.addModel(new SampleModel<>(699, 10));
        Item coin = COIN.clone();
        coin.setHighlightColor(GColor.DELUXE_QUALITY);
        coin.setPreferential(true);
        coin.setNumSampler(coinNS);
        constellationTreasureItemSampler.addModel(new SampleModel<>(coin, 1800));

        Sampler<Integer> basicBoxCNS = new Sampler<>();
        basicBoxCNS.addModelsLinearWeights(ListUtil.ofRange(3, 6), 2000, 1000);
        basicBoxCNS.addModelsLinearWeights(ListUtil.ofRange(7, 10), 200, 10);
        Item basicBoxC = BASIC_BOX_C.clone();
        basicBoxC.setNumSampler(basicBoxCNS);
        constellationTreasureItemSampler.addModel(new SampleModel<>(basicBoxC, 2000));

        Sampler<Integer> regularBoxCNS = new Sampler<>();
        regularBoxCNS.addModel(new SampleModel<>(1, 200));
        regularBoxCNS.addModel(new SampleModel<>(2, 160));
        regularBoxCNS.addModel(new SampleModel<>(4, 10));
        Item regularBoxC = REGULAR_BOX_C.clone();
        regularBoxC.setNumSampler(regularBoxCNS);
        constellationTreasureItemSampler.addModel(new SampleModel<>(regularBoxC, 1800));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(1888, 980));
        advancedCoinNS.addModel(new SampleModel<>(6666, 20));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        constellationTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 40));

        Sampler<Integer> advancedBoxCNS = new Sampler<>();
        advancedBoxCNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 200);
        advancedBoxCNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 30, 1);
        Item advancedBoxC = ADVANCED_BOX_C.clone();
        advancedBoxC.setNumSampler(advancedBoxCNS);
        constellationTreasureItemSampler.addModel(new SampleModel<>(advancedBoxC, 200));

        Sampler<Integer> abc5GiftNS = new Sampler<>();
        abc5GiftNS.addModelsLinearWeights(ListUtil.ofRange(1, 2), 2000, 100);
        abc5GiftNS.addModelsLinearWeights(ListUtil.ofRange(3, 5), 20, 1);
        Item abc5Gift = ABC5_GIFT.clone();
        abc5Gift.setNumSampler(abc5GiftNS);
        constellationTreasureItemSampler.addModel(new SampleModel<>(abc5Gift, 10));

        Sampler<Integer> advancedGiftCNS = new Sampler<>();
        advancedGiftCNS.addModel(new SampleModel<>(1, 2000));
        advancedGiftCNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftC = ADVANCED_GIFT_C.clone();
        advancedGiftC.setNumSampler(advancedGiftCNS);
        constellationTreasureItemSampler.addModel(new SampleModel<>(advancedGiftC, 5));

        constellationTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT, 1));
    }

    // 古堡密藏物品
    private static void initCastleTreasureItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModel(new SampleModel<>(199, 200));
        coinNS.addModel(new SampleModel<>(399, 50));
        coinNS.addModel(new SampleModel<>(699, 10));
        Item coin = COIN.clone();
        coin.setHighlightColor(GColor.DELUXE_QUALITY);
        coin.setPreferential(true);
        coin.setNumSampler(coinNS);
        castleTreasureItemSampler.addModel(new SampleModel<>(coin, 1600));

        Sampler<Integer> regularGiftMNS = new Sampler<>();
        regularGiftMNS.addModelsLinearWeights(ListUtil.ofRange(3, 6), 2000, 1000);
        regularGiftMNS.addModelsLinearWeights(ListUtil.ofRange(7, 10), 800, 100);
        Item regularGiftM = REGULAR_GIFT_M.clone();
        regularGiftM.setNumSampler(regularGiftMNS);
        castleTreasureItemSampler.addModel(new SampleModel<>(regularGiftM, 2000));

        Sampler<Integer> basicBoxMNS = new Sampler<>();
        basicBoxMNS.addModelsLinearWeights(ListUtil.ofRange(3, 6), 2000, 1000);
        basicBoxMNS.addModelsLinearWeights(ListUtil.ofRange(7, 10), 200, 10);
        Item basicBoxM = BASIC_BOX_M.clone();
        basicBoxM.setNumSampler(basicBoxMNS);
        castleTreasureItemSampler.addModel(new SampleModel<>(basicBoxM, 1800));

        Sampler<Integer> regularBoxMNS = new Sampler<>();
        regularBoxMNS.addModel(new SampleModel<>(1, 200));
        regularBoxMNS.addModel(new SampleModel<>(2, 160));
        regularBoxMNS.addModel(new SampleModel<>(4, 10));
        Item regularBoxM = REGULAR_BOX_M.clone();
        regularBoxM.setNumSampler(regularBoxMNS);
        castleTreasureItemSampler.addModel(new SampleModel<>(regularBoxM, 1600));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(1888, 980));
        advancedCoinNS.addModel(new SampleModel<>(6666, 20));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        castleTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 40));

        Sampler<Integer> advancedBoxMNS = new Sampler<>();
        advancedBoxMNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 200);
        advancedBoxMNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 30, 1);
        Item advancedBoxM = ADVANCED_BOX_M.clone();
        advancedBoxM.setNumSampler(advancedBoxMNS);
        castleTreasureItemSampler.addModel(new SampleModel<>(advancedBoxM, 200));

        Sampler<Integer> abm7GiftNS = new Sampler<>();
        abm7GiftNS.addModelsLinearWeights(ListUtil.ofRange(1, 2), 2000, 100);
        abm7GiftNS.addModelsLinearWeights(ListUtil.ofRange(3, 5), 20, 1);
        Item abm7Gift = ABM7_GIFT.clone();
        abm7Gift.setNumSampler(abm7GiftNS);
        castleTreasureItemSampler.addModel(new SampleModel<>(abm7Gift, 10));

        Sampler<Integer> advancedGiftMNS = new Sampler<>();
        advancedGiftMNS.addModel(new SampleModel<>(1, 2000));
        advancedGiftMNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftM = ADVANCED_GIFT_M.clone();
        advancedGiftM.setNumSampler(advancedGiftMNS);
        castleTreasureItemSampler.addModel(new SampleModel<>(advancedGiftM, 5));

        castleTreasureItemSampler.addModel(new SampleModel<>(ULTIMATE_GIFT_3, 1));
    }

    // 嘉年密藏物品
    private static void initCarnivalTreasureItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModel(new SampleModel<>(199, 200));
        coinNS.addModel(new SampleModel<>(399, 50));
        coinNS.addModel(new SampleModel<>(699, 10));
        Item coin = COIN.clone();
        coin.setHighlightColor(GColor.DELUXE_QUALITY);
        coin.setPreferential(true);
        coin.setNumSampler(coinNS);
        carnivalTreasureItemSampler.addModel(new SampleModel<>(coin, 1800));

        Sampler<Integer> basicBoxSNS = new Sampler<>();
        basicBoxSNS.addModelsLinearWeights(ListUtil.ofRange(3, 6), 2000, 1000);
        basicBoxSNS.addModelsLinearWeights(ListUtil.ofRange(7, 10), 200, 10);
        Item basicBoxS = BASIC_BOX_S.clone();
        basicBoxS.setNumSampler(basicBoxSNS);
        carnivalTreasureItemSampler.addModel(new SampleModel<>(basicBoxS, 2000));

        Sampler<Integer> regularBoxSNS = new Sampler<>();
        regularBoxSNS.addModel(new SampleModel<>(1, 200));
        regularBoxSNS.addModel(new SampleModel<>(2, 160));
        regularBoxSNS.addModel(new SampleModel<>(4, 10));
        Item regularBoxS = REGULAR_BOX_S.clone();
        regularBoxS.setNumSampler(regularBoxSNS);
        carnivalTreasureItemSampler.addModel(new SampleModel<>(regularBoxS, 1800));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(1888, 980));
        advancedCoinNS.addModel(new SampleModel<>(6666, 20));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        carnivalTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 40));

        Sampler<Integer> advancedBoxSNS = new Sampler<>();
        advancedBoxSNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 200);
        advancedBoxSNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 30, 1);
        Item advancedBoxS = ADVANCED_BOX_S.clone();
        advancedBoxS.setNumSampler(advancedBoxSNS);
        carnivalTreasureItemSampler.addModel(new SampleModel<>(advancedBoxS, 200));

        Sampler<Integer> deluxeBoxSNS = new Sampler<>();
        deluxeBoxSNS.addModelsLinearWeights(ListUtil.ofRange(1, 2), 2000, 200);
        deluxeBoxSNS.addModelsLinearWeights(ListUtil.ofRange(3, 10), 30, 1);
        Item deluxeBoxS = DELUXE_BOX_S.clone();
        deluxeBoxS.setNumSampler(deluxeBoxSNS);
        carnivalTreasureItemSampler.addModel(new SampleModel<>(deluxeBoxS, 50));

        Sampler<Integer> advancedGiftSNS = new Sampler<>();
        advancedGiftSNS.addModel(new SampleModel<>(1, 2000));
        advancedGiftSNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftS = ADVANCED_GIFT_S.clone();
        advancedGiftS.setNumSampler(advancedGiftSNS);
        carnivalTreasureItemSampler.addModel(new SampleModel<>(advancedGiftS, 5));

        Sampler<Integer> advancedGiftS2NS = new Sampler<>();
        advancedGiftS2NS.addModel(new SampleModel<>(1, 2000));
        advancedGiftS2NS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftS2 = ADVANCED_GIFT_S2.clone();
        advancedGiftS2.setNumSampler(advancedGiftS2NS);
        carnivalTreasureItemSampler.addModel(new SampleModel<>(advancedGiftS2, 10));

        carnivalTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT, 1));
    }

    // 电玩密藏物品
    private static void initPlayTreasureItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModel(new SampleModel<>(199, 200));
        coinNS.addModel(new SampleModel<>(399, 50));
        coinNS.addModel(new SampleModel<>(699, 10));
        Item coin = COIN.clone();
        coin.setHighlightColor(GColor.DELUXE_QUALITY);
        coin.setPreferential(true);
        coin.setNumSampler(coinNS);
        playTreasureItemSampler.addModel(new SampleModel<>(coin, 1800));

        Sampler<Integer> basicBoxPNS = new Sampler<>();
        basicBoxPNS.addModelsLinearWeights(ListUtil.ofRange(3, 6), 2000, 1000);
        basicBoxPNS.addModelsLinearWeights(ListUtil.ofRange(7, 10), 200, 10);
        Item basicBoxP = BASIC_BOX_P.clone();
        basicBoxP.setNumSampler(basicBoxPNS);
        playTreasureItemSampler.addModel(new SampleModel<>(basicBoxP, 2000));

        Sampler<Integer> regularBoxPNS = new Sampler<>();
        regularBoxPNS.addModel(new SampleModel<>(1, 200));
        regularBoxPNS.addModel(new SampleModel<>(2, 160));
        regularBoxPNS.addModel(new SampleModel<>(4, 10));
        Item regularBoxP = REGULAR_BOX_P.clone();
        regularBoxP.setNumSampler(regularBoxPNS);
        playTreasureItemSampler.addModel(new SampleModel<>(regularBoxP, 1800));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(1888, 980));
        advancedCoinNS.addModel(new SampleModel<>(6666, 20));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        playTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 40));

        Sampler<Integer> advancedBoxPNS = new Sampler<>();
        advancedBoxPNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 200);
        advancedBoxPNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 30, 1);
        Item advancedBoxP = ADVANCED_BOX_P.clone();
        advancedBoxP.setNumSampler(advancedBoxPNS);
        playTreasureItemSampler.addModel(new SampleModel<>(advancedBoxP, 200));

        Sampler<Integer> deluxeBoxPNS = new Sampler<>();
        deluxeBoxPNS.addModelsLinearWeights(ListUtil.ofRange(1, 2), 2000, 200);
        deluxeBoxPNS.addModelsLinearWeights(ListUtil.ofRange(3, 10), 30, 1);
        Item deluxeBoxP = DELUXE_BOX_P.clone();
        deluxeBoxP.setNumSampler(deluxeBoxPNS);
        playTreasureItemSampler.addModel(new SampleModel<>(deluxeBoxP, 50));

        Sampler<Integer> advancedGiftPNS = new Sampler<>();
        advancedGiftPNS.addModel(new SampleModel<>(1, 2000));
        advancedGiftPNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftP = ADVANCED_GIFT_P.clone();
        advancedGiftP.setNumSampler(advancedGiftPNS);
        playTreasureItemSampler.addModel(new SampleModel<>(advancedGiftP, 5));

        Sampler<Integer> advancedGiftP2NS = new Sampler<>();
        advancedGiftP2NS.addModel(new SampleModel<>(1, 2000));
        advancedGiftP2NS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftP2 = ADVANCED_GIFT_P2.clone();
        advancedGiftP2.setNumSampler(advancedGiftP2NS);
        playTreasureItemSampler.addModel(new SampleModel<>(advancedGiftP2, 10));

        playTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT, 1));
    }

    // 沧山密藏物品
    private static void initWeatheredTreasureItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModel(new SampleModel<>(199, 200));
        coinNS.addModel(new SampleModel<>(399, 50));
        coinNS.addModel(new SampleModel<>(699, 10));
        Item coin = COIN.clone();
        coin.setHighlightColor(GColor.DELUXE_QUALITY);
        coin.setPreferential(true);
        coin.setNumSampler(coinNS);
        weatheredTreasureItemSampler.addModel(new SampleModel<>(coin, 1800));

        Sampler<Integer> basicBoxWNS = new Sampler<>();
        basicBoxWNS.addModelsLinearWeights(ListUtil.ofRange(3, 6), 2000, 1000);
        basicBoxWNS.addModelsLinearWeights(ListUtil.ofRange(7, 10), 200, 10);
        Item basicBoxW = BASIC_BOX_W.clone();
        basicBoxW.setNumSampler(basicBoxWNS);
        weatheredTreasureItemSampler.addModel(new SampleModel<>(basicBoxW, 2000));

        Sampler<Integer> regularBoxWNS = new Sampler<>();
        regularBoxWNS.addModel(new SampleModel<>(1, 200));
        regularBoxWNS.addModel(new SampleModel<>(2, 160));
        regularBoxWNS.addModel(new SampleModel<>(4, 10));
        Item regularBoxW = REGULAR_BOX_W.clone();
        regularBoxW.setNumSampler(regularBoxWNS);
        weatheredTreasureItemSampler.addModel(new SampleModel<>(regularBoxW, 1800));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(1888, 980));
        advancedCoinNS.addModel(new SampleModel<>(6666, 20));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        weatheredTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 40));

        Sampler<Integer> advancedBoxWNS = new Sampler<>();
        advancedBoxWNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 200);
        advancedBoxWNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 30, 1);
        Item advancedBoxW = ADVANCED_BOX_W.clone();
        advancedBoxW.setNumSampler(advancedBoxWNS);
        weatheredTreasureItemSampler.addModel(new SampleModel<>(advancedBoxW, 200));

        Sampler<Integer> advancedBoxFNS = new Sampler<>();
        advancedBoxFNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 200);
        advancedBoxFNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 30, 1);
        Item advancedBoxF = ADVANCED_BOX_F.clone();
        advancedBoxF.setNumSampler(advancedBoxFNS);
        weatheredTreasureItemSampler.addModel(new SampleModel<>(advancedBoxF, 200));

        Sampler<Integer> deluxeBoxWNS = new Sampler<>();
        deluxeBoxWNS.addModelsLinearWeights(ListUtil.ofRange(1, 2), 2000, 200);
        deluxeBoxWNS.addModelsLinearWeights(ListUtil.ofRange(3, 10), 30, 1);
        Item deluxeBoxW = DELUXE_BOX_W.clone();
        deluxeBoxW.setNumSampler(deluxeBoxWNS);
        weatheredTreasureItemSampler.addModel(new SampleModel<>(deluxeBoxW, 50));

        Sampler<Integer> deluxeBoxFNS = new Sampler<>();
        deluxeBoxFNS.addModelsLinearWeights(ListUtil.ofRange(1, 2), 2000, 200);
        deluxeBoxFNS.addModelsLinearWeights(ListUtil.ofRange(3, 10), 30, 1);
        Item deluxeBoxF = DELUXE_BOX_F.clone();
        deluxeBoxF.setNumSampler(deluxeBoxFNS);
        weatheredTreasureItemSampler.addModel(new SampleModel<>(deluxeBoxF, 50));

        Sampler<Integer> advancedGiftWNS = new Sampler<>();
        advancedGiftWNS.addModel(new SampleModel<>(1, 2000));
        advancedGiftWNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftW = ADVANCED_GIFT_W.clone();
        advancedGiftW.setNumSampler(advancedGiftWNS);
        weatheredTreasureItemSampler.addModel(new SampleModel<>(advancedGiftW, 5));

        Sampler<Integer> advancedGiftW2NS = new Sampler<>();
        advancedGiftW2NS.addModel(new SampleModel<>(1, 2000));
        advancedGiftW2NS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftW2 = ADVANCED_GIFT_W2.clone();
        advancedGiftW2.setNumSampler(advancedGiftW2NS);
        weatheredTreasureItemSampler.addModel(new SampleModel<>(advancedGiftW2, 10));

        Sampler<Integer> advancedGiftW22NS = new Sampler<>();
        advancedGiftW22NS.addModel(new SampleModel<>(1, 2000));
        advancedGiftW22NS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftW22 = ADVANCED_GIFT_W22.clone();
        advancedGiftW22.setNumSampler(advancedGiftW22NS);
        weatheredTreasureItemSampler.addModel(new SampleModel<>(advancedGiftW22, 10));

        weatheredTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_10, 1));
    }

    // 奇堡密藏物品
    private static void initOddTreasureItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModel(new SampleModel<>(199, 200));
        coinNS.addModel(new SampleModel<>(399, 50));
        coinNS.addModel(new SampleModel<>(699, 10));
        Item coin = COIN.clone();
        coin.setHighlightColor(GColor.DELUXE_QUALITY);
        coin.setPreferential(true);
        coin.setNumSampler(coinNS);
        oddTreasureItemSampler.addModel(new SampleModel<>(coin, 1800));

        Sampler<Integer> basicBoxONS = new Sampler<>();
        basicBoxONS.addModelsLinearWeights(ListUtil.ofRange(3, 6), 2000, 1000);
        basicBoxONS.addModelsLinearWeights(ListUtil.ofRange(7, 10), 200, 10);
        Item basicBoxO = BASIC_BOX_O.clone();
        basicBoxO.setNumSampler(basicBoxONS);
        oddTreasureItemSampler.addModel(new SampleModel<>(basicBoxO, 2000));

        Sampler<Integer> regularBoxONS = new Sampler<>();
        regularBoxONS.addModel(new SampleModel<>(1, 200));
        regularBoxONS.addModel(new SampleModel<>(2, 160));
        regularBoxONS.addModel(new SampleModel<>(4, 10));
        Item regularBoxO = REGULAR_BOX_O.clone();
        regularBoxO.setNumSampler(regularBoxONS);
        oddTreasureItemSampler.addModel(new SampleModel<>(regularBoxO, 1800));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(1888, 980));
        advancedCoinNS.addModel(new SampleModel<>(6666, 20));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        oddTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 40));

        Sampler<Integer> advancedBoxONS = new Sampler<>();
        advancedBoxONS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 200);
        advancedBoxONS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 30, 1);
        Item advancedBoxO = ADVANCED_BOX_O.clone();
        advancedBoxO.setNumSampler(advancedBoxONS);
        oddTreasureItemSampler.addModel(new SampleModel<>(advancedBoxO, 200));

        Sampler<Integer> advancedBoxTNS = new Sampler<>();
        advancedBoxTNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 200);
        advancedBoxTNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 30, 1);
        Item advancedBoxT = ADVANCED_BOX_T.clone();
        advancedBoxT.setNumSampler(advancedBoxTNS);
        oddTreasureItemSampler.addModel(new SampleModel<>(advancedBoxT, 200));

        Sampler<Integer> deluxeBoxONS = new Sampler<>();
        deluxeBoxONS.addModelsLinearWeights(ListUtil.ofRange(1, 2), 2000, 200);
        deluxeBoxONS.addModelsLinearWeights(ListUtil.ofRange(3, 10), 30, 1);
        Item deluxeBoxO = DELUXE_BOX_O.clone();
        deluxeBoxO.setNumSampler(deluxeBoxONS);
        oddTreasureItemSampler.addModel(new SampleModel<>(deluxeBoxO, 50));

        Sampler<Integer> deluxeBoxTNS = new Sampler<>();
        deluxeBoxTNS.addModelsLinearWeights(ListUtil.ofRange(1, 2), 2000, 200);
        deluxeBoxTNS.addModelsLinearWeights(ListUtil.ofRange(3, 10), 30, 1);
        Item deluxeBoxT = DELUXE_BOX_T.clone();
        deluxeBoxT.setNumSampler(deluxeBoxTNS);
        oddTreasureItemSampler.addModel(new SampleModel<>(deluxeBoxT, 50));

        Sampler<Integer> advancedGiftONS = new Sampler<>();
        advancedGiftONS.addModel(new SampleModel<>(1, 2000));
        advancedGiftONS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftO = ADVANCED_GIFT_O.clone();
        advancedGiftO.setNumSampler(advancedGiftONS);
        oddTreasureItemSampler.addModel(new SampleModel<>(advancedGiftO, 5));

        Sampler<Integer> advancedGiftO2NS = new Sampler<>();
        advancedGiftO2NS.addModel(new SampleModel<>(1, 2000));
        advancedGiftO2NS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftO2 = ADVANCED_GIFT_O2.clone();
        advancedGiftO2.setNumSampler(advancedGiftO2NS);
        oddTreasureItemSampler.addModel(new SampleModel<>(advancedGiftO2, 10));

        oddTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_10, 1));
    }

    // 幻夜密藏物品
    private static void initNightTreasureItemSampler() {
        Sampler<Integer> coinNS = new Sampler<>();
        coinNS.addModel(new SampleModel<>(199, 200));
        coinNS.addModel(new SampleModel<>(399, 50));
        coinNS.addModel(new SampleModel<>(699, 10));
        Item coin = COIN.clone();
        coin.setHighlightColor(GColor.DELUXE_QUALITY);
        coin.setPreferential(true);
        coin.setNumSampler(coinNS);
        nightTreasureItemSampler.addModel(new SampleModel<>(coin, 1800));

        Sampler<Integer> basicBoxNNS = new Sampler<>();
        basicBoxNNS.addModelsLinearWeights(ListUtil.ofRange(3, 6), 2000, 1000);
        basicBoxNNS.addModelsLinearWeights(ListUtil.ofRange(7, 10), 200, 10);
        Item basicBoxN = BASIC_BOX_N.clone();
        basicBoxN.setNumSampler(basicBoxNNS);
        nightTreasureItemSampler.addModel(new SampleModel<>(basicBoxN, 2000));

        Sampler<Integer> regularBoxNNS = new Sampler<>();
        regularBoxNNS.addModel(new SampleModel<>(1, 200));
        regularBoxNNS.addModel(new SampleModel<>(2, 160));
        regularBoxNNS.addModel(new SampleModel<>(4, 10));
        Item regularBoxN = REGULAR_BOX_N.clone();
        regularBoxN.setNumSampler(regularBoxNNS);
        nightTreasureItemSampler.addModel(new SampleModel<>(regularBoxN, 1800));

        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModel(new SampleModel<>(1888, 980));
        advancedCoinNS.addModel(new SampleModel<>(6666, 20));
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        nightTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 40));

        Sampler<Integer> advancedBoxNNS = new Sampler<>();
        advancedBoxNNS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 200);
        advancedBoxNNS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 30, 1);
        Item advancedBoxN = ADVANCED_BOX_N.clone();
        advancedBoxN.setNumSampler(advancedBoxNNS);
        nightTreasureItemSampler.addModel(new SampleModel<>(advancedBoxN, 200));

        Sampler<Integer> advancedBoxINS = new Sampler<>();
        advancedBoxINS.addModelsLinearWeights(ListUtil.ofRange(1, 3), 2000, 200);
        advancedBoxINS.addModelsLinearWeights(ListUtil.ofRange(4, 10), 30, 1);
        Item advancedBoxI = ADVANCED_BOX_I.clone();
        advancedBoxI.setNumSampler(advancedBoxINS);
        nightTreasureItemSampler.addModel(new SampleModel<>(advancedBoxI, 200));

        Sampler<Integer> deluxeBoxNNS = new Sampler<>();
        deluxeBoxNNS.addModelsLinearWeights(ListUtil.ofRange(1, 2), 2000, 200);
        deluxeBoxNNS.addModelsLinearWeights(ListUtil.ofRange(3, 10), 30, 1);
        Item deluxeBoxN = DELUXE_BOX_N.clone();
        deluxeBoxN.setNumSampler(deluxeBoxNNS);
        nightTreasureItemSampler.addModel(new SampleModel<>(deluxeBoxN, 50));

        Sampler<Integer> deluxeBoxINS = new Sampler<>();
        deluxeBoxINS.addModelsLinearWeights(ListUtil.ofRange(1, 2), 2000, 200);
        deluxeBoxINS.addModelsLinearWeights(ListUtil.ofRange(3, 10), 30, 1);
        Item deluxeBoxI = DELUXE_BOX_I.clone();
        deluxeBoxI.setNumSampler(deluxeBoxINS);
        nightTreasureItemSampler.addModel(new SampleModel<>(deluxeBoxI, 50));

        Sampler<Integer> advancedGiftNNS = new Sampler<>();
        advancedGiftNNS.addModel(new SampleModel<>(1, 2000));
        advancedGiftNNS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftN = ADVANCED_GIFT_N.clone();
        advancedGiftN.setNumSampler(advancedGiftNNS);
        nightTreasureItemSampler.addModel(new SampleModel<>(advancedGiftN, 5));

        Sampler<Integer> advancedGiftN2NS = new Sampler<>();
        advancedGiftN2NS.addModel(new SampleModel<>(1, 2000));
        advancedGiftN2NS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftN2 = ADVANCED_GIFT_N2.clone();
        advancedGiftN2.setNumSampler(advancedGiftN2NS);
        nightTreasureItemSampler.addModel(new SampleModel<>(advancedGiftN2, 10));

        Sampler<Integer> advancedGiftN22NS = new Sampler<>();
        advancedGiftN22NS.addModel(new SampleModel<>(1, 2000));
        advancedGiftN22NS.addModelsLinearWeights(ListUtil.ofRange(2, 3), 10, 1);
        Item advancedGiftN22 = ADVANCED_GIFT_N22.clone();
        advancedGiftN22.setNumSampler(advancedGiftN22NS);
        nightTreasureItemSampler.addModel(new SampleModel<>(advancedGiftN22, 10));

        nightTreasureItemSampler.addModel(new SampleModel<>(DELUXE_GIFT_10, 1));
    }

    // 蘑菇金库物品
    private static void initMRTreasureItemSampler() {
        Sampler<Integer> advancedCoinNS = new Sampler<>();
        advancedCoinNS.addModelsLinearWeights(ListUtil.ofRange(98, 398), 200, 100);
        Item advancedCoin = ADVANCED_COIN.clone();
        advancedCoin.setNumSampler(advancedCoinNS);
        mrTreasureItemSampler.addModel(new SampleModel<>(advancedCoin, 2000));

        Sampler<Integer> largeAdvancedCoinNS = new Sampler<>();
        largeAdvancedCoinNS.addModel(new SampleModel<>(1888, 1000));
        largeAdvancedCoinNS.addModel(new SampleModel<>(6666, 200));
        largeAdvancedCoinNS.addModel(new SampleModel<>(9999, 60));
        largeAdvancedCoinNS.addModel(new SampleModel<>(99999, 1));
        Item largeAdvancedCoin = ADVANCED_COIN.clone();
        largeAdvancedCoin.setNumSampler(largeAdvancedCoinNS);
        mrTreasureItemSampler.addModel(new SampleModel<>(largeAdvancedCoin, 50));
    }

    // 小盒子物品
    private static void initBBSubItemSampler() {
        bbSubItemSampler.addModel(new SampleModel<>(RB1_GIFT, 33));
        bbSubItemSampler.addModel(new SampleModel<>(RB2_GIFT, 33));
        bbSubItemSampler.addModel(new SampleModel<>(RB3_GIFT, 33));

        Item bb4Gift = BB4_GIFT.clone();
        bb4Gift.setBoxRegular(true);
        bbSubItemSampler.addModel(new SampleModel<>(bb4Gift, 2400));

        Item bb5Gift = BB5_GIFT.clone();
        bb5Gift.setBoxRegular(true);
        bbSubItemSampler.addModel(new SampleModel<>(bb5Gift, 2400));

        Item bb6Gift = BB6_GIFT.clone();
        bb6Gift.setBoxRegular(true);
        bbSubItemSampler.addModel(new SampleModel<>(bb6Gift, 2200));

        Item bb7Gift = BB7_GIFT.clone();
        bb7Gift.setBoxRegular(true);
        bbSubItemSampler.addModel(new SampleModel<>(bb7Gift, 2200));

        bbSubItemSampler.addModel(new SampleModel<>(BB8_GIFT, 550));
        bbSubItemSampler.addModel(new SampleModel<>(BB9_GIFT, 150));
        bbSubItemSampler.addModel(new SampleModel<>(RB8_GIFT, 1));
    }

    private static void initBB2SubItemSampler() {
        bb2SubItemSampler.addModel(new SampleModel<>(RB21_GIFT, 33));
        bb2SubItemSampler.addModel(new SampleModel<>(RB22_GIFT, 33));
        bb2SubItemSampler.addModel(new SampleModel<>(RB23_GIFT, 33));
        bb2SubItemSampler.addModel(new SampleModel<>(RB24_GIFT, 16));

        Item bb25Gift = BB4_GIFT.clone();
        bb25Gift.setBoxRegular(true);
        bb2SubItemSampler.addModel(new SampleModel<>(bb25Gift, 2400));

        Item bb26Gift = BB5_GIFT.clone();
        bb26Gift.setBoxRegular(true);
        bb2SubItemSampler.addModel(new SampleModel<>(bb26Gift, 2400));

        Item bb27Gift = BB6_GIFT.clone();
        bb27Gift.setBoxRegular(true);
        bb2SubItemSampler.addModel(new SampleModel<>(bb27Gift, 2200));

        Item bb28Gift = BB7_GIFT.clone();
        bb28Gift.setBoxRegular(true);
        bb2SubItemSampler.addModel(new SampleModel<>(bb28Gift, 2200));

        bb2SubItemSampler.addModel(new SampleModel<>(BB8_GIFT, 550));
        bb2SubItemSampler.addModel(new SampleModel<>(BB9_GIFT, 150));
        bb2SubItemSampler.addModel(new SampleModel<>(RB29_GIFT, 2));
        bb2SubItemSampler.addModel(new SampleModel<>(RB210_GIFT, 1));
    }

    private static void initBBCSubItemSampler() {
        bbcSubItemSampler.addModel(new SampleModel<>(RBC1_GIFT, 33));
        bbcSubItemSampler.addModel(new SampleModel<>(RBC2_GIFT, 33));
        bbcSubItemSampler.addModel(new SampleModel<>(RBC3_GIFT, 33));

        Item bb4Gift = BB4_GIFT.clone();
        bb4Gift.setBoxRegular(true);
        bbcSubItemSampler.addModel(new SampleModel<>(bb4Gift, 2400));

        Item bb5Gift = BB5_GIFT.clone();
        bb5Gift.setBoxRegular(true);
        bbcSubItemSampler.addModel(new SampleModel<>(bb5Gift, 2400));

        Item bb6Gift = BB6_GIFT.clone();
        bb6Gift.setBoxRegular(true);
        bbcSubItemSampler.addModel(new SampleModel<>(bb6Gift, 2200));

        Item bb7Gift = BB7_GIFT.clone();
        bb7Gift.setBoxRegular(true);
        bbcSubItemSampler.addModel(new SampleModel<>(bb7Gift, 2200));

        bbcSubItemSampler.addModel(new SampleModel<>(BB8_GIFT, 550));
        bbcSubItemSampler.addModel(new SampleModel<>(BB9_GIFT, 150));
        bbcSubItemSampler.addModel(new SampleModel<>(RBC8_GIFT, 1));
    }

    private static void initBBMSubItemSampler() {
        bbmSubItemSampler.addModel(new SampleModel<>(REGULAR_GIFT_M, 100));

        List<SampleModel<Item>> models = new LinkedList<>();
        models.add(new SampleModel<>(RBM1_GIFT, 0.15));
        models.add(new SampleModel<>(RBM2_GIFT, 0.15));
        models.add(new SampleModel<>(RBM3_GIFT, 0.15));
        models.add(new SampleModel<>(RBM4_GIFT, 0.15));
        models.add(new SampleModel<>(RBM8_GIFT, 0.01));
        models.add(new SampleModel<>(BB4_GIFT, 60));
        models.add(new SampleModel<>(BB6_GIFT, 30));
        models.add(new SampleModel<>(BB9_GIFT, 5));
        bbmExtraSubItemSamplers.addAll(createPackedSubItemSamplers(models));
    }

    private static void initBBSSubItemSampler() {
        bbsSubItemSampler.addModel(new SampleModel<>(RBS1_GIFT, 33));
        bbsSubItemSampler.addModel(new SampleModel<>(RBS2_GIFT, 33));
        bbsSubItemSampler.addModel(new SampleModel<>(RBS3_GIFT, 33));

        Item bb4Gift = BB4_GIFT.clone();
        bb4Gift.setBoxRegular(true);
        bbsSubItemSampler.addModel(new SampleModel<>(bb4Gift, 2400));

        Item bb5Gift = BB5_GIFT.clone();
        bb5Gift.setBoxRegular(true);
        bbsSubItemSampler.addModel(new SampleModel<>(bb5Gift, 2400));

        Item bb6Gift = BB6_GIFT.clone();
        bb6Gift.setBoxRegular(true);
        bbsSubItemSampler.addModel(new SampleModel<>(bb6Gift, 2200));

        Item bb7Gift = BB7_GIFT.clone();
        bb7Gift.setBoxRegular(true);
        bbsSubItemSampler.addModel(new SampleModel<>(bb7Gift, 2200));

        bbsSubItemSampler.addModel(new SampleModel<>(BB8_GIFT, 550));
        bbsSubItemSampler.addModel(new SampleModel<>(BB9_GIFT, 150));
        bbsSubItemSampler.addModel(new SampleModel<>(RBS8_GIFT, 1));
    }

    private static void initBBPSubItemSampler() {
        bbpSubItemSampler.addModel(new SampleModel<>(RBP1_GIFT, 33));
        bbpSubItemSampler.addModel(new SampleModel<>(RBP2_GIFT, 33));
        bbpSubItemSampler.addModel(new SampleModel<>(RBP3_GIFT, 33));

        Item bb4Gift = BB4_GIFT.clone();
        bb4Gift.setBoxRegular(true);
        bbpSubItemSampler.addModel(new SampleModel<>(bb4Gift, 2400));

        Item bb5Gift = BB5_GIFT.clone();
        bb5Gift.setBoxRegular(true);
        bbpSubItemSampler.addModel(new SampleModel<>(bb5Gift, 2400));

        Item bb6Gift = BB6_GIFT.clone();
        bb6Gift.setBoxRegular(true);
        bbpSubItemSampler.addModel(new SampleModel<>(bb6Gift, 2200));

        Item bb7Gift = BB7_GIFT.clone();
        bb7Gift.setBoxRegular(true);
        bbpSubItemSampler.addModel(new SampleModel<>(bb7Gift, 2200));

        bbpSubItemSampler.addModel(new SampleModel<>(BB8_GIFT, 550));
        bbpSubItemSampler.addModel(new SampleModel<>(BB9_GIFT, 150));
        bbpSubItemSampler.addModel(new SampleModel<>(RBP8_GIFT, 1));
    }

    private static void initBBWSubItemSampler() {
        bbwSubItemSampler.addModel(new SampleModel<>(RBW1_GIFT, 33));
        bbwSubItemSampler.addModel(new SampleModel<>(RBW2_GIFT, 33));
        bbwSubItemSampler.addModel(new SampleModel<>(RBW3_GIFT, 33));

        Item bb4Gift = BB4_GIFT.clone();
        bb4Gift.setBoxRegular(true);
        bbwSubItemSampler.addModel(new SampleModel<>(bb4Gift, 2400));

        Item bb5Gift = BB5_GIFT.clone();
        bb5Gift.setBoxRegular(true);
        bbwSubItemSampler.addModel(new SampleModel<>(bb5Gift, 2400));

        Item bb6Gift = BB6_GIFT.clone();
        bb6Gift.setBoxRegular(true);
        bbwSubItemSampler.addModel(new SampleModel<>(bb6Gift, 2200));

        Item bb7Gift = BB7_GIFT.clone();
        bb7Gift.setBoxRegular(true);
        bbwSubItemSampler.addModel(new SampleModel<>(bb7Gift, 2200));

        bbwSubItemSampler.addModel(new SampleModel<>(BB8_GIFT, 550));
        bbwSubItemSampler.addModel(new SampleModel<>(BB9_GIFT, 150));
        bbwSubItemSampler.addModel(new SampleModel<>(RBW8_GIFT, 1));
    }

    private static void initBBOSubItemSampler() {
        bboSubItemSampler.addModel(new SampleModel<>(RBO1_GIFT, 33));
        bboSubItemSampler.addModel(new SampleModel<>(RBO2_GIFT, 33));
        bboSubItemSampler.addModel(new SampleModel<>(RBO3_GIFT, 33));

        Item bb4Gift = BB4_GIFT.clone();
        bb4Gift.setBoxRegular(true);
        bboSubItemSampler.addModel(new SampleModel<>(bb4Gift, 2400));

        Item bb5Gift = BB5_GIFT.clone();
        bb5Gift.setBoxRegular(true);
        bboSubItemSampler.addModel(new SampleModel<>(bb5Gift, 2400));

        Item bb6Gift = BB6_GIFT.clone();
        bb6Gift.setBoxRegular(true);
        bboSubItemSampler.addModel(new SampleModel<>(bb6Gift, 2200));

        Item bb7Gift = BB7_GIFT.clone();
        bb7Gift.setBoxRegular(true);
        bboSubItemSampler.addModel(new SampleModel<>(bb7Gift, 2200));

        bboSubItemSampler.addModel(new SampleModel<>(BB8_GIFT, 550));
        bboSubItemSampler.addModel(new SampleModel<>(BB9_GIFT, 150));
        bboSubItemSampler.addModel(new SampleModel<>(RBO8_GIFT, 1));
    }

    private static void initBBNSubItemSampler() {
        bbnSubItemSampler.addModel(new SampleModel<>(RBN1_GIFT, 33));
        bbnSubItemSampler.addModel(new SampleModel<>(RBN2_GIFT, 33));
        bbnSubItemSampler.addModel(new SampleModel<>(RBN3_GIFT, 33));

        Item bb4Gift = BB4_GIFT.clone();
        bb4Gift.setBoxRegular(true);
        bbnSubItemSampler.addModel(new SampleModel<>(bb4Gift, 2400));

        Item bb5Gift = BB5_GIFT.clone();
        bb5Gift.setBoxRegular(true);
        bbnSubItemSampler.addModel(new SampleModel<>(bb5Gift, 2400));

        Item bb6Gift = BB6_GIFT.clone();
        bb6Gift.setBoxRegular(true);
        bbnSubItemSampler.addModel(new SampleModel<>(bb6Gift, 2200));

        Item bb7Gift = BB7_GIFT.clone();
        bb7Gift.setBoxRegular(true);
        bbnSubItemSampler.addModel(new SampleModel<>(bb7Gift, 2200));

        bbnSubItemSampler.addModel(new SampleModel<>(BB8_GIFT, 550));
        bbnSubItemSampler.addModel(new SampleModel<>(BB9_GIFT, 150));
        bbnSubItemSampler.addModel(new SampleModel<>(RBN8_GIFT, 1));
    }

    // 大盒子物品
    private static void initRBSubItemSampler() {
        Item rb1Gift = RB1_GIFT.clone();
        rb1Gift.setBoxRegular(true);
        rbSubItemSampler.addModel(new SampleModel<>(rb1Gift, 28));

        Item rb2Gift = RB2_GIFT.clone();
        rb2Gift.setBoxRegular(true);
        rbSubItemSampler.addModel(new SampleModel<>(rb2Gift, 28));

        Item rb3Gift = RB3_GIFT.clone();
        rb3Gift.setBoxRegular(true);
        rbSubItemSampler.addModel(new SampleModel<>(rb3Gift, 28));

        Item rb4Gift = RB4_GIFT.clone();
        rb4Gift.setMysterious(true);
        rbSubItemSampler.addModel(new SampleModel<>(rb4Gift, 5));

        rbSubItemSampler.addModel(new SampleModel<>(RB5_GIFT, 3));
        rbSubItemSampler.addModel(new SampleModel<>(RB6_GIFT, 3));
        rbSubItemSampler.addModel(new SampleModel<>(RB7_GIFT, 3));
        rbSubItemSampler.addModel(new SampleModel<>(RB8_GIFT, 2));
    }

    private static void initRB2SubItemSampler() {
        Item rb21Gift = RB21_GIFT.clone();
        rb21Gift.setBoxRegular(true);
        rb2SubItemSampler.addModel(new SampleModel<>(rb21Gift, 26));

        Item rb22Gift = RB22_GIFT.clone();
        rb22Gift.setBoxRegular(true);
        rb2SubItemSampler.addModel(new SampleModel<>(rb22Gift, 26));

        Item rb23Gift = RB23_GIFT.clone();
        rb23Gift.setBoxRegular(true);
        rb2SubItemSampler.addModel(new SampleModel<>(rb23Gift, 26));

        Item rb24Gift = RB24_GIFT.clone();
        rb24Gift.setMysterious(true);
        rb2SubItemSampler.addModel(new SampleModel<>(rb24Gift, 5));

        rb2SubItemSampler.addModel(new SampleModel<>(RB25_GIFT, 3));
        rb2SubItemSampler.addModel(new SampleModel<>(RB26_GIFT, 3));
        rb2SubItemSampler.addModel(new SampleModel<>(RB27_GIFT, 3));
        rb2SubItemSampler.addModel(new SampleModel<>(RB28_GIFT, 3));
        rb2SubItemSampler.addModel(new SampleModel<>(RB29_GIFT, 3));
        rb2SubItemSampler.addModel(new SampleModel<>(RB210_GIFT, 2));
    }

    private static void initRBCSubItemSampler() {
        Item rbc1Gift = RBC1_GIFT.clone();
        rbc1Gift.setBoxRegular(true);
        rbcSubItemSampler.addModel(new SampleModel<>(rbc1Gift, 28));

        Item rbc2Gift = RBC2_GIFT.clone();
        rbc2Gift.setBoxRegular(true);
        rbcSubItemSampler.addModel(new SampleModel<>(rbc2Gift, 28));

        Item rbc3Gift = RBC3_GIFT.clone();
        rbc3Gift.setBoxRegular(true);
        rbcSubItemSampler.addModel(new SampleModel<>(rbc3Gift, 28));

        Item rbc4Gift = RBC4_GIFT.clone();
        rbc4Gift.setMysterious(true);
        rbcSubItemSampler.addModel(new SampleModel<>(rbc4Gift, 5));

        rbcSubItemSampler.addModel(new SampleModel<>(RB5_GIFT, 3));
        rbcSubItemSampler.addModel(new SampleModel<>(RB6_GIFT, 3));
        rbcSubItemSampler.addModel(new SampleModel<>(RB7_GIFT, 3));
        rbcSubItemSampler.addModel(new SampleModel<>(RBC8_GIFT, 2));
    }

    private static void initRBMSubItemSampler() {
        Item rbm1Gift = RBM1_GIFT.clone();
        rbm1Gift.setBoxRegular(true);
        rbmSubItemSampler.addModel(new SampleModel<>(rbm1Gift, 25));

        Item rbm2Gift = RBM2_GIFT.clone();
        rbm2Gift.setBoxRegular(true);
        rbmSubItemSampler.addModel(new SampleModel<>(rbm2Gift, 25));

        Item rbm3Gift = RBM3_GIFT.clone();
        rbm3Gift.setBoxRegular(true);
        rbmSubItemSampler.addModel(new SampleModel<>(rbm3Gift, 25));

        Item rbm4Gift = RBM4_GIFT.clone();
        rbm4Gift.setBoxRegular(true);
        rbmSubItemSampler.addModel(new SampleModel<>(rbm4Gift, 25));

        List<SampleModel<Item>> models = new LinkedList<>();
        models.add(new SampleModel<>(RB5_GIFT, 3));
        models.add(new SampleModel<>(RB6_GIFT, 4));
        models.add(new SampleModel<>(RB7_GIFT, 3));
        models.add(new SampleModel<>(RBM8_GIFT, 1));
        rbmExtraSubItemSamplers.addAll(createPackedSubItemSamplers(models));
    }

    private static void initRBSSubItemSampler() {
        Item rbs1Gift = RBS1_GIFT.clone();
        rbs1Gift.setBoxRegular(true);
        rbsSubItemSampler.addModel(new SampleModel<>(rbs1Gift, 28));

        Item rbs2Gift = RBS2_GIFT.clone();
        rbs2Gift.setBoxRegular(true);
        rbsSubItemSampler.addModel(new SampleModel<>(rbs2Gift, 28));

        Item rbs3Gift = RBS3_GIFT.clone();
        rbs3Gift.setBoxRegular(true);
        rbsSubItemSampler.addModel(new SampleModel<>(rbs3Gift, 28));

        Item rbs4Gift = RBS4_GIFT.clone();
        rbs4Gift.setMysterious(true);
        rbsSubItemSampler.addModel(new SampleModel<>(rbs4Gift, 5));

        rbsSubItemSampler.addModel(new SampleModel<>(RB5_GIFT, 3));
        rbsSubItemSampler.addModel(new SampleModel<>(RB6_GIFT, 3));
        rbsSubItemSampler.addModel(new SampleModel<>(RB7_GIFT, 3));
        rbsSubItemSampler.addModel(new SampleModel<>(RBS8_GIFT, 2));
    }

    private static void initRBPSubItemSampler() {
        Item rbp1Gift = RBP1_GIFT.clone();
        rbp1Gift.setBoxRegular(true);
        rbpSubItemSampler.addModel(new SampleModel<>(rbp1Gift, 28));

        Item rbp2Gift = RBP2_GIFT.clone();
        rbp2Gift.setBoxRegular(true);
        rbpSubItemSampler.addModel(new SampleModel<>(rbp2Gift, 28));

        Item rbp3Gift = RBP3_GIFT.clone();
        rbp3Gift.setBoxRegular(true);
        rbpSubItemSampler.addModel(new SampleModel<>(rbp3Gift, 28));

        Item rbp4Gift = RBP4_GIFT.clone();
        rbp4Gift.setMysterious(true);
        rbpSubItemSampler.addModel(new SampleModel<>(rbp4Gift, 5));

        rbpSubItemSampler.addModel(new SampleModel<>(RB5_GIFT, 3));
        rbpSubItemSampler.addModel(new SampleModel<>(RB6_GIFT, 3));
        rbpSubItemSampler.addModel(new SampleModel<>(RB7_GIFT, 3));
        rbpSubItemSampler.addModel(new SampleModel<>(RBP8_GIFT, 2));
    }

    private static void initRBWSubItemSampler() {
        Item rbw1Gift = RBW1_GIFT.clone();
        rbw1Gift.setBoxRegular(true);
        rbwSubItemSampler.addModel(new SampleModel<>(rbw1Gift, 28));

        Item rbw2Gift = RBW2_GIFT.clone();
        rbw2Gift.setBoxRegular(true);
        rbwSubItemSampler.addModel(new SampleModel<>(rbw2Gift, 28));

        Item rbw3Gift = RBW3_GIFT.clone();
        rbw3Gift.setBoxRegular(true);
        rbwSubItemSampler.addModel(new SampleModel<>(rbw3Gift, 28));

        Item rbw4Gift = RBW4_GIFT.clone();
        rbw4Gift.setMysterious(true);
        rbwSubItemSampler.addModel(new SampleModel<>(rbw4Gift, 5));

        rbwSubItemSampler.addModel(new SampleModel<>(RB5_GIFT, 3));
        rbwSubItemSampler.addModel(new SampleModel<>(RB6_GIFT, 3));
        rbwSubItemSampler.addModel(new SampleModel<>(RB7_GIFT, 3));
        rbwSubItemSampler.addModel(new SampleModel<>(RBW8_GIFT, 2));
    }

    private static void initRBOSubItemSampler() {
        Item rbo1Gift = RBO1_GIFT.clone();
        rbo1Gift.setBoxRegular(true);
        rboSubItemSampler.addModel(new SampleModel<>(rbo1Gift, 28));

        Item rbo2Gift = RBO2_GIFT.clone();
        rbo2Gift.setBoxRegular(true);
        rboSubItemSampler.addModel(new SampleModel<>(rbo2Gift, 28));

        Item rbo3Gift = RBO3_GIFT.clone();
        rbo3Gift.setBoxRegular(true);
        rboSubItemSampler.addModel(new SampleModel<>(rbo3Gift, 28));

        Item rbo4Gift = RBO4_GIFT.clone();
        rbo4Gift.setMysterious(true);
        rboSubItemSampler.addModel(new SampleModel<>(rbo4Gift, 5));

        rboSubItemSampler.addModel(new SampleModel<>(RB5_GIFT, 3));
        rboSubItemSampler.addModel(new SampleModel<>(RB6_GIFT, 3));
        rboSubItemSampler.addModel(new SampleModel<>(RB7_GIFT, 3));
        rboSubItemSampler.addModel(new SampleModel<>(RBO8_GIFT, 2));
    }

    private static void initRBNSubItemSampler() {
        Item rbn1Gift = RBN1_GIFT.clone();
        rbn1Gift.setBoxRegular(true);
        rbnSubItemSampler.addModel(new SampleModel<>(rbn1Gift, 28));

        Item rbn2Gift = RBN2_GIFT.clone();
        rbn2Gift.setBoxRegular(true);
        rbnSubItemSampler.addModel(new SampleModel<>(rbn2Gift, 28));

        Item rbn3Gift = RBN3_GIFT.clone();
        rbn3Gift.setBoxRegular(true);
        rbnSubItemSampler.addModel(new SampleModel<>(rbn3Gift, 28));

        Item rbn4Gift = RBN4_GIFT.clone();
        rbn4Gift.setMysterious(true);
        rbnSubItemSampler.addModel(new SampleModel<>(rbn4Gift, 5));

        rbnSubItemSampler.addModel(new SampleModel<>(RB5_GIFT, 3));
        rbnSubItemSampler.addModel(new SampleModel<>(RB6_GIFT, 3));
        rbnSubItemSampler.addModel(new SampleModel<>(RB7_GIFT, 3));
        rbnSubItemSampler.addModel(new SampleModel<>(RBN8_GIFT, 2));
    }

    // 全屏子物品
    private static void initABSubItemSampler() {
        Item ab1Gift = AB1_GIFT.clone();
        ab1Gift.setBoxRegular(true);
        abSubItemSampler.addModel(new SampleModel<>(ab1Gift, 28));

        Item ab2Gift = AB2_GIFT.clone();
        ab2Gift.setBoxRegular(true);
        abSubItemSampler.addModel(new SampleModel<>(ab2Gift, 28));

        Item ab3Gift = AB3_GIFT.clone();
        ab3Gift.setBoxRegular(true);
        abSubItemSampler.addModel(new SampleModel<>(ab3Gift, 28));

        abSubItemSampler.addModel(new SampleModel<>(RB8_GIFT, 4));
        abSubItemSampler.addModel(new SampleModel<>(AB5_GIFT, 2));
        abSubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 10));
    }

    private static void initAB2SubItemSampler() {
        Item ab21Gift = AB1_GIFT.clone();
        ab21Gift.setBoxRegular(true);
        ab2SubItemSampler.addModel(new SampleModel<>(ab21Gift, 28));

        Item ab22Gift = AB2_GIFT.clone();
        ab22Gift.setBoxRegular(true);
        ab2SubItemSampler.addModel(new SampleModel<>(ab22Gift, 28));

        Item ab23Gift = AB3_GIFT.clone();
        ab23Gift.setBoxRegular(true);
        ab2SubItemSampler.addModel(new SampleModel<>(ab23Gift, 28));

        ab2SubItemSampler.addModel(new SampleModel<>(RB210_GIFT, 4));
        ab2SubItemSampler.addModel(new SampleModel<>(AB25_GIFT, 2));
        ab2SubItemSampler.addModel(new SampleModel<>(AB26_GIFT, 2));
        ab2SubItemSampler.addModel(new SampleModel<>(AB27_GIFT, 1));
        ab2SubItemSampler.addModel(new SampleModel<>(AB28_GIFT, 1));
        ab2SubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 6));
    }

    private static void initABCSubItemSampler() {
        Item abc1Gift = AB1_GIFT.clone();
        abc1Gift.setBoxRegular(true);
        abcSubItemSampler.addModel(new SampleModel<>(abc1Gift, 28));

        Item abc2Gift = AB2_GIFT.clone();
        abc2Gift.setBoxRegular(true);
        abcSubItemSampler.addModel(new SampleModel<>(abc2Gift, 28));

        Item abc3Gift = AB3_GIFT.clone();
        abc3Gift.setBoxRegular(true);
        abcSubItemSampler.addModel(new SampleModel<>(abc3Gift, 28));

        abcSubItemSampler.addModel(new SampleModel<>(RBC8_GIFT, 4));
        abcSubItemSampler.addModel(new SampleModel<>(ABC5_GIFT, 2));
        abcSubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 10));
    }

    private static void initABMSubItemSampler() {
        abmSubItemSampler.addModel(new SampleModel<>(RBM8_GIFT, 90));
        abmSubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 10));

        List<SampleModel<Item>> models = new LinkedList<>();
        models.add(new SampleModel<>(AB1_GIFT, 4));
        models.add(new SampleModel<>(AB2_GIFT, 4));
        models.add(new SampleModel<>(AB3_GIFT, 3));
        models.add(new SampleModel<>(ABM6_GIFT, 3));
        models.add(new SampleModel<>(ABM7_GIFT, 1));
        abmExtraSubItemSamplers.addAll(createPackedSubItemSamplers(models));
    }

    private static void initABSSubItemSampler() {
        Item abs1Gift = AB1_GIFT.clone();
        abs1Gift.setBoxRegular(true);
        absSubItemSampler.addModel(new SampleModel<>(abs1Gift, 28));

        Item abs2Gift = AB2_GIFT.clone();
        abs2Gift.setBoxRegular(true);
        absSubItemSampler.addModel(new SampleModel<>(abs2Gift, 28));

        Item abs3Gift = AB3_GIFT.clone();
        abs3Gift.setBoxRegular(true);
        absSubItemSampler.addModel(new SampleModel<>(abs3Gift, 28));

        absSubItemSampler.addModel(new SampleModel<>(RBS8_GIFT, 4));
        absSubItemSampler.addModel(new SampleModel<>(ABS5_GIFT, 2));
        absSubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 10));
    }

    private static void initABPSubItemSampler() {
        Item abp1Gift = AB1_GIFT.clone();
        abp1Gift.setBoxRegular(true);
        abpSubItemSampler.addModel(new SampleModel<>(abp1Gift, 28));

        Item abp2Gift = AB2_GIFT.clone();
        abp2Gift.setBoxRegular(true);
        abpSubItemSampler.addModel(new SampleModel<>(abp2Gift, 28));

        Item abp3Gift = AB3_GIFT.clone();
        abp3Gift.setBoxRegular(true);
        abpSubItemSampler.addModel(new SampleModel<>(abp3Gift, 28));

        abpSubItemSampler.addModel(new SampleModel<>(RBP8_GIFT, 4));
        abpSubItemSampler.addModel(new SampleModel<>(ABP5_GIFT, 2));
        abpSubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 10));
    }

    private static void initABWSubItemSampler() {
        Item abw1Gift = AB1_GIFT.clone();
        abw1Gift.setBoxRegular(true);
        abwSubItemSampler.addModel(new SampleModel<>(abw1Gift, 28));

        Item abw2Gift = AB2_GIFT.clone();
        abw2Gift.setBoxRegular(true);
        abwSubItemSampler.addModel(new SampleModel<>(abw2Gift, 28));

        Item abw3Gift = AB3_GIFT.clone();
        abw3Gift.setBoxRegular(true);
        abwSubItemSampler.addModel(new SampleModel<>(abw3Gift, 28));

        abwSubItemSampler.addModel(new SampleModel<>(RBW8_GIFT, 4));
        abwSubItemSampler.addModel(new SampleModel<>(ABW5_GIFT, 2));
        abwSubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 10));
    }

    private static void initABFSubItemSampler() {
        Item abf1Gift = AB1_GIFT.clone();
        abf1Gift.setBoxRegular(true);
        abfSubItemSampler.addModel(new SampleModel<>(abf1Gift, 28));

        Item abf2Gift = AB2_GIFT.clone();
        abf2Gift.setBoxRegular(true);
        abfSubItemSampler.addModel(new SampleModel<>(abf2Gift, 28));

        Item abf3Gift = AB3_GIFT.clone();
        abf3Gift.setBoxRegular(true);
        abfSubItemSampler.addModel(new SampleModel<>(abf3Gift, 28));

        abfSubItemSampler.addModel(new SampleModel<>(ABF4_GIFT, 4));
        abfSubItemSampler.addModel(new SampleModel<>(ABF5_GIFT, 2));
        abfSubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 10));
    }

    private static void initABOSubItemSampler() {
        Item abo1Gift = AB1_GIFT.clone();
        abo1Gift.setBoxRegular(true);
        aboSubItemSampler.addModel(new SampleModel<>(abo1Gift, 28));

        Item abo2Gift = AB2_GIFT.clone();
        abo2Gift.setBoxRegular(true);
        aboSubItemSampler.addModel(new SampleModel<>(abo2Gift, 28));

        Item abo3Gift = AB3_GIFT.clone();
        abo3Gift.setBoxRegular(true);
        aboSubItemSampler.addModel(new SampleModel<>(abo3Gift, 28));

        aboSubItemSampler.addModel(new SampleModel<>(RBO8_GIFT, 4));
        aboSubItemSampler.addModel(new SampleModel<>(ABO5_GIFT, 2));
        aboSubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 10));
    }

    private static void initABTSubItemSampler() {
        Item abt1Gift = AB1_GIFT.clone();
        abt1Gift.setBoxRegular(true);
        abtSubItemSampler.addModel(new SampleModel<>(abt1Gift, 28));

        Item abt2Gift = AB2_GIFT.clone();
        abt2Gift.setBoxRegular(true);
        abtSubItemSampler.addModel(new SampleModel<>(abt2Gift, 28));

        Item abt3Gift = AB3_GIFT.clone();
        abt3Gift.setBoxRegular(true);
        abtSubItemSampler.addModel(new SampleModel<>(abt3Gift, 28));

        abtSubItemSampler.addModel(new SampleModel<>(ABT4_GIFT, 4));
        abtSubItemSampler.addModel(new SampleModel<>(ABT5_GIFT, 2));
        abtSubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 10));
    }

    private static void initABNSubItemSampler() {
        Item abn1Gift = AB1_GIFT.clone();
        abn1Gift.setBoxRegular(true);
        abnSubItemSampler.addModel(new SampleModel<>(abn1Gift, 28));

        Item abn2Gift = AB2_GIFT.clone();
        abn2Gift.setBoxRegular(true);
        abnSubItemSampler.addModel(new SampleModel<>(abn2Gift, 28));

        Item abn3Gift = AB3_GIFT.clone();
        abn3Gift.setBoxRegular(true);
        abnSubItemSampler.addModel(new SampleModel<>(abn3Gift, 28));

        abnSubItemSampler.addModel(new SampleModel<>(RBN8_GIFT, 4));
        abnSubItemSampler.addModel(new SampleModel<>(ABN5_GIFT, 2));
        abnSubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 10));
    }

    private static void initABISubItemSampler() {
        Item abi1Gift = AB1_GIFT.clone();
        abi1Gift.setBoxRegular(true);
        abiSubItemSampler.addModel(new SampleModel<>(abi1Gift, 28));

        Item abi2Gift = AB2_GIFT.clone();
        abi2Gift.setBoxRegular(true);
        abiSubItemSampler.addModel(new SampleModel<>(abi2Gift, 28));

        Item abi3Gift = AB3_GIFT.clone();
        abi3Gift.setBoxRegular(true);
        abiSubItemSampler.addModel(new SampleModel<>(abi3Gift, 28));

        abiSubItemSampler.addModel(new SampleModel<>(ABI4_GIFT, 4));
        abiSubItemSampler.addModel(new SampleModel<>(ABI5_GIFT, 2));
        abiSubItemSampler.addModel(new SampleModel<>(AB6_GIFT, 10));
    }

    // 辉煌子物品
    private static void initDBSubItemSampler() {
        dbSubItemSampler.addModel(new SampleModel<>(DB1_GIFT, 5));

        Item db2Gift = DB2_GIFT.clone();
        db2Gift.setBoxRegular(true);
        dbSubItemSampler.addModel(new SampleModel<>(db2Gift, 35));

        dbSubItemSampler.addModel(new SampleModel<>(AB5_GIFT, 10));

        Item db4Gift = DB4_GIFT.clone();
        db4Gift.setBoxRegular(true);
        dbSubItemSampler.addModel(new SampleModel<>(db4Gift, 35));

        dbSubItemSampler.addModel(new SampleModel<>(DB5_GIFT, 15));
    }

    private static void initDB2SubItemSampler() {
        db2SubItemSampler.addModel(new SampleModel<>(DB1_GIFT, 25));
        db2SubItemSampler.addModel(new SampleModel<>(DB22_GIFT, 25));

        Item db23Gift = DB2_GIFT.clone();
        db23Gift.setBoxRegular(true);
        db2SubItemSampler.addModel(new SampleModel<>(db23Gift, 350));

        db2SubItemSampler.addModel(new SampleModel<>(AB27_GIFT, 50));

        Item db25Gift = DB4_GIFT.clone();
        db25Gift.setBoxRegular(true);
        db2SubItemSampler.addModel(new SampleModel<>(db25Gift, 350));

        db2SubItemSampler.addModel(new SampleModel<>(AB28_GIFT, 50));
        db2SubItemSampler.addModel(new SampleModel<>(AB25_GIFT, 75));
        db2SubItemSampler.addModel(new SampleModel<>(DB5_GIFT, 75));
    }

    private static void initDBSSubItemSampler() {
        dbsSubItemSampler.addModel(new SampleModel<>(DB1_GIFT, 5));

        Item dbs2Gift = DB2_GIFT.clone();
        dbs2Gift.setBoxRegular(true);
        dbsSubItemSampler.addModel(new SampleModel<>(dbs2Gift, 35));

        dbsSubItemSampler.addModel(new SampleModel<>(ABS5_GIFT, 10));

        Item dbs4Gift = DB4_GIFT.clone();
        dbs4Gift.setBoxRegular(true);
        dbsSubItemSampler.addModel(new SampleModel<>(dbs4Gift, 35));

        dbsSubItemSampler.addModel(new SampleModel<>(DB5_GIFT, 15));
    }

    private static void initDBPSubItemSampler() {
        dbpSubItemSampler.addModel(new SampleModel<>(DB1_GIFT, 5));

        Item dbp2Gift = DB2_GIFT.clone();
        dbp2Gift.setBoxRegular(true);
        dbpSubItemSampler.addModel(new SampleModel<>(dbp2Gift, 35));

        dbpSubItemSampler.addModel(new SampleModel<>(ABP5_GIFT, 10));

        Item dbp4Gift = DB4_GIFT.clone();
        dbp4Gift.setBoxRegular(true);
        dbpSubItemSampler.addModel(new SampleModel<>(dbp4Gift, 35));

        dbpSubItemSampler.addModel(new SampleModel<>(DB5_GIFT, 15));
    }

    private static void initDBWSubItemSampler() {
        dbwSubItemSampler.addModel(new SampleModel<>(DB1_GIFT, 5));

        Item dbw2Gift = DB2_GIFT.clone();
        dbw2Gift.setBoxRegular(true);
        dbwSubItemSampler.addModel(new SampleModel<>(dbw2Gift, 35));

        dbwSubItemSampler.addModel(new SampleModel<>(ABW5_GIFT, 10));

        Item dbw4Gift = DB4_GIFT.clone();
        dbw4Gift.setBoxRegular(true);
        dbwSubItemSampler.addModel(new SampleModel<>(dbw4Gift, 35));

        dbwSubItemSampler.addModel(new SampleModel<>(DB5_GIFT, 15));
    }

    private static void initDBFSubItemSampler() {
        dbfSubItemSampler.addModel(new SampleModel<>(DB1_GIFT, 5));

        Item dbf2Gift = DB2_GIFT.clone();
        dbf2Gift.setBoxRegular(true);
        dbfSubItemSampler.addModel(new SampleModel<>(dbf2Gift, 35));

        dbfSubItemSampler.addModel(new SampleModel<>(ABF5_GIFT, 10));

        Item dbf4Gift = DB4_GIFT.clone();
        dbf4Gift.setBoxRegular(true);
        dbfSubItemSampler.addModel(new SampleModel<>(dbf4Gift, 35));

        dbfSubItemSampler.addModel(new SampleModel<>(DB5_GIFT, 15));
    }

    private static void initDBOSubItemSampler() {
        dboSubItemSampler.addModel(new SampleModel<>(DB1_GIFT, 5));

        Item dbn2Gift = DB2_GIFT.clone();
        dbn2Gift.setBoxRegular(true);
        dboSubItemSampler.addModel(new SampleModel<>(dbn2Gift, 35));

        dboSubItemSampler.addModel(new SampleModel<>(ABO5_GIFT, 10));

        Item dbn4Gift = DB4_GIFT.clone();
        dbn4Gift.setBoxRegular(true);
        dboSubItemSampler.addModel(new SampleModel<>(dbn4Gift, 35));

        dboSubItemSampler.addModel(new SampleModel<>(DB5_GIFT, 15));
    }

    private static void initDBTSubItemSampler() {
        dbtSubItemSampler.addModel(new SampleModel<>(DB1_GIFT, 5));

        Item dbt2Gift = DB2_GIFT.clone();
        dbt2Gift.setBoxRegular(true);
        dbtSubItemSampler.addModel(new SampleModel<>(dbt2Gift, 35));

        dbtSubItemSampler.addModel(new SampleModel<>(ABT5_GIFT, 10));

        Item dbt4Gift = DB4_GIFT.clone();
        dbt4Gift.setBoxRegular(true);
        dbtSubItemSampler.addModel(new SampleModel<>(dbt4Gift, 35));

        dbtSubItemSampler.addModel(new SampleModel<>(DB5_GIFT, 15));
    }

    private static void initDBNSubItemSampler() {
        dbnSubItemSampler.addModel(new SampleModel<>(DB1_GIFT, 5));

        Item dbn2Gift = DB2_GIFT.clone();
        dbn2Gift.setBoxRegular(true);
        dbnSubItemSampler.addModel(new SampleModel<>(dbn2Gift, 35));

        dbnSubItemSampler.addModel(new SampleModel<>(ABN5_GIFT, 10));

        Item dbn4Gift = DB4_GIFT.clone();
        dbn4Gift.setBoxRegular(true);
        dbnSubItemSampler.addModel(new SampleModel<>(dbn4Gift, 35));

        dbnSubItemSampler.addModel(new SampleModel<>(DB5_GIFT, 15));
    }

    private static void initDBISubItemSampler() {
        dbiSubItemSampler.addModel(new SampleModel<>(DB1_GIFT, 5));

        Item dbi2Gift = DB2_GIFT.clone();
        dbi2Gift.setBoxRegular(true);
        dbiSubItemSampler.addModel(new SampleModel<>(dbi2Gift, 35));

        dbiSubItemSampler.addModel(new SampleModel<>(ABI5_GIFT, 10));

        Item dbi4Gift = DB4_GIFT.clone();
        dbi4Gift.setBoxRegular(true);
        dbiSubItemSampler.addModel(new SampleModel<>(dbi4Gift, 35));

        dbiSubItemSampler.addModel(new SampleModel<>(DB5_GIFT, 15));
    }

    // 构造多爆物品生成器
    private static List<Sampler<Item>> createPackedSubItemSamplers(List<SampleModel<Item>> models) {
        List<Sampler<Item>> subItemSamplers = new LinkedList<>();
        for (SampleModel<Item> model : models) {
            Sampler<Item> sampler = new Sampler<>();
            double w = model.getWeight();
            sampler.addModel(new SampleModel<>(null, 100 - w));
            sampler.addModel(model);
            subItemSamplers.add(sampler);
        }
        return subItemSamplers;
    }
}
