package powerguard;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("POWER GUARD - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(4, 2, 10, 10));

        JLabel title = new JLabel("POWER GUARD LOGIN");
        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");

        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();

        JButton login = new JButton("Login");

        add(title);
        add(new JLabel(""));
        add(userLabel);
        add(username);
        add(passLabel);
        add(password);
        add(new JLabel(""));
        add(login);

        login.addActionListener(e -> {

            String user = username.getText();
            String pass = new String(password.getPassword());

            if (user.equals("admin") && pass.equals("1234")) {

                JOptionPane.showMessageDialog(this,
                        "Login Successful!");

                User currentUser = new User(user);

                new DashboardFrame(currentUser);

                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password!");

            }
        });

        setVisible(true);
    }
}