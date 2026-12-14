package net.rroyo.sportmontessori.view;

import net.rroyo.jutils.utils.gui.CustomFonts;
import net.rroyo.sportmontessori.enums.CuotaTypes;
import net.rroyo.sportmontessori.model.Socio;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SportsMontessori extends JFrame {

    public final SociosPanel sociosPanel = new SociosPanel();
    public final ReservasPanel reservasPanel = new ReservasPanel();
    public final GraficaPanel graficaPanel = new GraficaPanel();
    public final OcupacionPanel ocupacionPanel = new OcupacionPanel();

    private final List<Socio> socios = sociosPanel.getSocios();

    public SportsMontessori() {
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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

            tabbedPane.addTab("Socios", sociosPanel);
            tabbedPane.addTab("Actividades y Reservas", reservasPanel);
            tabbedPane.addTab("Gráficas", graficaPanel);
            tabbedPane.addTab("Ocupación", ocupacionPanel);

            contentPanel.add(tabbedPane);
        }
        add(contentPanel, BorderLayout.CENTER);
    }
}
