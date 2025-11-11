package GUI;

import service.AuthService;
import model.User;
import javax.swing.*;
import java.awt.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class LoginFrame extends JFrame {

    private final JTextField user = new JTextField(14);
    private final JPasswordField pass = new JPasswordField(14);

    private final JButton btnLogin = new JButton("Ingresar");
    private final JButton btnConfig = new JButton("Configuración");

    private final AuthService auth = new AuthService();

    public LoginFrame(){
        setTitle("Fidecompro – Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        build();
        pack();
        setLocationRelativeTo(null);
    }

    private void build(){
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5,5,5,5);

        c.gridx=0; c.gridy=0; c.anchor=GridBagConstraints.LINE_END;
        p.add(new JLabel("Usuario:"),c);

        c.gridx=1; c.anchor=GridBagConstraints.LINE_START;
        p.add(user,c);

        c.gridx=0; c.gridy=1; c.anchor=GridBagConstraints.LINE_END;
        p.add(new JLabel("Contraseña:"),c);

        c.gridx=1; c.anchor=GridBagConstraints.LINE_START;
        p.add(pass,c);

        
        // INFO BETA
        c.gridx=0; c.gridy=2; c.anchor=GridBagConstraints.LINE_END;
        p.add(new JLabel("Importante para ingresar:"),c);

        c.gridx=1; c.anchor=GridBagConstraints.LINE_START;
        p.add(new JLabel("Usuario: admin / pass: admin123"),c);
        
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(btnConfig);
        south.add(btnLogin);

        add(p,BorderLayout.CENTER);
        add(south,BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> doLogin());
        btnConfig.addActionListener(e -> new ConfigDialog(this).setVisible(true));

        getRootPane().setDefaultButton(btnLogin);
    }

    private void doLogin(){
        User u = auth.login(user.getText().trim(), new String(pass.getPassword()));
        if(u == null){
            JOptionPane.showMessageDialog(this,"Credenciales inválidas","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        new HomeFrame(u).setVisible(true);
        dispose();
    }
}
