package Administrator;
import Main.*;

import java.sql.*;
import javax.swing.*;

class Admin 
{
    Admin(String adminUsername, String adminpassword)
    {
        this.adminUsername = adminUsername;
        this.adminpassword = adminpassword;
    }
    String adminUsername;
    String adminpassword;
}
public class AdminLL
{
    public AdminLL()
    {
        try
        {
            String sql = "select * from admin_details";
            PreparedStatement pst = Main.getConnection().prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while(rs.next())
            {
               insert(rs.getString(1), rs.getString(2));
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
    class Node
    {
        Admin admin;
        Node next;
        Node(Admin admin)
        {
            this.admin = admin;
        }
    }
    Node first;
    public void insert(String adminUsername, String adminpassword)
    {
        Admin admin = new Admin(adminUsername, adminpassword);
        Node n = new Node(admin);
        if(first==null)
        {
            first = n;
        }
        else
        {
            Node temp = first;
            while(temp.next!=null)
            {
                temp = temp.next;
            }
            temp.next = n;
        }
    }
    public void delete(String adminUsername)
    {
        if(first==null)
        {
            System.out.println("No such Username found");
        }
        else if(first.admin.adminUsername==adminUsername)
        {
            Node temp = first;
            first = first.next;
            temp.next = null;
        }
        else
        {
            Node temp = first;
            while(temp.next!=null)
            {
                if(temp.next.admin.adminUsername==adminUsername)
                {
                    Node temp1 = temp.next;
                    temp.next = temp.next.next;
                    temp1.next = null;
                    return;
                }
                temp = temp.next;
            }
            System.out.println("No such Username found");
        }
    }
    public void display()
    {
        if(first==null)
        {
            System.out.println("No data to display");
        }
        else
        {
            Node temp = first;
            while(temp!=null)
            {
                System.out.println(temp.admin.adminUsername+"\t"+temp.admin.adminpassword);
                temp = temp.next;
            }
        }
    }
    public boolean search(String adminUsername, String adminpassword)
    {
        Node temp = first;
        while(temp!=null)
        {
            if(temp.admin.adminUsername.equals(adminUsername)&&temp.admin.adminpassword.equals(adminpassword))
            {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }
}