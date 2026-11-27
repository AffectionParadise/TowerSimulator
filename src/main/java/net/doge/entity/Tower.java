package net.doge.entity;

import lombok.Data;
import net.doge.constant.IconKey;
import net.doge.data.storage.BackpackStorage;
import net.doge.ui.widget.color.GColor;

@Data
public class Tower {
    // 名称
    private String name;
    // 标题
    private String title;
    // 图标 key
    private IconKey iconKey;
    // 步数物品
    private Item stepItem;
    // 每步消耗
    private int stepCost;
    // 物品生成器
    private Sampler<Item> itemSampler;
    // 事件生成器
    private Sampler<Event> eventSampler;
    // 是否可购买步数物品
    private boolean purchasable;
    // 是否可见
    private boolean visible;
    // 是否可选择
    private boolean optional;
    // 描述
    private String desc;
    // 背包数据
    private BackpackStorage backpackStorage = new BackpackStorage();
    // 行数
    public final int r = 8;
    // 列数
    public final int c = 16;
    // 格子
    public final TowerBlock[][] blocks = new TowerBlock[r][c];
    // 坐标
    public int x;
    public int y;
    // 最小障碍数量
    public int minObstacles;
    // 最大障碍数量
    public int maxObstacles;
    // 强调颜色
    private GColor highlightColor;
    // 浅颜色
    private GColor brightColor;

    public Tower(String name, String title, IconKey iconKey, Item stepItem, int stepCost, float minObsRatio, float maxObsRatio, Sampler<Item> itemSampler,
                 boolean purchasable, boolean visible, boolean optional, GColor highlightColor, GColor brightColor) {
        this.name = name;
        this.title = title;
        this.iconKey = iconKey;
        this.stepItem = stepItem;
        this.stepCost = stepCost;
        this.minObstacles = (int) (r * c * minObsRatio);
        this.maxObstacles = (int) (r * c * maxObsRatio);
        this.itemSampler = itemSampler;
        this.purchasable = purchasable;
        this.visible = visible;
        this.optional = optional;
        this.highlightColor = highlightColor;
        this.brightColor = brightColor;
    }

    public boolean isEmpty() {
        return blocks[0][0] == null || blocks[r - 1][c - 1].isMe();
    }

    // 判断是否可以触发事件
    public boolean isTriggerable() {
        return eventSampler != null;
    }
}
