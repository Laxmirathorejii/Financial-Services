/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bank.managemnet.system;
  import java.sql.*;

public class Conn {
      
    
    Connection c;
    Statement s;
    
    
    public Conn()
    {
    try
            {
               
               c= DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem","root","root");
               s= c.createStatement();
            }
    catch(Exception e)
    {
        System.out.println(e);
    }
    
        
    }
}
