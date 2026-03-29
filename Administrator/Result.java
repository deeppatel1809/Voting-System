package Administrator;
import Main.Main;

import java.sql.*;
import java.util.*;
import javax.swing.*;

class Party
{
    String name;
    int votes;

    public Party(String name, int votes)
    {
        this.name = name;
        this.votes = votes;
    }

    public String getName()
    {
        return name;
    }
    
    public int getVotes()
    {
        return votes;
    }

}

class Result
{
    PriorityQueue <Party> results = new PriorityQueue<>(Comparator.comparing(Party::getVotes).reversed());
    
    Result()
    {
        try
        {
            String sql = "call get_total_votes(?,?)";
            CallableStatement cst = Main.getConnection().prepareCall(sql);

            cst.setString(1, "BJP");
            cst.executeQuery();
            Party p1 = new Party("BJP", cst.getInt(2));
            results.add(p1);

            cst.setString(1, "CON");
            cst.executeQuery();
            Party p2 = new Party("CON", cst.getInt(2));
            results.add(p2);

            cst.setString(1, "AAP");
            cst.executeQuery();
            Party p3 = new Party("AAP", cst.getInt(2));
            results.add(p3);

            cst.setString(1, "OTHER");
            cst.executeQuery();
            Party p4 = new Party("OTHER", cst.getInt(2));
            results.add(p4);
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
}