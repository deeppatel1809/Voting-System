package Administrator;
import Login.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Administrator implements ActionListener
{
    JFrame administrator;
    JPanel administratorpanel;
    JButton signout;
    JButton addCandidate;
    JButton removeCandidate;
    JButton seeCandidate;
    JButton result;

    public Administrator()
    {
        administrator = new JFrame("Administrator");
        administrator.setBounds(300,50, 940, 700);
        administrator.getContentPane().setBackground(Color.DARK_GRAY);
        administrator.setLayout(null);
        administrator.setResizable(false);
        administrator.setVisible(true);

        administratorpanel = new JPanel();
        administratorpanel.setBounds(100, 100, 740,600);
        administratorpanel.setBackground(Color.LIGHT_GRAY);
        administratorpanel.setLayout(null);
        administrator.add(administratorpanel);

        signout = new JButton("Sign out");
        signout.setBounds(620, 20, 100, 50);
        signout.setBackground(Color.GRAY);
        signout.setFont(new Font(null, Font.BOLD, 14));
        signout.setFocusable(false);
        signout.addActionListener(this);
        administratorpanel.add(signout);

        JLabel welcome = new JLabel("Welcome ".concat(AdministratorLogin.adminUsername.getText()));
        welcome.setBounds(50,70, 400, 50);
        welcome.setFont(new Font(null, Font.ITALIC, 26));
        administratorpanel.add(welcome);

        addCandidate = new JButton("Add Candidate");
        addCandidate.setBounds(50, 150, 300, 50);
        addCandidate.setBackground(Color.GRAY);
        addCandidate.setFont(new Font(null, Font.BOLD, 18));
        addCandidate.setFocusable(false);
        addCandidate.addActionListener(this);
        administratorpanel.add(addCandidate);

        removeCandidate = new JButton("Remove Candidate");
        removeCandidate.setBounds(50, 250, 300, 50);
        removeCandidate.setBackground(Color.GRAY);
        removeCandidate.setFont(new Font(null, Font.BOLD, 18));
        removeCandidate.setFocusable(false);
        removeCandidate.addActionListener(this);
        administratorpanel.add(removeCandidate);

        seeCandidate = new JButton("See Candidate");
        seeCandidate.setBounds(50, 350, 300, 50);
        seeCandidate.setBackground(Color.GRAY);
        seeCandidate.setFont(new Font(null, Font.BOLD, 18));
        seeCandidate.setFocusable(false);
        seeCandidate.addActionListener(this);
        administratorpanel.add(seeCandidate);

        result = new JButton("Results");
        result.setBounds(50, 450, 300, 50);
        result.setBackground(Color.GRAY);
        result.setFont(new Font(null, Font.BOLD, 18));
        result.setFocusable(false);
        result.addActionListener(this);
        administratorpanel.add(result);
        
    }
    public void actionPerformed(ActionEvent e)
    {
        Candidate a = new Candidate();
        if(e.getSource()==addCandidate)
        {
            a.addCandidate();
        }
        else if(e.getSource()==removeCandidate)
        {
            a.removeCandidate();
        }
        else if(e.getSource()==seeCandidate)
        {
            a.seeCandidate();
        }
        else if(e.getSource()==result)
        {
            Thread t = new Thread("Administrator");
            a.result(t);
        }
        else if(e.getSource()==signout)
        {
            administrator.dispose();
        }
    }
}