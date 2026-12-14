package net.rroyo.sportmontessori.utils;

import net.rroyo.jutils.utils.logging.Log;

import javax.swing.*;

public final class LogWindow {

    private LogWindow(){}

    public static void info(String msg) {
        JOptionPane.showMessageDialog(null, msg, "INFO", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void warn(String msg) {
        JOptionPane.showMessageDialog(null, msg, "WARN", JOptionPane.WARNING_MESSAGE);
    }

    public static void error(String msg) {
        JOptionPane.showMessageDialog(null, msg, "ERROR", JOptionPane.ERROR_MESSAGE);
    }

}
