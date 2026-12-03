package net.doge.ui.widget.dialog;

import net.doge.constant.IconKey;
import net.doge.entity.Item;
import net.doge.entity.ItemProbabilityModel;
import net.doge.entity.Sampler;
import net.doge.ui.TowerUI;
import net.doge.ui.widget.dialog.base.GDialog;
import net.doge.ui.widget.label.GLabel;
import net.doge.ui.widget.panel.GPanel;
import net.doge.util.IconUtil;
import net.doge.util.StrUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ItemDetailDialog extends GDialog<ItemProbabilityModel<Item>> {
    private GPanel centerPanel = new GPanel();
    private GPanel itemPanel = new GPanel();
    private GLabel itemLabel = new GLabel();
    private GPanel detailPanel = new GPanel();
    private GPanel tipPanel = new GPanel();
    private GLabel tipLabel = new GLabel();
    private GLabel valueLabel = new GLabel();
    private GLabel giftPointsLabel = new GLabel();
    private GLabel exchangeNumLabel = new GLabel();

    private Item item;

    public ItemDetailDialog(TowerUI ui, Item item) {
        super(ui);
        this.item = item;
        init();
    }

    @Override
    protected DefaultListCellRenderer createCellRenderer() {
        return new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                ItemProbabilityModel<Item> model = (ItemProbabilityModel<Item>) value;
                Item it = model.getItem();
                // 盒子中物品显示概率
                String bottomText = StrUtil.formatPercentage(model.getProbability());
                return createCellPanel(it.getName(), it.getIconKey(), bottomText, isSelected);
            }
        };
    }

    public void init() {
        itemLabel.setText(item.getName());
        itemLabel.setIcon(IconUtil.getIcon(item.getIconKey()));
        itemLabel.setHorizontalTextPosition(SwingConstants.CENTER);
        itemLabel.setVerticalTextPosition(SwingConstants.BOTTOM);

        itemPanel.setLayout(new BorderLayout());
        itemPanel.add(itemLabel, BorderLayout.CENTER);

        int sh = 30;
        if (item.isBox()) {
            Sampler<Item> subItemSampler = item.getSubItemSampler();
            double weightSum = subItemSampler.getWeightSum();
            subItemSampler.getModels().forEach(model -> listModel.addElement(new ItemProbabilityModel<>(model.getItem(), model.getWeight() / weightSum)));
            // 多爆盒子物品
            if (item.isPackedBox()) {
                item.getExtraSubItemSamplers().forEach(sampler -> {
                    double ws = sampler.getWeightSum();
                    sampler.getModels().forEach(model -> {
                        if (!model.isEmpty())
                            listModel.addElement(new ItemProbabilityModel<>(model.getItem(), model.getWeight() / ws));
                    });
                });
                tipLabel.setText("开启该盲盒有机会送出以下礼物，每次有机会获得多个礼物：");
            } else tipLabel.setText("开启该盲盒有机会送出以下礼物：");

            tipPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
            tipPanel.add(tipLabel);

            detailPanel.add(Box.createVerticalGlue());
            detailPanel.add(tipPanel);
            detailPanel.add(Box.createVerticalGlue());
            detailPanel.add(scroller);
            detailPanel.add(Box.createVerticalGlue());
        } else if (item.isPresent()) {
            valueLabel.setText(String.valueOf(item.getValue()));
            valueLabel.setIcon(IconUtil.getIcon(IconKey.ADVANCED_COIN_THUMB));

            giftPointsLabel.setText(String.valueOf(item.getGiftPoints()));
            giftPointsLabel.setIcon(IconUtil.getIcon(IconKey.GIFT_POINTS));

            exchangeNumLabel.setText(String.format("送出可兑换：%d", (int) (item.getGiftPoints() / 7.5)));
            exchangeNumLabel.setIcon(IconUtil.getIcon(IconKey.ADVANCED_COIN_THUMB));
            exchangeNumLabel.setHorizontalTextPosition(SwingConstants.LEFT);

            detailPanel.add(Box.createVerticalGlue());
            detailPanel.add(valueLabel);
            detailPanel.add(Box.createVerticalStrut(sh));
            detailPanel.add(giftPointsLabel);
            detailPanel.add(Box.createVerticalStrut(sh));
            detailPanel.add(exchangeNumLabel);
            detailPanel.add(Box.createVerticalGlue());
        } else if (item.isSkin()) {
            tipLabel.setText(String.valueOf(item.getShowExp()));
            tipLabel.setIcon(IconUtil.getIcon(IconKey.SHOW_EXP_THUMB));

            detailPanel.add(Box.createVerticalGlue());
            detailPanel.add(tipLabel);
            detailPanel.add(Box.createVerticalGlue());
        } else {
            tipLabel.setText("游戏内的一种货币");

            detailPanel.add(Box.createVerticalGlue());
            detailPanel.add(tipLabel);
            detailPanel.add(Box.createVerticalGlue());
        }

        detailPanel.setLayout(new BoxLayout(detailPanel, BoxLayout.Y_AXIS));

        centerPanel.setLayout(new GridLayout(1, 2));
        centerPanel.add(itemPanel);
        centerPanel.add(detailPanel);

        add(centerPanel, BorderLayout.CENTER);

        list.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                ItemProbabilityModel<Item> model = list.getSelectedValue();
                if (model == null || e.getClickCount() != 2) return;
                new ItemDetailDialog(ui, model.getItem());
            }
        });

        setTitle("物品详情");

        setVisible(true);
    }
}
