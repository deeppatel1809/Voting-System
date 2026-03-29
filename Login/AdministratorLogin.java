package Login;
import Administrator.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AdministratorLogin extends Login
{
    public static JTextField adminUsername;
    
    public AdministratorLogin()
    {
        JLabel adminUsernameLabel = new JLabel("Admin ID");
        adminUsernameLabel.setBounds(100,100, 120, 50);
        adminUsernameLabel.setFont(new Font(null, Font.BOLD, 26));
        loginpanel.add(adminUsernameLabel);

        adminUsername = new JTextField();
        adminUsername.setBounds(250, 100, 300,50);
        adminUsername.setFont(new Font(null, Font.PLAIN, 26));
        loginpanel.add(adminUsername);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==submit)
        {
            AdminLL ad = new AdminLL();
            if(adminUsername.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(null,"Please enter Admin ID",null,JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            if(String.valueOf(password.getPassword()).equals(""))
            {
                JOptionPane.showMessageDialog(null,"Please enter Password",null,JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            if(ad.search(adminUsername.getText(),String.valueOf(password.getPassword())))
            {
                JOptionPane.showMessageDialog(null,"Login successfull",null,JOptionPane.INFORMATION_MESSAGE);
                login.dispose();
                new Administrator();
            }
            else
            {
                JOptionPane.showMessageDialog(null,"Invalid Admin ID or Password",null,JOptionPane.INFORMATION_MESSAGE);
                adminUsername.setText(null);
                password.setText(null);
            }
        }
        else if(e.getSource()==back)
        {
            login.dispose();
        }
        if (showPassword.isSelected())
        {
            password.setEchoChar((char)0);   
        }
        else
        {
            password.setEchoChar('*');
        }
    }
}