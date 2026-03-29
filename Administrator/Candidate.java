package Administrator;
import Main.*;

import java.awt.*;
import java.awt.event.*;
import java.io.*;

import javax.swing.*;
import javax.swing.table.*;
import java.sql.*;
import java.sql.Date;
import java.util.*;

public class Candidate implements ActionListener
{
    JFrame addCandidate;
    JPanel addCandidatepanel;
    JTextField candidateId;
    JTextField candidateName;
    ButtonGroup gender;
    JRadioButton male;
    JRadioButton female;
    JComboBox date;
    JComboBox month;
    JComboBox year;
    JComboBox party;
    JButton add;
    JButton back;

    JFrame removeCandidate;
    JPanel removeCandidatepanel;
    JTextField candidateId1;
    JButton remove;
    JButton back1;

    JFrame seeCandidate;
    JPanel seeCandidatepanel;
    JButton back2;
    
    JFrame result;
    JPanel resultpanel;
    JButton releaseResult;
    JButton fileWrite;
    public static boolean release;
    static boolean writed;
    JButton back3;

    void addCandidate()
    {
        addCandidate = new JFrame("Add Candidate");
        addCandidate.setBounds(300,50, 940, 700);
        addCandidate.getContentPane().setBackground(Color.DARK_GRAY);
        addCandidate.setLayout(null);
        addCandidate.setResizable(false);
        addCandidate.setVisible(true);

        addCandidatepanel = new JPanel();
        addCandidatepanel.setBounds(100, 30, 740,600);
        addCandidatepanel.setBackground(Color.LIGHT_GRAY);
        addCandidatepanel.setLayout(null);
        addCandidate.add(addCandidatepanel);

        JLabel addCandidateLabel = new JLabel("Add Candidate");
        addCandidateLabel.setBounds(270,20, 200, 50);
        addCandidateLabel.setFont(new Font(null, Font.BOLD, 28));
        addCandidatepanel.add(addCandidateLabel);

        JLabel candidateIdLabel = new JLabel("Candidate ID");
        candidateIdLabel.setBounds(50,90, 200, 50);
        candidateIdLabel.setFont(new Font(null, Font.BOLD, 22));
        addCandidatepanel.add(candidateIdLabel);

        candidateId = new JTextField();
        candidateId.setBounds(250, 90, 300,50);
        candidateId.setFont(new Font(null, Font.PLAIN, 26));
        addCandidatepanel.add(candidateId);

        JLabel candidateNameLabel = new JLabel("Candidate Name");
        candidateNameLabel.setBounds(50,170, 200, 50);
        candidateNameLabel.setFont(new Font(null, Font.BOLD, 22));
        addCandidatepanel.add(candidateNameLabel);

        candidateName = new JTextField();
        candidateName.setBounds(250, 170, 300,50);
        candidateName.setFont(new Font(null, Font.PLAIN, 26));
        addCandidatepanel.add(candidateName);

        JLabel genderLabel = new JLabel("Gender");
        genderLabel.setBounds(50,250, 200, 50);
        genderLabel.setFont(new Font(null, Font.BOLD, 22));
        addCandidatepanel.add(genderLabel);

        male = new JRadioButton("Male");
        male.setBounds(250,250, 100, 50);
        male.setFont(new Font(null, Font.BOLD, 18));
        male.setBackground(Color.LIGHT_GRAY);
        male.setSelected(true);
        male.setFocusable(false);
        addCandidatepanel.add(male);

        female = new JRadioButton("Female");
        female.setBounds(400,250, 100, 50);
        female.setFont(new Font(null, Font.BOLD, 18));
        female.setBackground(Color.LIGHT_GRAY);
        female.setFocusable(false);
        addCandidatepanel.add(female);
        
        gender = new ButtonGroup();
        gender.add(male);
        gender.add(female);

        JLabel dobLabel = new JLabel("DOB");
        dobLabel.setBounds(50,330, 200, 50);
        dobLabel.setFont(new Font(null, Font.BOLD, 22));
        addCandidatepanel.add(dobLabel);
        
        String years[] = new String[125];
        years[0] = "--Year--";
        for (int i = 1; i <= 124; i++)
        {
            years[i] = i+1899+"";
        }
        year = new JComboBox<>(years);
        year.setBounds(250,330, 100, 50);
        year.setFocusable(false);
        year.addActionListener(this);
        addCandidatepanel.add(year);
        
        String months[] = {"--Month--","January","Febuary","March","April","May","June","July","August","September","October","November","December"};
        month = new JComboBox<>(months);
        month.setBounds(375,330, 100, 50);
        month.setFocusable(false);
        month.addActionListener(this);
        addCandidatepanel.add(month);

        String dates[] = new String[32];
        dates[0] = "--Date--";
        for (int i = 1; i <= 31; i++)
        {
            dates[i] = ""+i;
        }
        date = new JComboBox<>(dates);
        date.setBounds(500,330, 100, 50);
        date.setFocusable(false);
        addCandidatepanel.add(date);

        JLabel partyLabel = new JLabel("Party");
        partyLabel.setBounds(50,410, 200, 50);
        partyLabel.setFont(new Font(null, Font.BOLD, 22));
        addCandidatepanel.add(partyLabel);

        String parties[] = {"--Party--","BJP","CON","AAP","OTHER"};
        party = new JComboBox<>(parties);
        party.setBounds(250,410, 200, 50);
        party.setFocusable(false);
        addCandidatepanel.add(party);

        add = new JButton("Add");
        add.setBounds(240, 520, 100, 50);
        add.setBackground(Color.GRAY);
        add.setFont(new Font(null, Font.BOLD, 18));
        add.setFocusable(false);
        add.addActionListener(this);
        addCandidatepanel.add(add);

        back = new JButton("Back");
        back.setBounds(390, 520, 100, 50);
        back.setBackground(Color.GRAY);
        back.setFont(new Font(null, Font.BOLD, 18));
        back.setFocusable(false);
        back.addActionListener(this);
        addCandidatepanel.add(back);
    }

    void removeCandidate()
    {
        removeCandidate = new JFrame("Remove Candidate");
        removeCandidate.setBounds(300,50, 940, 700);
        removeCandidate.getContentPane().setBackground(Color.DARK_GRAY);
        removeCandidate.setLayout(null);
        removeCandidate.setResizable(false);
        removeCandidate.setVisible(true);

        removeCandidatepanel = new JPanel();
        removeCandidatepanel.setBounds(100, 30, 740,600);
        removeCandidatepanel.setBackground(Color.LIGHT_GRAY);
        removeCandidatepanel.setLayout(null);
        removeCandidate.add(removeCandidatepanel);

        JLabel removeCandidateLabel = new JLabel("Remove Candidate");
        removeCandidateLabel.setBounds(270,20, 300, 50);
        removeCandidateLabel.setFont(new Font(null, Font.BOLD, 28));
        removeCandidatepanel.add(removeCandidateLabel);

        JLabel candidateIdLabel = new JLabel("Candidate ID");
        candidateIdLabel.setBounds(50,90, 200, 50);
        candidateIdLabel.setFont(new Font(null, Font.BOLD, 22));
        removeCandidatepanel.add(candidateIdLabel);

        candidateId1 = new JTextField();
        candidateId1.setBounds(250, 90, 300,50);
        candidateId1.setFont(new Font(null, Font.PLAIN, 26));
        removeCandidatepanel.add(candidateId1);

        remove = new JButton("Remove");
        remove.setBounds(200, 520, 150, 50);
        remove.setBackground(Color.GRAY);
        remove.setFont(new Font(null, Font.BOLD, 18));
        remove.setFocusable(false);
        remove.addActionListener(this);
        removeCandidatepanel.add(remove);

        back1 = new JButton("Back");
        back1.setBounds(390, 520, 150, 50);
        back1.setBackground(Color.GRAY);
        back1.setFont(new Font(null, Font.BOLD, 18));
        back1.setFocusable(false);
        back1.addActionListener(this);
        removeCandidatepanel.add(back1);
    }

    public void seeCandidate()
    {
        seeCandidate = new JFrame("See Candidate");
        seeCandidate.setBounds(300,50, 940, 700);
        seeCandidate.getContentPane().setBackground(Color.DARK_GRAY);
        seeCandidate.setResizable(false);
        seeCandidate.setVisible(true);

        seeCandidatepanel = new JPanel();
        seeCandidatepanel.setBounds(170, 120, 600,100);
        seeCandidatepanel.setBackground(Color.LIGHT_GRAY);
        seeCandidatepanel.setLayout(null);
        seeCandidatepanel.setVisible(true);
        seeCandidate.add(seeCandidatepanel);

        back2 = new JButton("Back");
        back2.setBounds(420, 25, 100, 50);
        back2.setBackground(Color.GRAY);
        back2.setFont(new Font(null, Font.BOLD, 18));
        back2.setFocusable(false);
        back2.addActionListener(this);
        seeCandidatepanel.add(back2);
        
        try
        {
            String sql = "Select * from candidate_details";
            Statement st = Main.getConnection().createStatement();
            ResultSet rs = st.executeQuery(sql);
            boolean flag = false;
            
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            Vector<String> columnNames = new Vector<>();
            Vector<Vector<Object>> data = new Vector<>();
            
            columnNames.add("Candidate ID");
            columnNames.add("Candidate Name");
            columnNames.add("Gender");
            columnNames.add("DOB");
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
            
            JTable seeCandidateTable = new JTable(new DefaultTableModel(data, columnNames));
            seeCandidateTable.setRowHeight(36);
            seeCandidateTable.setEnabled(false);
            seeCandidateTable.getTableHeader().setReorderingAllowed(false);
            for (int i = 0; i < columnCount; i++)
            {
                seeCandidateTable.getColumnModel().getColumn(i).setResizable(false);
            }
            seeCandidateTable.getColumnModel().getColumn(0).setPreferredWidth(100);
            seeCandidateTable.getColumnModel().getColumn(1).setPreferredWidth(400);
            seeCandidateTable.getColumnModel().getColumn(2).setPreferredWidth(100);
            seeCandidateTable.getColumnModel().getColumn(3).setPreferredWidth(100);
            seeCandidateTable.getColumnModel().getColumn(4).setPreferredWidth(100);
            seeCandidateTable.setFont(new Font(null, Font.PLAIN, 22));
            
            JScrollPane jsp = new JScrollPane(seeCandidateTable);
            jsp.setPreferredSize(new Dimension(940,560));
            seeCandidate.add(jsp,BorderLayout.PAGE_START);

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
    public void result(Thread t)
    {
        Result r = new Result();
        int i = 1;
        int j = 110;
        int a = 0;
        int b = 0;
        int c = 0;
        int o = 0;
        int size = r.results.size();
        while(i<=size)
        {
            Party p = r.results.poll();
            switch(p.name)
            {
                case "BJP":
                b = j;
                break;
                case "CON":
                c = j;
                break;
                case "AAP":
                a = j;
                break;
                case "OTHER":
                o = j;
                break;
            }
            i++;
            j = j + 50;
        }

        result = new JFrame("Results");
        result.setBounds(300,50, 940, 700);
        result.getContentPane().setBackground(Color.DARK_GRAY);
        result.setResizable(false);
        result.setLayout(null);
        result.setVisible(true);

        
        resultpanel = new JPanel();
        resultpanel.setBounds(150, 100, 640,500);
        resultpanel.setBackground(Color.LIGHT_GRAY);
        resultpanel.setLayout(null);
        resultpanel.setVisible(true);
        result.add(resultpanel);

        JLabel resultLabel = new JLabel("Results");
        resultLabel.setBounds(265,10, 200, 50);
        resultLabel.setFont(new Font(null, Font.BOLD, 30));
        resultpanel.add(resultLabel);

        JLabel positionLabel = new JLabel("Position");
        positionLabel.setBounds(110,60, 200, 50);
        positionLabel.setFont(new Font(null, Font.BOLD, 30));
        resultpanel.add(positionLabel);

        JLabel label1 = new JLabel("1");
        label1.setBounds(170,110, 200, 50);
        label1.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(label1);
        
        JLabel label2 = new JLabel("2");
        label2.setBounds(170,160, 200, 50);
        label2.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(label2);

        JLabel label3 = new JLabel("3");
        label3.setBounds(170,210, 200, 50);
        label3.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(label3);

        JLabel label4 = new JLabel("4");
        label4.setBounds(170,260, 200, 50);
        label4.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(label4);

        JLabel partyLabel = new JLabel("Party");
        partyLabel.setBounds(275,60, 200, 50);
        partyLabel.setFont(new Font(null, Font.BOLD, 30));
        resultpanel.add(partyLabel);

        JLabel bjpLabel = new JLabel("BJP");
        bjpLabel.setBounds(290,b, 200, 50);
        bjpLabel.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(bjpLabel);
        
        JLabel conLabel = new JLabel("CON");
        conLabel.setBounds(290,c, 200, 50);
        conLabel.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(conLabel);

        JLabel aapLabel = new JLabel("AAP");
        aapLabel.setBounds(290,a, 200, 50);
        aapLabel.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(aapLabel);

        JLabel otherLabel = new JLabel("OTHER");
        otherLabel.setBounds(275,o, 200, 50);
        otherLabel.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(otherLabel);

        JLabel votesLabel = new JLabel("Votes");
        votesLabel.setBounds(400,60, 200, 50);
        votesLabel.setFont(new Font(null, Font.BOLD, 30));
        resultpanel.add(votesLabel);

        JLabel bjpVotesLabel = new JLabel();
        bjpVotesLabel.setBounds(425,b, 200, 50);
        bjpVotesLabel.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(bjpVotesLabel);
        
        JLabel conVotesLabel = new JLabel();
        conVotesLabel.setBounds(425,c, 200, 50);
        conVotesLabel.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(conVotesLabel);

        JLabel aapVotesLabel = new JLabel();
        aapVotesLabel.setBounds(425,a, 200, 50);
        aapVotesLabel.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(aapVotesLabel);

        JLabel otherVotesLabel = new JLabel();
        otherVotesLabel.setBounds(425,o, 200, 50);
        otherVotesLabel.setFont(new Font(null, Font.BOLD, 20));
        resultpanel.add(otherVotesLabel);

        JLabel winnerLabel = new JLabel("Winner   : ");
        winnerLabel.setBounds(190,330, 200, 50);
        winnerLabel.setFont(new Font(null, Font.BOLD, 30));
        resultpanel.add(winnerLabel);

        JLabel winnerPartyLabel = new JLabel();
        winnerPartyLabel.setBounds(370,330, 200, 50);
        winnerPartyLabel.setFont(new Font(null, Font.BOLD, 30));
        resultpanel.add(winnerPartyLabel);

        try
        {
            String sql = "call get_total_votes(?,?)";
            CallableStatement cst = Main.getConnection().prepareCall(sql);

            cst.setString(1, "BJP");
            cst.executeQuery();
            bjpVotesLabel.setText(Integer.toString(cst.getInt(2)));

            cst.setString(1, "CON");
            cst.executeQuery();
            conVotesLabel.setText(Integer.toString(cst.getInt(2)));

            cst.setString(1, "AAP");
            cst.executeQuery();
            aapVotesLabel.setText(Integer.toString(cst.getInt(2)));

            cst.setString(1, "OTHER");
            cst.executeQuery();
            otherVotesLabel.setText(Integer.toString(cst.getInt(2)));

            String sql1 = "call get_winner(?,?)";
            CallableStatement cst1 = Main.getConnection().prepareCall(sql1);
            cst1.executeQuery();
            winnerPartyLabel.setText(cst1.getString(1));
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

        if(t.getName().equals("Administrator"))
        {
            releaseResult = new JButton("Release Result");
            releaseResult.setBounds(30, 430, 200, 50);
            releaseResult.setBackground(Color.GRAY);
            releaseResult.setFont(new Font(null, Font.BOLD, 18));
            releaseResult.setFocusable(false);
            releaseResult.addActionListener(this);
            resultpanel.add(releaseResult);

            fileWrite = new JButton("Write to File");
            fileWrite.setBounds(410, 430, 200, 50);
            fileWrite.setBackground(Color.GRAY);
            fileWrite.setFont(new Font(null, Font.BOLD, 18));
            fileWrite.setFocusable(false);
            fileWrite.addActionListener(this);
            resultpanel.add(fileWrite);
        }
    
        back3 = new JButton("Back");
        back3.setBounds(270, 430, 100, 50);
        back3.setBackground(Color.GRAY);
        back3.setFont(new Font(null, Font.BOLD, 18));
        back3.setFocusable(false);
        back3.addActionListener(this);
        resultpanel.add(back3);

    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==add)
        {
            String s = candidateId.getText();
            String s1 = candidateName.getText();
            if(s.isEmpty()||s1.isEmpty()||date.getSelectedIndex()==0||month.getSelectedIndex()==0||year.getSelectedIndex()==0||party.getSelectedIndex()==0)
            {
                JOptionPane.showMessageDialog(null,"Please enter Candidate details",null,JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            try
            {
                Integer.parseInt(candidateId.getText());
                String dob = year.getSelectedItem()+"-"+month.getSelectedIndex()+"-"+date.getSelectedIndex();
                String sql = "select check_date(?)";
                PreparedStatement pst = Main.getConnection().prepareStatement(sql);
                pst.setDate(1, Date.valueOf(dob));
                ResultSet rs = pst.executeQuery();
                rs.next();
                if(!rs.getBoolean(1))
                {
                    JOptionPane.showMessageDialog(null,"Please enter valid date of birth",null,JOptionPane.INFORMATION_MESSAGE);
                    date.setSelectedIndex(0);
                    month.setSelectedIndex(0);
                    year.setSelectedIndex(0);
                    return;
                }
                String sql1 = "insert into candidate_details (candidateId,name,gender,dob,party) values (?,?,?,?,?)";
                PreparedStatement pst1 = Main.getConnection().prepareStatement(sql1);
                pst1.setInt(1, Integer.parseInt(candidateId.getText()));
                pst1.setString(2, candidateName.getText());
                if(male.isSelected())
                {
                    pst1.setString(3,"Male");
                }
                else if(female.isSelected())
                {
                    pst1.setString(3,"Female");
                }
                pst1.setDate(4, Date.valueOf(dob));
                pst1.setString(5, party.getSelectedItem().toString());
                int r = pst1.executeUpdate();
                if(r==1)
                {
                    JOptionPane.showMessageDialog(null,"Candidate added successfully",null,JOptionPane.INFORMATION_MESSAGE);
                    addCandidate.dispose();
                }
            }
            catch (NumberFormatException e1)
            {
                JOptionPane.showMessageDialog(null,"Please enter Candidate ID in number formate",null,JOptionPane.INFORMATION_MESSAGE);
                candidateId.setText(null);
            }
            catch (SQLIntegrityConstraintViolationException e1)
            {
                JOptionPane.showMessageDialog(null,"Duplicate Candidate ID found",null,JOptionPane.INFORMATION_MESSAGE);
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
        else if(e.getSource()==remove)
        {
            String s = candidateId1.getText();
            if(s.isEmpty())
            {
                JOptionPane.showMessageDialog(null,"Please enter Candidate ID",null,JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            try
            {
                Integer.parseInt(candidateId1.getText());
                String sql = "delete from candidate_details where candidateId = ?";
                PreparedStatement pst = Main.getConnection().prepareStatement(sql);
                pst.setInt(1, Integer.parseInt(candidateId1.getText()));
                int r = pst.executeUpdate();
                if(r==1)
                {
                    JOptionPane.showMessageDialog(null,"Candidate deleted successfully",null,JOptionPane.INFORMATION_MESSAGE);
                    removeCandidate.dispose();
                }
                else
                {
                    JOptionPane.showMessageDialog(null,"Candidate ID not found",null,JOptionPane.INFORMATION_MESSAGE);
                    candidateId1.setText(null);
                }
            }
            catch (NumberFormatException e1)
            {
                JOptionPane.showMessageDialog(null,"Please enter Candidate ID in number formate",null,JOptionPane.INFORMATION_MESSAGE);
                candidateId1.setText(null);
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
        else if(e.getSource()==releaseResult)
        {
            release = true;
            JOptionPane.showMessageDialog(null,"Results Released",null,JOptionPane.INFORMATION_MESSAGE);
            result.dispose();
        }
        else if(e.getSource()==fileWrite)
        {
            if(!writed)
            {
                try
                {
                    Result r = new Result();
                    int i = 1;
                    File f = new File("Administrator\\Results.txt");
                    FileWriter fw = new FileWriter(f,true);
                    fw.write("Election Details : \n\n");
                    Party p = r.results.peek();
                    fw.write("Winning Party : "+p.name+"     Votes : "+p.votes+"\n\n");
                    while(i<=4)
                    {
                        p = r.results.poll();
                        String sql = "insert into result values (?,?);";
                        PreparedStatement pst = Main.getConnection().prepareStatement(sql);
                        pst.setString(1,p.name);
                        pst.setInt(2, p.votes);
                        pst.executeUpdate();
                        fw.write("Party : "+p.name+"     Votes : "+p.votes+"\n");
                        i++;
                    }
                    String sql1 = "call get_winner(?,?)";
                    CallableStatement cst1 = Main.getConnection().prepareCall(sql1);
                    cst1.executeQuery();
                    fw.close();
                    writed = true;
                }
                catch (IOException e1)
                {
                    JOptionPane.showMessageDialog(null,"Error",null,JOptionPane.INFORMATION_MESSAGE);
                    e1.printStackTrace();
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
            else
            {
                JOptionPane.showMessageDialog(null,"Already Writed",null,JOptionPane.INFORMATION_MESSAGE);
            }
            result.dispose();
        }
        else if(e.getSource()==back)
        {
            addCandidate.dispose();
        }
        else if(e.getSource()==back1)
        {
            removeCandidate.dispose();
        }
        else if(e.getSource()==back2)
        {
            seeCandidate.dispose();
        }
        else if(e.getSource()==back3)
        {
            result.dispose();
        }
    }
}