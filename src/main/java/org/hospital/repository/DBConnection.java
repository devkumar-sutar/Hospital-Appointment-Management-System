package org.hospital.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
public class DBConnection {

	public Connection con;
	  public PreparedStatement ps;
	   public ResultSet rs;
	   public DBConnection()
	   {
		   try {
			   Class.forName("com.mysql.cj.jdbc.Driver");
			   con=DriverManager.getConnection("jdbc:mysql://localhost:3306/hospitalmgntsystem","root","deva@21102004");
		       
		   
		   }catch(Exception ex)
		   {
			 System.out.println("Error is "+ex);  
		   }
	   }

        
    
}