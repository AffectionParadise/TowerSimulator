package net.doge.data;

import net.doge.constant.IconKey;
import net.doge.entity.Transaction;

import java.util.LinkedList;
import java.util.List;

public class TransactionData {
    public static List<Transaction> transactions = new LinkedList<>();

    static {
        initData();
    }

    public static void initData() {
        // 100 档以上按最近两个基准档的单价比逐档递推（一塔 50→100，二塔和三塔 30→100）。
        // 所有价格仅向下抹去个位。
        // 一塔
        transactions.add(new Transaction(IconKey.BASIC_STEP, ItemData.BASIC_STEP, 1, ItemData.ADVANCED_COIN, 10));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 1000000, ItemData.ADVANCED_COIN, 4567470));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 500000, ItemData.ADVANCED_COIN, 2408060));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 100000, ItemData.ADVANCED_COIN, 507830));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 50000, ItemData.ADVANCED_COIN, 267740));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 10000, ItemData.ADVANCED_COIN, 56460));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 5000, ItemData.ADVANCED_COIN, 29760));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 1000, ItemData.ADVANCED_COIN, 6270));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 500, ItemData.ADVANCED_COIN, 3310));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 100, ItemData.ADVANCED_COIN, 690));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 50, ItemData.ADVANCED_COIN, 360));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 20, ItemData.ADVANCED_COIN, 160));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 10, ItemData.ADVANCED_COIN, 90));

        // 二塔
        transactions.add(new Transaction(IconKey.REGULAR_STEP, ItemData.REGULAR_STEP, 1, ItemData.ADVANCED_COIN, 128));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 1000000, ItemData.ADVANCED_COIN, 89701270));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 500000, ItemData.ADVANCED_COIN, 46013190));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 100000, ItemData.ADVANCED_COIN, 9441170));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 50000, ItemData.ADVANCED_COIN, 4842940));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 10000, ItemData.ADVANCED_COIN, 993690));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 5000, ItemData.ADVANCED_COIN, 509720));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 1000, ItemData.ADVANCED_COIN, 104580));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 500, ItemData.ADVANCED_COIN, 53640));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 100, ItemData.ADVANCED_COIN, 11000));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 30, ItemData.ADVANCED_COIN, 3380));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 10, ItemData.ADVANCED_COIN, 1180));

        // 三塔
        transactions.add(new Transaction(IconKey.ADVANCED_STEP, ItemData.ADVANCED_STEP, 1, ItemData.ADVANCED_COIN, 298));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 1000000, ItemData.ADVANCED_COIN, 220097860));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 500000, ItemData.ADVANCED_COIN, 112483270));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 100000, ItemData.ADVANCED_COIN, 22994290));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 50000, ItemData.ADVANCED_COIN, 11751460));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 10000, ItemData.ADVANCED_COIN, 2402280));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 5000, ItemData.ADVANCED_COIN, 1227710));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 1000, ItemData.ADVANCED_COIN, 250970));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 500, ItemData.ADVANCED_COIN, 128260));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 100, ItemData.ADVANCED_COIN, 26220));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 30, ItemData.ADVANCED_COIN, 8040));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 10, ItemData.ADVANCED_COIN, 2680));
    }
}
