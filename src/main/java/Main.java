import net.rroyo.jutils.utils.gui.CustomFonts;
import net.rroyo.sportmontessori.view.SportsMontessori;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        CustomFonts.addFont("Title", new Font("Arial", Font.BOLD, 25), 25);

        SwingUtilities.invokeLater(() -> {
            SportsMontessori vista = new SportsMontessori();
            vista.setVisible(true);
        });
    }

}
