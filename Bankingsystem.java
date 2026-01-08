package work;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Bankingsystem {
	static Scanner s=new Scanner(System.in);
	public static void registeruser(Connection con) throws SQLException
	{
		String q1="insert into user(name,email,pin)values(?,?,?)";
		System.out.println("name:");
		String name=s.next();
		System.out.println("email:");
		String email=s.next();
		System.out.println("pin:");
		int pin=s.nextInt();
		PreparedStatement ps=con.prepareStatement(q1);
		ps.setString(1,name);
		ps.setString(2,email);
		ps.setInt(3,pin);
		int row=ps.executeUpdate();
		if(row>0)
		{
			System.out.println("Register user details\n");
		}
		else
		{
			System.out.println("Invaild user\n");
		}
	}
	public static void loginuser(Connection con) throws SQLException
	{
		System.out.println("your email id: ");
		String email=s.next();
		System.out.println("your pin code:");
		int pin=s.nextInt();
		String q2="select * from user where email=? and pin=?";
		PreparedStatement ps=con.prepareStatement(q2);
		ps.setString(1,email);
		ps.setInt(2, pin);
		ResultSet rs=ps.executeQuery();
		if(rs.next())
		{
			System.out.println("login success\n");
			int ch;
			do
			{
				System.out.println("enter your choice \n1.create to account \n2.login to account \n3.logout");
				ch=s.nextInt();
				switch(ch)
				{
				case 1:
				{
					createaccount(con);
					break;
				}
				case 2:
				{
					loginaccount(con);
					break;
				}
				case 3:
				{
					System.out.println("thank you\n");
				}
				}
				
			}while(ch!=3);
		}
		else
		{
			System.out.println("Invalid login\n");
		}
	}
	public static void createaccount(Connection con)throws SQLException
	{
		String q1="insert into accounts(name,email,pin,balance)values(?,?,?,?)";
		System.out.println("name:");
		String name=s.next();
		System.out.println("email:");
		String email=s.next();
		System.out.println("pin:");
		int pin=s.nextInt();
		System.out.println("balance:");
		double balance=s.nextDouble();
		PreparedStatement ps=con.prepareStatement(q1);
		ps.setString(1,name);
		ps.setString(2,email);
		ps.setInt(3,pin);
		ps.setDouble(4, balance);
		int row=ps.executeUpdate();
		if(row>0)
		{
			System.out.println("create user account\n");
			String q3="Select acc from accounts where email=?";
			PreparedStatement ps1=con.prepareStatement(q3);
			ps1.setString(1,email);
			ResultSet rs=ps1.executeQuery();
			rs.next();
		}
		else
		{
			System.out.println("Invaild account\n");
		}
	}
	public static void loginaccount(Connection con)throws SQLException
	{
		System.out.println("your email: ");
		String email=s.next();
		System.out.println("your pin code:");
		int pin=s.nextInt();
		String q3="select * from accounts where email=? and pin=?";
		PreparedStatement ps=con.prepareStatement(q3);
		ps.setString(1,email);
		ps.setInt(2, pin);
		ResultSet rs=ps.executeQuery();
		if(rs.next())
		{
			System.out.println("login account success\n");
			int ch;
			do
			{
				System.out.println("enter your choice \n1.credit \n2.debit \n3.transfer \n4.check balance \n5.logout");
				ch=s.nextInt();
				switch(ch)
				{
				case 1:
				{
					credit(con,email);
					break;
				}
				case 2:
				{
					debit(con,email);
					break;
				}
				case 3:
				{
					transfer(con,email);
					break;
				}
				case 4:
				{
					checkbalance(con,email);
					break;
				}
				case 5:
				{
					System.out.println("thank you\n");
				}
				}
				
			}while(ch!=5);
		}
		else
		{
			System.out.println("Invaid account\n");
		}
	}
	public static void credit(Connection con,String email)throws SQLException
	{
		System.out.println("amount to credit:");
		double amount=s.nextDouble();
		String q="update accounts set balance = balance+? where email=?";
		PreparedStatement ps=con.prepareStatement(q);
		ps.setDouble(1, amount);
		ps.setString(2,email);
		int row=ps.executeUpdate();
		if(row>0)
		{
			System.out.println("credited");
		}
		else
		{
			System.out.println("incomplete");
		}
	}
	public static void debit(Connection con,String email)throws SQLException
	{
	    System.out.println("amount to withdrawn");
	    double amount=s.nextDouble();
		String q="update accounts set balance = balance-? where email=?";
		PreparedStatement ps=con.prepareStatement(q);
		ps.setDouble(1, amount);
		ps.setString(2,email);
		int row=ps.executeUpdate();
		if(row>0)
		{
			System.out.println("debited");
		}
		else
		{
			System.out.println("incomplete");
		}
	}
	public static void transfer(Connection con,String email)throws SQLException
	{
		System.out.println("remail:");
		String remail=s.next();
		System.out.println("amount:");
		double amount=s.nextDouble();
		String q="update accounts set balance = balance-? where email=?";
		PreparedStatement ps=con.prepareStatement(q);
		ps.setDouble(1, amount);
		ps.setString(2,email);
		ps.executeLargeUpdate();
		String q1="update accounts set balance = balance+? where email=?";
		PreparedStatement ps1=con.prepareStatement(q1);
		ps1.setDouble(1, amount);
		ps1.setString(2,remail);
		ps1.executeUpdate();
		System.out.println("success");
	}
	public static void checkbalance(Connection con,String email)throws SQLException
	{
		String query="select * from accounts where email=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1,email);
		ResultSet rs=ps.executeQuery();
		if(rs.next())
		{
			System.out.println("check balance\t"+rs.getInt("balance"));
		}
		else
		{
			System.out.println("incomplete");
		}
	}
	
	
	
	public static void main(String[] args) throws SQLException {
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","Roshini@89");
		System.out.println("Connected Successfully\n");
		int ch;
		Statement st=con.createStatement();
		String query=" create table if not exists user(emp INT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(20), email VARCHAR(30),pin INT)AUTO_INCREMENT=101";
		st.executeUpdate(query);
		String query1=" create table if not exists accounts(acc INT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(20), email VARCHAR(30),pin INT,balance DOUBLE)AUTO_INCREMENT=10001";
		st.executeUpdate(query1);
		do
		{
			System.out.println("enter the choice \n1.Register \n2.Login \n3.Exit");
			ch=s.nextInt();
		switch(ch)
			{
		case 1:
		{
			registeruser(con);
			break;
		}
		case 2:
		{
			loginuser(con);
			break;
		}
		case 3:
		{
			System.out.println("thank you\n");
		}
			}
			
		}while(ch!=3);
	}

}
