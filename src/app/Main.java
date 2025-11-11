package app;

import javax.swing.*;
import GUI.LoginFrame;
import base.AppConfig;

public class Main {

    public static void main(String[] args) {

        AppConfig.load();

        try {
            for (UIManager.LookAndFeelInfo i : UIManager.getInstalledLookAndFeels()){
                if ("Nimbus".equals(i.getName())){
                    UIManager.setLookAndFeel(i.getClassName());
                }
            }
        } catch (Exception e) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored){}
        }

        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
