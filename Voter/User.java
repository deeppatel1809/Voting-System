package Voter;
import Main.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class User implements ActionListener
{
    JFrame addUser;
    JPanel addUserpanel;
    JTextField voterId;
    JPasswordField password;
    JTextField voterName;
    JTextField address;
    JTextField mno;
    JButton add;
    JButton back;

    public User()
    {
        addUser = new JFrame("New User");
        addUser.setBounds(300,50, 940, 700);
        addUser.getContentPane().setBackground(Color.DARK_GRAY);
        addUser.setLayout(null);
        addUser.setResizable(false);
        addUser.setVisible(true);

        addUserpanel = new JPanel();
        addUserpanel.setBounds(100, 30, 740,600);
        addUserpanel.setBackground(Color.LIGHT_GRAY);
        addUserpanel.setLayout(null);
        addUser.add(addUserpanel);

        JLabel addUserLabel = new JLabel("Sign up");
        addUserLabel.setBounds(320,20, 200, 50);
        addUserLabel.setFont(new Font(null, Font.BOLD, 28));
        addUserpanel.add(addUserLabel);

        JLabel voterIdLabel = new JLabel("Voter ID");
        voterIdLabel.setBounds(50,90, 200, 50);
        voterIdLabel.setFont(new Font(null, Font.BOLD, 22));
        addUserpanel.add(voterIdLabel);

        voterId = new JTextField();
        voterId.setBounds(250, 90, 300,50);
        voterId.setFont(new Font(null, Font.PLAIN, 26));
        addUserpanel.add(voterId);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(50,170, 200, 50);
        passwordLabel.setFont(new Font(null, Font.BOLD, 22));
        addUserpanel.add(passwordLabel);

        password = new JPasswordField();
        password.setBounds(250, 170, 300,50);
        password.setFont(new Font(null, Font.PLAIN, 26));
        addUserpanel.add(password);

        JLabel voterNameLabel = new JLabel("Name");
        voterNameLabel.setBounds(50,250, 200, 50);
        voterNameLabel.setFont(new Font(null, Font.BOLD, 22));
        addUserpanel.add(voterNameLabel);

        voterName = new JTextField();
        voterName.setBounds(250, 250, 300,50);
        voterName.setFont(new Font(null, Font.PLAIN, 26));
        addUserpanel.add(voterName);

        JLabel addressLabel = new JLabel("Address");
        addressLabel.setBounds(50,330, 200, 50);
        addressLabel.setFont(new Font(null, Font.BOLD, 22));
        addUserpanel.add(addressLabel);

        address = new JTextField();
        address.setBounds(250, 330, 300,50);
        address.setFont(new Font(null, Font.PLAIN, 26));
        addUserpanel.add(address);

        JLabel mnoLabel = new JLabel("Mobile no.");
        mnoLabel.setBounds(50,410, 200, 50);
        mnoLabel.setFont(new Font(null, Font.BOLD, 22));
        addUserpanel.add(mnoLabel);

        mno = new JTextField();
        mno.setBounds(250, 410, 200, 50);
        mno.setFont(new Font(null, Font.PLAIN, 26));
        addUserpanel.add(mno);

        add = new JButton("Add");
        add.setBounds(240, 520, 100, 50);
        add.setBackground(Color.GRAY);
        add.setFont(new Font(null, Font.BOLD, 18));
        add.setFocusable(false);
        add.addActionListener(this);
        addUserpanel.add(add);

        back = new JButton("Back");
        back.setBounds(390, 520, 100, 50);
        back.setBackground(Color.GRAY);
        back.setFont(new Font(null, Font.BOLD, 18));
        back.setFocusable(false);
        back.addActionListener(this);
        addUserpanel.add(back);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==add)
        {

            if(voterId.getText().isEmpty()||voterName.getText().isEmpty()||address.getText().isEmpty()||mno.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(null,"Please enter all details",null,JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            try
            {
                Integer.parseInt(voterId.getText());
                try
                {
                    Long.parseLong(mno.getText());
                    String sql = "select check_mno(?)";
                    PreparedStatement pst = Main.getConnection().prepareStatement(sql);
                    pst.setLong(1, Long.parseLong(mno.getText()));
                    ResultSet rs = pst.executeQuery();
                    rs.next();
                    if(!rs.getBoolean(1))
                    {
                        JOptionPane.showMessageDialog(null,"Please enter valid mobile number",null,JOptionPane.INFORMATION_MESSAGE);
                        mno.setText(null);
                        return;
                    }
                    String sql1 = "select check_duplicate_mno(?)";
                    PreparedStatement pst1 = Main.getConnection().prepareStatement(sql1);
                    pst1.setLong(1, Long.parseLong(mno.getText()));
                    ResultSet rs1 = pst1.executeQuery();
                    rs1.next();
                    if(rs1.getBoolean(1))
                    {
                        JOptionPane.showMessageDialog(null,"Duplicate Mobile number found",null,JOptionPane.INFORMATION_MESSAGE);
                        mno.setText(null);
                        return;
                    }
                    String sql2 = "insert into voter_Details (voterId,password,name,address,mno) values (?,?,?,?,?)";
                    PreparedStatement pst2 = Main.getConnection().prepareStatement(sql2);
                    pst2.setInt(1, Integer.parseInt(voterId.getText()));
                    pst2.setString(2, String.valueOf(password.getPassword()));
                    pst2.setString(3, voterName.getText());
                    pst2.setString(4, address.getText());
                    pst2.setLong(5, Long.parseLong(mno.getText()));
                    int r = pst2.executeUpdate();
                    if(r==1)
                    {
                        JOptionPane.showMessageDialog(null,"Details added successfully",null,JOptionPane.INFORMATION_MESSAGE);
                        addUser.dispose();
                    }
                }
                catch (NumberFormatException e1)
                {
                    JOptionPane.showMessageDialog(null,"Please enter valid mobile number",null,JOptionPane.INFORMATION_MESSAGE);
                    mno.setText(null);
                }
            }
            catch (NumberFormatException e1)
            {
                JOptionPane.showMessageDialog(null,"Please enter Voter ID in number formate",null,JOptionPane.INFORMATION_MESSAGE);
                voterId.setText(null);
            }
            catch (SQLIntegrityConstraintViolationException e1)
            {
                JOptionPane.showMessageDialog(null,"Duplicate Voter ID found",null,JOptionPane.INFORMATION_MESSAGE);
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
            addUser.dispose();
        }
    }
}