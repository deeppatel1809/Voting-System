package Login;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public abstract class Login implements ActionListener
{
    JFrame login;
    JPanel loginpanel;
    JPasswordField password;
    JCheckBox showPassword;
    JButton submit;
    JButton back;

    public Login()
    {
        login = new JFrame("Login");
        login.setBounds(300,50, 940, 700);
        login.getContentPane().setBackground(Color.DARK_GRAY);
        login.setLayout(null);
        login.setResizable(false);
        login.setVisible(true);

        loginpanel = new JPanel();
        loginpanel.setBounds(170, 120, 600,440);
        loginpanel.setBackground(Color.WHITE);
        loginpanel.setLayout(null);
        login.add(loginpanel);

        JLabel loginLabel = new JLabel("Login");
        loginLabel.setBounds(270,20, 120, 50);
        loginLabel.setFont(new Font(null, Font.BOLD, 32));
        loginpanel.add(loginLabel);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(100,200, 200, 50);
        passwordLabel.setFont(new Font(null, Font.BOLD, 26));
        loginpanel.add(passwordLabel);

        password = new JPasswordField();
        password.setBounds(250, 200, 300,50);
        password.setFont(new Font(null, Font.PLAIN, 26));
        loginpanel.add(password);

        showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(250, 250, 300,50);
        showPassword.setFont(new Font(null, Font.PLAIN, 18));
        showPassword.setBackground(Color.WHITE);
        password.setEchoChar('*');
        showPassword.setFocusable(false);
        showPassword.addActionListener(this);
        loginpanel.add(showPassword);

        submit = new JButton("Submit");
        submit.setBounds(170, 350, 100, 50);
        submit.setBackground(Color.GREEN);
        submit.setFont(new Font(null, Font.BOLD, 18));
        submit.setFocusable(false);
        submit.addActionListener(this);
        loginpanel.add(submit);

        back = new JButton("Back");
        back.setBounds(330, 350, 100, 50);
        back.setBackground(Color.RED);
        back.setFont(new Font(null, Font.BOLD, 18));
        back.setFocusable(false);
        back.addActionListener(this);
        loginpanel.add(back);
    }
}