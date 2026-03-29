package Main;
import Administrator.*;
import Login.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

class MyFrame implements ActionListener
{
    JFrame homepage;
    JPanel homepagepanel;
    JButton admin;
    JButton voter;
    JButton checkResult;
    
    MyFrame()
    {
        homepage = new JFrame("Online Voting System");
        homepage.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        homepage.setBounds(300,50, 940, 700);
        homepage.getContentPane().setBackground(Color.DARK_GRAY);
        homepage.setLayout(null);
        homepage.setResizable(false);

        homepagepanel = new JPanel();
        homepagepanel.setBounds(100, 100, 740,500);
        homepagepanel.setBackground(Color.LIGHT_GRAY);
        homepagepanel.setLayout(null);
        homepage.add(homepagepanel);

        JLabel welcome = new JLabel("Welcome To Online Voting Portal");
        welcome.setBounds(120,40, 500, 50);
        welcome.setFont(new Font(null, Font.ITALIC, 32));
        homepagepanel.add(welcome);

        admin = new JButton("Administrator Login");
        admin.setBounds(220, 150, 250, 50);
        admin.setBackground(Color.GRAY);
        admin.setFont(new Font(null, Font.BOLD, 18));
        admin.setFocusable(false);
        admin.addActionListener(this);
        homepagepanel.add(admin);

        voter = new JButton("Voter Login");
        voter.setBounds(220, 250, 250, 50);
        voter.setBackground(Color.GRAY);
        voter.setFont(new Font(null, Font.BOLD, 18));
        voter.setFocusable(false);
        voter.addActionListener(this);
        homepagepanel.add(voter);

        checkResult = new JButton("Check Result");
        checkResult.setBounds(220, 350, 250, 50);
        checkResult.setBackground(Color.GRAY);
        checkResult.setFont(new Font(null, Font.BOLD, 18));
        checkResult.setFocusable(false);
        checkResult.addActionListener(this);
        homepagepanel.add(checkResult);

        homepage.setVisible(true);

    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==admin)
        {
            new AdministratorLogin();
        }
        else if(e.getSource()==voter)
        {
            new VoterLogin();
        }
        else if(e.getSource()==checkResult)
        {
            if(Candidate.release)
            {
                Thread t = new Thread("Voter");
                new Candidate().result(t);
            }
            else
            {
                JOptionPane.showMessageDialog(null,"Results Not Released Yet",null,JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
}

public class Main
{
    public static Connection getConnection() throws ClassNotFoundException, SQLException
    {
        String dburl = "jdbc:mysql://localhost:3306/voting";
        String dbuser = "root";
        String dbpass = "";
        String driverName = "com.mysql.cj.jdbc.Driver";
        Connection con = DriverManager.getConnection(dburl,dbuser,dbpass);
        Class.forName(driverName);
        return con;
    }
    public static void main(String[] args) throws Exception
    {
        new MyFrame();
    }
}