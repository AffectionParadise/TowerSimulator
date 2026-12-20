package net.doge.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum StorageKey {
    // SHOW 经验
    SHOW_EXP("ShowExp"),
    // 金蘑菇消耗数量
    ADVANCED_COIN_CONSUMED("AdvancedCoinConsumed"),
    // 礼物经验
    GIFT_EXP("GiftExp"),
    // 三塔牌子经验
    ADVANCED_STEP_EXP("AdvancedStepExp"),
    // 三塔通关次数
    ADVANCED_TOWER_CLEARED("AdvancedTowerCleared"),
    // 金塔通关次数
    DELUXE_TOWER_CLEARED("DeluxeTowerCleared"),
    // 总价值
    TOTAL_VALUE("TotalValue"),
    // 礼物积分
    GIFT_POINTS("GiftPoints"),
    // 一塔牌子数量
    BASIC_STEP_NUM("BasicStepNum"),
    // 二塔牌子数量
    REGULAR_STEP_NUM("RegularStepNum"),
    // 三塔牌子数量
    ADVANCED_STEP_NUM("AdvancedStepNum"),
    // 积累步数
    GATHERED_STEP_NUM("GatheredStepNum"),
    // 金塔牌子数量
    DELUXE_STEP_NUM("DeluxeStepNum"),
    // 魔盒数量
    MAGIC_BOX_NUM("MagicBoxNum"),
    // 钥匙数量
    REGULAR_KEY_NUM("RegularKeyNum"),
    ADVANCED_KEY_NUM("AdvancedKeyNum"),
    DELUXE_KEY_NUM("DeluxeKeyNum"),
    // 币数量
    COIN_NUM("CoinNum"),
    // 30 礼物数量
    BASIC_GIFT_NUM("BasicGiftNum"),
    BASIC_GIFT_2_NUM("BasicGift2Num"),
    // 300 礼物数量
    REGULAR_GIFT_NUM("RegularGiftNum"),
    REGULAR_GIFT_21_NUM("RegularGift21Num"),
    REGULAR_GIFT_M_NUM("RegularGiftMNum"),
    // 10k 礼物数量
    REGULAR_GIFT_2_NUM("RegularGift2Num"),
    // 赠送金蘑菇数量
    REGULAR_COIN_NUM("RegularCoinNum"),
    // 金蘑菇数量
    ADVANCED_COIN_NUM("AdvancedCoinNum"),
    // 雕像数量
    STATUE_NUM("StatueNum"),
    // 小碎片数量
    BASIC_SHARD_NUM("BasicShardNum"),
    // 中碎片数量
    REGULAR_SHARD_NUM("RegularShardNum"),
    // 大碎片数量
    ADVANCED_SHARD_NUM("AdvancedShardNum"),
    // 通用碎片数量
    COMMON_SHARD_NUM("CommonShardNum"),
    // 小盒子数量
    BASIC_BOX_NUM("basicBoxNum"),
    BASIC_BOX_2_NUM("basicBox2Num"),
    BASIC_BOX_C_NUM("basicBoxCNum"),
    BASIC_BOX_M_NUM("basicBoxMNum"),
    BASIC_BOX_S_NUM("basicBoxSNum"),
    BASIC_BOX_P_NUM("basicBoxPNum"),
    BASIC_BOX_W_NUM("basicBoxWNum"),
    BASIC_BOX_O_NUM("basicBoxONum"),
    BASIC_BOX_N_NUM("basicBoxNNum"),
    // 大盒子数量
    REGULAR_BOX_NUM("RegularBoxNum"),
    REGULAR_BOX_2_NUM("RegularBox2Num"),
    REGULAR_BOX_C_NUM("RegularBoxCNum"),
    REGULAR_BOX_M_NUM("RegularBoxMNum"),
    REGULAR_BOX_S_NUM("RegularBoxSNum"),
    REGULAR_BOX_P_NUM("RegularBoxPNum"),
    REGULAR_BOX_W_NUM("RegularBoxWNum"),
    REGULAR_BOX_O_NUM("RegularBoxONum"),
    REGULAR_BOX_N_NUM("RegularBoxNNum"),
    // 全屏数量
    ADVANCED_BOX_NUM("AdvancedBoxNum"),
    ADVANCED_BOX_2_NUM("AdvancedBox2Num"),
    ADVANCED_BOX_C_NUM("AdvancedBoxCNum"),
    ADVANCED_BOX_M_NUM("AdvancedBoxMNum"),
    ADVANCED_BOX_S_NUM("AdvancedBoxSNum"),
    ADVANCED_BOX_P_NUM("AdvancedBoxPNum"),
    ADVANCED_BOX_W_NUM("AdvancedBoxWNum"),
    ADVANCED_BOX_F_NUM("AdvancedBoxFNum"),
    ADVANCED_BOX_O_NUM("AdvancedBoxONum"),
    ADVANCED_BOX_T_NUM("AdvancedBoxTNum"),
    ADVANCED_BOX_N_NUM("AdvancedBoxNNum"),
    ADVANCED_BOX_I_NUM("AdvancedBoxINum"),
    // 辉煌数量
    DELUXE_BOX_NUM("DeluxeBoxNum"),
    DELUXE_BOX_2_NUM("DeluxeBox2Num"),
    DELUXE_BOX_S_NUM("DeluxeBoxSNum"),
    DELUXE_BOX_P_NUM("DeluxeBoxPNum"),
    DELUXE_BOX_W_NUM("DeluxeBoxWNum"),
    DELUXE_BOX_F_NUM("DeluxeBoxFNum"),
    DELUXE_BOX_O_NUM("DeluxeBoxONum"),
    DELUXE_BOX_T_NUM("DeluxeBoxTNum"),
    DELUXE_BOX_N_NUM("DeluxeBoxNNum"),
    DELUXE_BOX_I_NUM("DeluxeBoxINum"),
    // 1m 数量
    ADVANCED_GIFT_NUM("AdvancedGiftNum"),
    ADVANCED_GIFT_21_NUM("AdvancedGift21Num"),
    ADVANCED_GIFT_C_NUM("AdvancedGiftCNum"),
    ADVANCED_GIFT_M_NUM("AdvancedGiftMNum"),
    ADVANCED_GIFT_S_NUM("AdvancedGiftSNum"),
    ADVANCED_GIFT_P_NUM("AdvancedGiftPNum"),
    ADVANCED_GIFT_W_NUM("AdvancedGiftWNum"),
    ADVANCED_GIFT_O_NUM("AdvancedGiftONum"),
    ADVANCED_GIFT_N_NUM("AdvancedGiftNNum"),
    // 500k 数量
    ADVANCED_GIFT_2_NUM("AdvancedGift2Num"),
    ADVANCED_GIFT_22_NUM("AdvancedGift22Num"),
    ADVANCED_GIFT_S2_NUM("AdvancedGiftS2Num"),
    ADVANCED_GIFT_P2_NUM("AdvancedGiftP2Num"),
    ADVANCED_GIFT_W2_NUM("AdvancedGiftW2Num"),
    ADVANCED_GIFT_W22_NUM("AdvancedGiftW22Num"),
    ADVANCED_GIFT_O2_NUM("AdvancedGiftO2Num"),
    ADVANCED_GIFT_N2_NUM("AdvancedGiftN2Num"),
    ADVANCED_GIFT_N22_NUM("AdvancedGiftN22Num"),
    // 1.5m 数量
    ADVANCED_GIFT_23_NUM("AdvancedGift23Num"),
    // 情定爱琴海数量
    DELUXE_GIFT_NUM("DeluxeGiftNum"),
    // 爱之天使号数量
    DELUXE_GIFT_2_NUM("DeluxeGift2Num"),
    // 玫瑰跑车-青花瓷数量
    DELUXE_GIFT_3_NUM("DeluxeGift3Num"),
    // 玫瑰跑车数量
    DELUXE_GIFT_4_NUM("DeluxeGift4Num"),
    // 玫瑰跑车-神龙数量
    DELUXE_GIFT_5_NUM("DeluxeGift5Num"),
    // 玫瑰跑车-银河数量
    DELUXE_GIFT_6_NUM("DeluxeGift6Num"),
    // 玫瑰跑车-玄凤数量
    DELUXE_GIFT_7_NUM("DeluxeGift7Num"),
    // 玫瑰跑车-天狼数量
    DELUXE_GIFT_8_NUM("DeluxeGift8Num"),
    // 玫瑰跑车-金乌数量
    DELUXE_GIFT_9_NUM("DeluxeGift9Num"),
    // 太乙·皆为虚妄数量
    DELUXE_GIFT_10_NUM("DeluxeGift10Num"),
    // 起源·应龙数量
    ULTIMATE_GIFT_NUM("UltimateGiftNum"),
    // 起源·黑洞数量
    ULTIMATE_GIFT_2_NUM("UltimateGift2Num"),
    // 起源·银河数量
    ULTIMATE_GIFT_3_NUM("UltimateGift3Num"),
    // 起源·星陨数量
    ULTIMATE_GIFT_4_NUM("UltimateGift4Num"),
    // 嘉年华孢子兑换券数量
    TICKET("Ticket"),
    // 好吃的骨头数量
    SKIN1_NUM("Skin1Num"),
    // 丘比特数量
    SKIN2_NUM("Skin2Num"),
    // 王子数量
    SKIN3_NUM("Skin3Num"),
    // 公主数量
    SKIN4_NUM("Skin4Num"),

    // 小盒子子物品数量
    BB4_GIFT_NUM("BB4GiftNum"),
    BB5_GIFT_NUM("BB5GiftNum"),
    BB6_GIFT_NUM("BB6GiftNum"),
    BB7_GIFT_NUM("BB7GiftNum"),
    BB8_GIFT_NUM("BB8GiftNum"),
    BB9_GIFT_NUM("BB9GiftNum"),

    // 大盒子子物品数量
    RB1_GIFT_NUM("RB1GiftNum"),
    RB21_GIFT_NUM("RB21GiftNum"),
    RBC1_GIFT_NUM("RBC1GiftNum"),
    RBM1_GIFT_NUM("RBM1GiftNum"),
    RBS1_GIFT_NUM("RBS1GiftNum"),
    RBP1_GIFT_NUM("RBP1GiftNum"),
    RBW1_GIFT_NUM("RBW1GiftNum"),
    RBO1_GIFT_NUM("RBO1GiftNum"),
    RBN1_GIFT_NUM("RBN1GiftNum"),

    RB2_GIFT_NUM("RB2GiftNum"),
    RB22_GIFT_NUM("RB22GiftNum"),
    RBC2_GIFT_NUM("RBC2GiftNum"),
    RBM2_GIFT_NUM("RBM2GiftNum"),
    RBS2_GIFT_NUM("RBS2GiftNum"),
    RBP2_GIFT_NUM("RBP2GiftNum"),
    RBW2_GIFT_NUM("RBW2GiftNum"),
    RBO2_GIFT_NUM("RBO2GiftNum"),
    RBN2_GIFT_NUM("RBN2GiftNum"),

    RB3_GIFT_NUM("RB3GiftNum"),
    RB23_GIFT_NUM("RB23GiftNum"),
    RBC3_GIFT_NUM("RBC3GiftNum"),
    RBM3_GIFT_NUM("RBM3GiftNum"),
    RBS3_GIFT_NUM("RBS3GiftNum"),
    RBP3_GIFT_NUM("RBP3GiftNum"),
    RBW3_GIFT_NUM("RBW3GiftNum"),
    RBO3_GIFT_NUM("RBO3GiftNum"),
    RBN3_GIFT_NUM("RBN3GiftNum"),

    RB4_GIFT_NUM("RB4GiftNum"),
    RB24_GIFT_NUM("RB24GiftNum"),
    RBC4_GIFT_NUM("RBC4GiftNum"),
    RBM4_GIFT_NUM("RBM4GiftNum"),
    RBS4_GIFT_NUM("RBS4GiftNum"),
    RBP4_GIFT_NUM("RBP4GiftNum"),
    RBW4_GIFT_NUM("RBW4GiftNum"),
    RBO4_GIFT_NUM("RBO4GiftNum"),
    RBN4_GIFT_NUM("RBN4GiftNum"),

    RB5_GIFT_NUM("RB5GiftNum"),
    RB25_GIFT_NUM("RB25GiftNum"),
    RB6_GIFT_NUM("RB6GiftNum"),
    RB26_GIFT_NUM("RB26GiftNum"),
    RB7_GIFT_NUM("RB7GiftNum"),
    RB27_GIFT_NUM("RB27GiftNum"),

    RB8_GIFT_NUM("RB8GiftNum"),
    RB28_GIFT_NUM("RB28GiftNum"),
    RBC8_GIFT_NUM("RBC8GiftNum"),
    RBM8_GIFT_NUM("RBM8GiftNum"),
    RBS8_GIFT_NUM("RBS8GiftNum"),
    RBP8_GIFT_NUM("RBP8GiftNum"),
    RBW8_GIFT_NUM("RBW8GiftNum"),
    RBO8_GIFT_NUM("RBO8GiftNum"),
    RBN8_GIFT_NUM("RBN8GiftNum"),

    RB29_GIFT_NUM("RB29GiftNum"),
    RB210_GIFT_NUM("RB210GiftNum"),

    // 全屏子物品数量
    AB1_GIFT_NUM("AB1GiftNum"),
    AB2_GIFT_NUM("AB2GiftNum"),
    AB3_GIFT_NUM("AB3GiftNum"),
    ABF4_GIFT_NUM("ABF4GiftNum"),
    ABT4_GIFT_NUM("ABT4GiftNum"),
    ABI4_GIFT_NUM("ABI4GiftNum"),
    AB5_GIFT_NUM("AB5GiftNum"),
    AB25_GIFT_NUM("AB25GiftNum"),
    ABC5_GIFT_NUM("ABC5GiftNum"),
    ABS5_GIFT_NUM("ABS5GiftNum"),
    ABP5_GIFT_NUM("ABP5GiftNum"),
    ABW5_GIFT_NUM("ABW5GiftNum"),
    ABF5_GIFT_NUM("ABF5GiftNum"),
    ABO5_GIFT_NUM("ABO5GiftNum"),
    ABT5_GIFT_NUM("ABT5GiftNum"),
    ABN5_GIFT_NUM("ABN5GiftNum"),
    ABI5_GIFT_NUM("ABI5GiftNum"),
    AB6_GIFT_NUM("AB6GiftNum"),
    AB26_GIFT_NUM("AB26GiftNum"),
    ABM6_GIFT_NUM("ABM6GiftNum"),
    AB27_GIFT_NUM("AB27GiftNum"),
    ABM7_GIFT_NUM("ABM7GiftNum"),
    AB28_GIFT_NUM("AB28GiftNum"),

    // 辉煌子物品数量
    DB1_GIFT_NUM("DB1GiftNum"),
    DB2_GIFT_NUM("DB2GiftNum"),
    DB22_GIFT_NUM("DB22GiftNum"),
    DB4_GIFT_NUM("DB4GiftNum"),
    DB5_GIFT_NUM("DB5GiftNum");

    private final String value;

    public static StorageKey find(String value) {
        for (StorageKey key : StorageKey.values()) {
            if (key.value.equals(value)) return key;
        }
        return null;
    }

    @Override
    public String toString() {
        return value;
    }
}
