package mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MysqlQ2 {

	public static void main(String[] args) throws SQLException{
	        try {
		            Connection con = DriverManager.getConnection(
		                "jdbc:mysql://localhost:3306/JDBCconnect",  
		                "root",                              
		                "12345678"                       
		            );
		            
		            Statement stmt= con.createStatement();
		         
		           String C="INSERT INTO connect (empcode, empname, empage, empsalary) VALUES" +  
		        		   " (101,'jenny',25,10000),"+
			           		 "(102,'jacky',30,20000),"+
			           		 "(103,'joe',20,40000),"+
			           		" (104,'john',40,80000),"+
			           		"(105,'shameer',25,90000);";
	           
		           stmt.execute(C);
	                System.out.println("✅ Connected to MySQL!");
		            con.close();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
		}


