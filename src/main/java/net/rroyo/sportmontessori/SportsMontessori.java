package net.rroyo.sportmontessori;

import net.rroyo.jutils.utils.gui.CustomFonts;

import javax.swing.*;
import java.awt.*;

public class SportsMontessori extends JFrame {

    public SportsMontessori() {
        setSize(600, 600);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(Color.BLACK);
        //titlePanel.setLayout(null);
        {
            JLabel title = new JLabel("SportsMontessori - Roberto Royo");
            title.setPreferredSize(new Dimension(600, 50));
            title.setHorizontalAlignment(JLabel.CENTER);
            title.setVerticalAlignment(JLabel.CENTER);
            title.setForeground(Color.WHITE);
            title.setFont(CustomFonts.getFont("Title"));
            titlePanel.add(title);
        }
        add(titlePanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        {
            JTabbedPane tabbedPane = new JTabbedPane(SwingConstants.TOP);
            tabbedPane.setPreferredSize(new Dimension(600, 500));



            contentPanel.add(tabbedPane);
        }
        add(contentPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}
