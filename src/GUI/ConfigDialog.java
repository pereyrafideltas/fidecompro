package GUI;

import base.AppConfig;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class ConfigDialog extends JDialog {

    private final JTextField dir = new JTextField(30);
    private final JButton browse = new JButton("Seleccionar...");
    private final JButton ok = new JButton("Guardar");

    public ConfigDialog(Frame owner){
        super(owner,"Configuración",true);
        build();
        pack();
        setLocationRelativeTo(owner);
    }

    private void build(){
        dir.setText(AppConfig.dir());

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5,5,5,5);

        c.gridx=0; c.gridy=0; c.anchor=GridBagConstraints.LINE_END;
        p.add(new JLabel("Carpeta CSV:"),c);

        c.gridx=1; c.gridy=0; c.anchor=GridBagConstraints.LINE_START;
        p.add(dir,c);

        c.gridx=2; c.gridy=0;
        p.add(browse,c);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(ok);

        add(p,BorderLayout.CENTER);
        add(south,BorderLayout.SOUTH);

        browse.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            if(fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION){
                File f = fc.getSelectedFile();
                dir.setText(f.getAbsolutePath());
            }
        });

        ok.addActionListener(e -> {
            AppConfig.dir(dir.getText().trim());
            JOptionPane.showMessageDialog(this,"Guardado");
            dispose();
        });
    }
}
