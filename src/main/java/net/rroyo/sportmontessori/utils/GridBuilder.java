package net.rroyo.sportmontessori.utils;

import javax.swing.*;
import java.awt.*;

public class GridBuilder {

    private final JPanel panel;
    private final GridBagConstraints c;

    public GridBuilder(JPanel panel, int weightx, int weighty) {
        panel.setLayout(new GridBagLayout());
        this.panel = panel;
        this.c = new GridBagConstraints();
        this.c.weightx = weightx;
        this.c.weighty = weighty;
    }

    public void add(Component component, int x, int y) {
        add(component, x, y, 1, 1);
    }

    public void add(Component component, int x, int y, int width, int height) {
        c.gridx = x;
        c.gridy = y;
        c.gridwidth = width;
        c.gridheight = height;
        panel.add(component, c);
        restartConstraints();
    }

    public void restartConstraints() {
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 1;
        c.gridheight = 1;
    }

    public GridBagConstraints getConstraints() {
        return c;
    }
}
