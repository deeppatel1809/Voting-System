package Voter;
import Login.*;
import Main.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import java.sql.*;
import java.util.*;

class GetVote implements ActionListener
{
    JFrame voteCandidate;
    JPanel voteCandidatepanel;
    JTextField candidateId;
    JButton nota;
    JButton vote;
    JButton back;

    GetVote()
    {
        voteCandidate = new JFrame("Vote Candidate");
        voteCandidate.setBounds(300,50, 940, 700);
        voteCandidate.getContentPane().setBackground(Color.DARK_GRAY);
        voteCandidate.setResizable(false);
        voteCandidate.setVisible(true);

        voteCandidatepanel = new JPanel();
        voteCandidatepanel.setBounds(170, 120, 600,440);
        voteCandidatepanel.setBackground(Color.LIGHT_GRAY);
        voteCandidatepanel.setLayout(null);
        voteCandidatepanel.setVisible(true);
        voteCandidate.add(voteCandidatepanel);

        JLabel candidateIdLabel = new JLabel("Enter Candidate ID to vote");
        candidateIdLabel.setBounds(40,30, 300, 50);
        candidateIdLabel.setFont(new Font(null, Font.BOLD, 22));
        voteCandidatepanel.add(candidateIdLabel);

        candidateId = new JTextField();
        candidateId.setBounds(350, 30, 300,50);
        candidateId.setFont(new Font(null, Font.PLAIN, 26));
        voteCandidatepanel.add(candidateId);

        JLabel notaLabel = new JLabel("To Vote none of the above");
        notaLabel.setBounds(40,120, 300, 50);
        notaLabel.setFont(new Font(null, Font.BOLD, 22));
        voteCandidatepanel.add(notaLabel);

        nota = new JButton("Nota");
        nota.setBounds(350, 120, 100, 50);
        nota.setBackground(Color.GRAY);
        nota.setFont(new Font(null, Font.BOLD, 18));
        nota.setFocusable(false);
        nota.addActionListener(this);
        voteCandidatepanel.add(nota);

        vote = new JButton("Vote");
        vote.setBounds(350, 210, 100, 50);
        vote.setBackground(Color.GRAY);
        vote.setFont(new Font(null, Font.BOLD, 18));
        vote.setFocusable(false);
        vote.addActionListener(this);
        voteCandidatepanel.add(vote);

        back = new JButton("Back");
        back.setBounds(490, 210, 100, 50);
        back.setBackground(Color.GRAY);
        back.setFont(new Font(null, Font.BOLD, 18));
        back.setFocusable(false);
        back.addActionListener(this);
        voteCandidatepanel.add(back);
    
        try
        {
            String sql = "Select candidateId,name,party from candidate_details";
            Statement st = Main.getConnection().createStatement();
            ResultSet rs = st.executeQuery(sql);
            boolean flag = false;
            
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            Vector<String> columnNames = new Vector<>();
            Vector<Vector<Object>> data = new Vector<>();
            
            columnNames.add("Candidate ID");
            columnNames.add("Candidate Name");
            columnNames.add("Party");
            
            while (rs.next())
            {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= columnCount; i++)
                {
                    row.add(rs.getObject(i));
                }
                data.add(row);
                flag = true;
            }
            
            JTable voteCandidateTable = new JTable(new DefaultTableModel(data, columnNames));
            voteCandidateTable.setRowHeight(36);
            voteCandidateTable.setEnabled(false);
            voteCandidateTable.getTableHeader().setReorderingAllowed(false);
            for (int i = 0; i < columnCount; i++)
            {
                voteCandidateTable.getColumnModel().getColumn(i).setResizable(false);
            }
            voteCandidateTable.getColumnModel().getColumn(0).setPreferredWidth(100);
            voteCandidateTable.getColumnModel().getColumn(1).setPreferredWidth(400);
            voteCandidateTable.getColumnModel().getColumn(2).setPreferredWidth(100);
            voteCandidateTable.setFont(new Font(null, Font.PLAIN, 22));

            JScrollPane jsp = new JScrollPane(voteCandidateTable);
            jsp.setPreferredSize(new Dimension(940,380));
            voteCandidate.add(jsp,BorderLayout.PAGE_START);

            if(flag==false)
            {
                JOptionPane.showMessageDialog(null,"No Candidate details found",null,JOptionPane.INFORMATION_MESSAGE);
                
                return;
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
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==vote)
        {
            String s = candidateId.getText();
            if(s.isEmpty())
            {
                JOptionPane.showMessageDialog(null,"Please enter Candidate ID",null,JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            try
            {
                Connection c = Main.getConnection();
                c.setAutoCommit(false);
                Integer.parseInt(candidateId.getText());
                String sql = "call get_votes(?,?)";
                CallableStatement cst = c.prepareCall(sql);
                cst.setInt(1, Integer.parseInt(candidateId.getText()));
                cst.executeQuery();
                if(cst.getObject(2)!=null)
                {
                    int votes = cst.getInt(2);
                    votes = votes + 1;
                    String sql1 = "update vote_details set votes = ? where candidateId = ?";
                    PreparedStatement pst1 = c.prepareStatement(sql1);
                    pst1.setInt(1, votes);
                    pst1.setInt(2, Integer.parseInt(candidateId.getText()));
                    pst1.executeUpdate();
                    String sql2 = "update voter_details set voted = 'true' where voterId = ?";
                    PreparedStatement pst2 = c.prepareStatement(sql2);
                    pst2.setInt(1, Integer.parseInt(VoterLogin.voterId.getText()));
                    pst2.executeUpdate();
                    int a = JOptionPane.showConfirmDialog(null,"Do you want to confirm your vote",null,JOptionPane.YES_NO_OPTION);
                    if(a==0)
                    {
                        c.commit();
                        JOptionPane.showMessageDialog(null,"Voted successfully",null,JOptionPane.INFORMATION_MESSAGE);
                        voteCandidate.dispose();
                    }
                    else
                    {
                        c.rollback();
                        candidateId.setText(null);
                    }
                }
                else
                {
                    JOptionPane.showMessageDialog(null,"Please enter valid Candidate ID which is present" ,null,JOptionPane.INFORMATION_MESSAGE);
                    candidateId.setText(null);
                }
            }
            catch (NumberFormatException e1)
            {
                JOptionPane.showMessageDialog(null,"Please enter Candidate ID in number formate",null,JOptionPane.INFORMATION_MESSAGE);
                candidateId.setText(null);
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
        else if(e.getSource()==nota)
        {
            try
            {
                Connection c = Main.getConnection();
                c.setAutoCommit(false);
                String sql = "update voter_details set voted = 'true' where voterId = ?";
                PreparedStatement pst = c.prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(VoterLogin.voterId.getText()));
                pst.executeUpdate();
                int a = JOptionPane.showConfirmDialog(null,"Do you want to confirm your vote",null,JOptionPane.YES_NO_OPTION);
                if(a==0)
                {
                    c.commit();
                    JOptionPane.showMessageDialog(null,"Voted successfully",null,JOptionPane.INFORMATION_MESSAGE);
                    voteCandidate.dispose();
                }
                else
                {
                    c.rollback();
                    candidateId.setText(null);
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
        else if(e.getSource()==back)
        {
            voteCandidate.dispose();
        }
    }
}