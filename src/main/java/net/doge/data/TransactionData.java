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
        // 每档以递推后的单价乘以数量，四舍五入为整数金蘑菇。
        // 一塔
        transactions.add(new Transaction(IconKey.BASIC_STEP, ItemData.BASIC_STEP, 1, ItemData.ADVANCED_COIN, 10));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 100000, ItemData.ADVANCED_COIN, 507833));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 50000, ItemData.ADVANCED_COIN, 267740));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 10000, ItemData.ADVANCED_COIN, 56463));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 5000, ItemData.ADVANCED_COIN, 29769));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 1000, ItemData.ADVANCED_COIN, 6278));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 500, ItemData.ADVANCED_COIN, 3310));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 100, ItemData.ADVANCED_COIN, 698));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 50, ItemData.ADVANCED_COIN, 368));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 20, ItemData.ADVANCED_COIN, 160));
        transactions.add(new Transaction(IconKey.BASIC_STEP_TRANSACTION, ItemData.BASIC_STEP, 10, ItemData.ADVANCED_COIN, 90));

        // 二塔
        transactions.add(new Transaction(IconKey.REGULAR_STEP, ItemData.REGULAR_STEP, 1, ItemData.ADVANCED_COIN, 128));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 100000, ItemData.ADVANCED_COIN, 9441175));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 50000, ItemData.ADVANCED_COIN, 4842948));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 10000, ItemData.ADVANCED_COIN, 993696));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 5000, ItemData.ADVANCED_COIN, 509727));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 1000, ItemData.ADVANCED_COIN, 104588));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 500, ItemData.ADVANCED_COIN, 53649));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 100, ItemData.ADVANCED_COIN, 11008));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 30, ItemData.ADVANCED_COIN, 3388));
        transactions.add(new Transaction(IconKey.REGULAR_STEP_TRANSACTION, ItemData.REGULAR_STEP, 10, ItemData.ADVANCED_COIN, 1188));

        // 三塔
        transactions.add(new Transaction(IconKey.ADVANCED_STEP, ItemData.ADVANCED_STEP, 1, ItemData.ADVANCED_COIN, 298));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 100000, ItemData.ADVANCED_COIN, 22994292));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 50000, ItemData.ADVANCED_COIN, 11751469));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 10000, ItemData.ADVANCED_COIN, 2402284));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 5000, ItemData.ADVANCED_COIN, 1227712));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 1000, ItemData.ADVANCED_COIN, 250974));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 500, ItemData.ADVANCED_COIN, 128263));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 100, ItemData.ADVANCED_COIN, 26220));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 30, ItemData.ADVANCED_COIN, 8040));
        transactions.add(new Transaction(IconKey.ADVANCED_STEP_TRANSACTION, ItemData.ADVANCED_STEP, 10, ItemData.ADVANCED_COIN, 2680));
    }
}
