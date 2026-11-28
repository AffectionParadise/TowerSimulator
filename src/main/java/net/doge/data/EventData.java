package net.doge.data;

import net.doge.entity.Event;
import net.doge.entity.SampleModel;
import net.doge.entity.Sampler;

/**
 * 事件数据
 */
public class EventData {
    // 事件生成器
    public static Sampler<Event> eventSampler = new Sampler<>();
    public static Sampler<Event> event2Sampler = new Sampler<>();

    // 无
    public static final Event NOTHING = new Event();
    // 礼物翻倍
    public static final Event BONUS_TRIGGER = new Event();
    // 中级密藏
    public static final Event REGULAR_TREASURE = new Event(TowerData.REGULAR_TREASURE);
    public static final Event REGULAR_TREASURE_2 = new Event(TowerData.REGULAR_TREASURE_2);
    // 高级密藏
    public static final Event ADVANCED_TREASURE = new Event(TowerData.ADVANCED_TREASURE);
    public static final Event ADVANCED_TREASURE_2 = new Event(TowerData.ADVANCED_TREASURE_2);
    // 超级密藏
    public static final Event DELUXE_TREASURE = new Event(TowerData.DELUXE_TREASURE);
    public static final Event DELUXE_TREASURE_2 = new Event(TowerData.DELUXE_TREASURE_2);
    // 究极密藏
    public static final Event ULTIMATE_TREASURE = new Event(TowerData.ULTIMATE_TREASURE);
    public static final Event ULTIMATE_TREASURE_2 = new Event(TowerData.ULTIMATE_TREASURE_2);
    // 星座密藏
    public static final Event CONSTELLATION_TREASURE = new Event(TowerData.CONSTELLATION_TREASURE);
    // 古堡密藏
    public static final Event CASTLE_TREASURE = new Event(TowerData.CASTLE_TREASURE);
    // 嘉年密藏
    public static final Event CARNIVAL_TREASURE = new Event(TowerData.CARNIVAL_TREASURE);
    // 电玩密藏
    public static final Event PLAY_TREASURE = new Event(TowerData.PLAY_TREASURE);
    // 沧山密藏
    public static final Event WEATHERED_TREASURE = new Event(TowerData.WEATHERED_TREASURE);
    // 奇堡密藏
    public static final Event ODD_TREASURE = new Event(TowerData.ODD_TREASURE);
    // 幻夜密藏
    public static final Event NIGHT_TREASURE = new Event(TowerData.NIGHT_TREASURE);
    // 蘑菇塔
    public static final Event MR_TREASURE = new Event(TowerData.MR_TREASURE);

    static {
        initData();
    }

    private static void initData() {
        eventSampler.addModel(new SampleModel<>(NOTHING, 30000));
        eventSampler.addModel(new SampleModel<>(BONUS_TRIGGER, 40));
        eventSampler.addModel(new SampleModel<>(REGULAR_TREASURE, 15));
        eventSampler.addModel(new SampleModel<>(ADVANCED_TREASURE, 10));
        eventSampler.addModel(new SampleModel<>(DELUXE_TREASURE, 5));
        eventSampler.addModel(new SampleModel<>(ULTIMATE_TREASURE, 1));
        eventSampler.addModel(new SampleModel<>(CONSTELLATION_TREASURE, 20));
        eventSampler.addModel(new SampleModel<>(CASTLE_TREASURE, 20));
        eventSampler.addModel(new SampleModel<>(CARNIVAL_TREASURE, 20));
        eventSampler.addModel(new SampleModel<>(PLAY_TREASURE, 20));
        eventSampler.addModel(new SampleModel<>(WEATHERED_TREASURE, 20));
        eventSampler.addModel(new SampleModel<>(ODD_TREASURE, 20));
        eventSampler.addModel(new SampleModel<>(NIGHT_TREASURE, 20));
        eventSampler.addModel(new SampleModel<>(MR_TREASURE, 20));

        event2Sampler.addModel(new SampleModel<>(NOTHING, 30000));
        event2Sampler.addModel(new SampleModel<>(BONUS_TRIGGER, 40));
        event2Sampler.addModel(new SampleModel<>(REGULAR_TREASURE_2, 15));
        event2Sampler.addModel(new SampleModel<>(ADVANCED_TREASURE_2, 10));
        event2Sampler.addModel(new SampleModel<>(DELUXE_TREASURE_2, 5));
        event2Sampler.addModel(new SampleModel<>(ULTIMATE_TREASURE_2, 1));
        event2Sampler.addModel(new SampleModel<>(CONSTELLATION_TREASURE, 20));
        event2Sampler.addModel(new SampleModel<>(CASTLE_TREASURE, 20));
        event2Sampler.addModel(new SampleModel<>(CARNIVAL_TREASURE, 20));
        event2Sampler.addModel(new SampleModel<>(PLAY_TREASURE, 20));
        event2Sampler.addModel(new SampleModel<>(WEATHERED_TREASURE, 20));
        event2Sampler.addModel(new SampleModel<>(ODD_TREASURE, 20));
        event2Sampler.addModel(new SampleModel<>(NIGHT_TREASURE, 20));
        event2Sampler.addModel(new SampleModel<>(MR_TREASURE, 20));
    }

    // 判断是否无事件
    public static boolean isNothing(Event event) {
        return event == NOTHING;
    }

    // 判断是否是礼物翻倍
    public static boolean isBonusTrigger(Event event) {
        return event == BONUS_TRIGGER;
    }

    // 判断某个事件是否为密藏
    public static boolean isTreasure(Event event) {
        return event == REGULAR_TREASURE
                || event == REGULAR_TREASURE_2
                || event == ADVANCED_TREASURE
                || event == ADVANCED_TREASURE_2
                || event == DELUXE_TREASURE
                || event == DELUXE_TREASURE_2
                || event == ULTIMATE_TREASURE
                || event == ULTIMATE_TREASURE_2
                || event == CONSTELLATION_TREASURE
                || event == CASTLE_TREASURE
                || event == CARNIVAL_TREASURE
                || event == PLAY_TREASURE
                || event == WEATHERED_TREASURE
                || event == ODD_TREASURE
                || event == NIGHT_TREASURE
                || event == MR_TREASURE;
    }
}
