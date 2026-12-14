import net.rroyo.sportmontessori.events.EventHandler;
import net.rroyo.sportmontessori.events.EventReservas;
import net.rroyo.sportmontessori.events.EventSocios;
import net.rroyo.sportmontessori.view.SportsMontessori;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        EventHandler.registerEventType(EventSocios.class);
        EventHandler.registerEventType(EventReservas.class);

        SwingUtilities.invokeLater(() -> {
            SportsMontessori vista = new SportsMontessori();
            vista.setVisible(true);
        });

    }

}
