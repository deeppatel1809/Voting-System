package Login;
import Voter.*;
import Main.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class VoterLogin extends Login
{
    public static JTextField voterId;
    JButton newUser;
    
    public VoterLogin()
    {
        JLabel voterIdLabel = new JLabel("Voter Id");
        voterIdLabel.setBounds(100,100, 120, 50);
        voterIdLabel.setFont(new Font(null, Font.BOLD, 26));
        voterIdLabel.setVisible(true);
        loginpanel.add(voterIdLabel);

        voterId = new JTextField();
        voterId.setBounds(250, 100, 300,50);
        voterId.setFont(new Font(null, Font.PLAIN, 26));
        voterId.setVisible(true);
        loginpanel.add(voterId);

        newUser = new JButton("New User ?");
        newUser.setBounds(470,10, 120, 30);
        newUser.setBackground(Color.WHITE);
        newUser.setFont(new Font(null, Font.BOLD, 14));
        newUser.setFocusable(false);
        newUser.addActionListener(this);
        loginpanel.add(newUser);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==submit)
        {
            if(voterId.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(null,"Please enter Voter ID",null,JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            if(String.valueOf(password.getPassword()).equals(""))
            {
                JOptionPane.showMessageDialog(null,"Please enter Password",null,JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            try
            {
                String sql = "select password from voter_Details where voterId = ?";
                PreparedStatement pst = Main.getConnection().prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(voterId.getText()));
                ResultSet rs = pst.executeQuery();
                if(rs.next()&&rs.getString("password").equals(String.valueOf(password.getPassword())))
                {
                    JOptionPane.showMessageDialog(null,"Login successfull",null,JOptionPane.INFORMATION_MESSAGE);
                    login.dispose();
                    new Voter();
                }
                else
                {
                    JOptionPane.showMessageDialog(null,"Invalid Voter ID or Password",null,JOptionPane.INFORMATION_MESSAGE);
                    voterId.setText(null);
                    password.setText(null);
                }
            }
            catch (NumberFormatException e1)
            {
                JOptionPane.showMessageDialog(null,"Please enter Voter ID in number formate",null,JOptionPane.INFORMATION_MESSAGE);
                voterId.setText(null);
            }
            catch (SQLException e1)
            {
                JOptionPane.showMessageDialog(null,"Error",null,JOptionPane.INFORMATION_MESSAGE);
                e1.printStackTrace();
            }
            catch (ClassNotFoundException e1)
            {
                JOptionPane.showMessageDialog(null,"Error",null,JOptionPane.INFORMATION_MESSAGE);
                e1.printStackTrace();
            }
        }
        else if(e.getSource()==back)
        {
            login.dispose();
        }
        else if(e.getSource()==newUser)
        {
            new User();
        }
        if (showPassword.isSelected())
        {
            password.setEchoChar('\u0000');
        }
        else
        {
            password.setEchoChar('*');
        }
    }
}