package Voter;
import Administrator.*;
import Login.*;
import Main.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Voter implements ActionListener
{
    JFrame voter;
    JPanel voterpanel;
    JButton signout;
    JButton vote;
    JButton seeCandidate;

    public Voter()
    {
        voter = new JFrame("Voter");
        voter.setBounds(300,50, 940, 700);
        voter.getContentPane().setBackground(Color.DARK_GRAY);
        voter.setLayout(null);
        voter.setResizable(false);
        voter.setVisible(true);

        voterpanel = new JPanel();
        voterpanel.setBounds(100, 100, 740,600);
        voterpanel.setBackground(Color.LIGHT_GRAY);
        voterpanel.setLayout(null);
        voter.add(voterpanel);

        signout = new JButton("Sign out");
        signout.setBounds(620, 20, 100, 50);
        signout.setBackground(Color.GRAY);
        signout.setFont(new Font(null, Font.BOLD, 14));
        signout.setFocusable(false);
        signout.addActionListener(this);
        voterpanel.add(signout);
        try
        {
            String sql = "select name from voter_details where voterId = ?";
            PreparedStatement pst = Main.getConnection().prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(VoterLogin.voterId.getText()));
            ResultSet rs = pst.executeQuery();
            rs.next();
            JLabel welcome = new JLabel("Welcome ".concat(rs.getString(1)));
            welcome.setBounds(50,70, 400, 50);
            welcome.setFont(new Font(null, Font.ITALIC, 26));
            voterpanel.add(welcome);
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

        vote = new JButton("To Vote");
        vote.setBounds(50, 150, 300, 50);
        vote.setBackground(Color.GRAY);
        vote.setFont(new Font(null, Font.BOLD, 18));
        vote.setFocusable(false);
        vote.addActionListener(this);
        voterpanel.add(vote); 

        seeCandidate = new JButton("See Candidate List");
        seeCandidate.setBounds(50, 250, 300, 50);
        seeCandidate.setBackground(Color.GRAY);
        seeCandidate.setFont(new Font(null, Font.BOLD, 18));
        seeCandidate.setFocusable(false);
        seeCandidate.addActionListener(this);
        voterpanel.add(seeCandidate);
    }
    public void actionPerformed(ActionEvent e)
    {
        Candidate a = new Candidate();
        if(e.getSource()==vote)
        {
            try
            {
                String sql = "select voted from voter_details where voterId = ?";
                PreparedStatement pst = Main.getConnection().prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(VoterLogin.voterId.getText()));
                ResultSet rs = pst.executeQuery();
                if(rs.next()&&rs.getString(1).equals("false"))
                {
                    new GetVote();
                }
                else
                {
                    JOptionPane.showMessageDialog(null,"You have already voted",null,JOptionPane.INFORMATION_MESSAGE);
                }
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
        else if(e.getSource()==seeCandidate)
        {
            a.seeCandidate();
        }
        else if(e.getSource()==signout)
        {
            voter.dispose();
        }
    }
}