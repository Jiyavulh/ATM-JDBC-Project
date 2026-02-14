package com.atm;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;


import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class ATM implements IATM {
	//create connection between java and mysqldb and return Connect object
	public Connection createConnection()
	{
		String url="jdbc:mysql://localhost:3306/atm-project";
		String user="root";
		String password="root@123";
		Connection connection=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection=DriverManager.getConnection(url,user,password);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return connection;
	}
	Scanner scanner=new Scanner(System.in);
	@Override
	public void createAccount()
	{
		System.out.println("ENTER ACCOUNT NUMBER:");
		String accountNumber=scanner.next();
		System.out.println("ENTER NAME:");
		String name=scanner.next();
		System.out.println("ENTER PIN:");
		int pin=scanner.nextInt();
		
		try {
			Connection connection=createConnection();
			String query="INSERT INTO atm VALUES(?,?,?,?)";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			//set values to delimeter
			preparedStatement.setString(1,accountNumber);
			preparedStatement.setString(2,name);
			preparedStatement.setInt(3,pin);
			preparedStatement.setDouble(4, 0.0);
			
			int row = preparedStatement.executeUpdate();
			if(row!=0)//insert operation was success
			{
				System.out.println("ACCOUNT CREATION WAS SUCCESS...\nYOUR ACCOUNT NUMBER IS: "+accountNumber);
				
			}
			connection.close();
				
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	@Override
	public void deposit()
	{
		System.out.println("ENTER AMOUNT TO BE DEPOSITE :");
		double amount=scanner.nextDouble();
		System.out.println("ENTER ACCOUNT NUMBER:");
		String accountNumber=scanner.next();
		System.out.println("ENTER PIN :");
		int pin=scanner.nextInt();
		
		try
		{
			Connection connection =createConnection();
			String query="UPDATE atm SET balance=balance+? WHERE account_number=? and pin=?";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			preparedStatement.setDouble(1, amount);
			preparedStatement.setString(2, accountNumber);
			preparedStatement.setInt(3, pin);
			int row=preparedStatement.executeUpdate();
			if(row!=0)
			{
				System.out.println("DEPOSITION DONE..");
			}
			else
			{
				System.out.println("INVALID ACCOUNT NUMBER OR PIN!!!");
			}
			connection.close();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public void withdraw() {

	    System.out.println("ENTER AMOUNT TO BE WITHDRAW : ");
	    double amount = scanner.nextDouble();

	    System.out.println("ENTER ACCOUNT NUMBER : ");
	    String accountNumber = scanner.next();

	    System.out.println("ENTER PIN : ");
	    int pin = scanner.nextInt();

	    try {
	        Connection connection = createConnection();

	        // fetch balance
	        String query = "SELECT balance FROM atm WHERE account_number=? and pin=?";
	        PreparedStatement fetchBalancePreparedStatement =connection.prepareStatement(query);

	        fetchBalancePreparedStatement.setString(1, accountNumber);
	        fetchBalancePreparedStatement.setInt(2, pin);

	        ResultSet resultSet =fetchBalancePreparedStatement.executeQuery();

	        // verify balance is present or not
	        if (resultSet.next()) {

	            double currentBalance =resultSet.getDouble("balance");

	            // validate balance
	            if (currentBalance >= amount) {

	                // do withdraw operation
	                String withdrawQuery ="UPDATE atm SET balance=balance-? WHERE account_number=? and pin=?";
	                PreparedStatement withdrawPreparedStatement =connection.prepareStatement(withdrawQuery);

	                withdrawPreparedStatement.setDouble(1, amount);
	                withdrawPreparedStatement.setString(2, accountNumber);
	                withdrawPreparedStatement.setInt(3, pin);

	                withdrawPreparedStatement.executeUpdate();

	                System.out.println("WITHDRAW DONE!.. REMAINING BALANCE IS : "+ (currentBalance - amount));
	            } else {
	                System.out.println("INSUFFICIENT BALANCE!...");
	            }
	        } else {
	            System.out.println("INVALID ACCOUNT NUMBER OR PIN!...");
	        }

	        connection.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public void checkBalance()
	{
		System.out.println("ENTER ACCOUNT NUMBER : ");
		String accountNumber = scanner.next();

		System.out.println("ENTER PIN : ");
		int pin = scanner.nextInt();

		try
		{
			Connection connection = createConnection();

			String query ="SELECT balance FROM atm WHERE account_number=? and pin=?";
			PreparedStatement preparedStatement =connection.prepareStatement(query);

			preparedStatement.setString(1, accountNumber);
			preparedStatement.setInt(2, pin);

			ResultSet resultSet = preparedStatement.executeQuery();

			if(resultSet.next())
			{
				double balance = resultSet.getDouble("balance");
				System.out.println("AVAILABLE BALANCE IS : " + balance);
			}
			else
			{
				System.out.println("INVALID ACCOUNT NUMBER OR PIN!!!");
			}

			connection.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	@Override
	public void update()
	{
		System.out.println("1.NAME\n2.PIN");
		
		System.out.println("ENTER CHOICE..");
		int choice = scanner.nextInt();

		switch(choice)
		{
		case 1: // update name based on account number and pin

			System.out.println("ENTER ACCOUNT NUMBER : ");
			String accNo = scanner.next();

			System.out.println("ENTER PIN : ");
			int pin = scanner.nextInt();

			System.out.println("ENTER NEW NAME : ");
			String name = scanner.next();

			try {
				Connection connection = createConnection();

				String query ="UPDATE atm SET name=? WHERE account_number=? and pin=?";
				PreparedStatement preparedStatement =connection.prepareStatement(query);

				preparedStatement.setString(1, name);
				preparedStatement.setString(2, accNo);
				preparedStatement.setInt(3, pin);

				int row = preparedStatement.executeUpdate();

				if(row != 0)
					System.out.println("NAME UPDATED SUCCESSFULLY");
				else
					System.out.println("INVALID ACCOUNT NUMBER OR PIN!");

				connection.close();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			break;

		case 2: // update pin based on account number and old pin

			System.out.println("ENTER ACCOUNT NUMBER : ");
			String acc = scanner.next();

			System.out.println("ENTER OLD PIN : ");
			int oldPin = scanner.nextInt();

			System.out.println("ENTER NEW PIN : ");
			int newPin = scanner.nextInt();

			try {
				Connection connection = createConnection();

				String query ="UPDATE atm SET pin=? WHERE account_number=? and pin=?";
				PreparedStatement preparedStatement =connection.prepareStatement(query);

				preparedStatement.setInt(1, newPin);
				preparedStatement.setString(2, acc);
				preparedStatement.setInt(3, oldPin);

				int row = preparedStatement.executeUpdate();

				if(row != 0)
					System.out.println("PIN UPDATED SUCCESSFULLY");
				else
					System.out.println("INVALID ACCOUNT NUMBER OR PIN!");

				connection.close();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			break;

		default:
			System.out.println("INVALID CHOICE");
		}
	}
	@Override
	public void displayAll()
	{
		try
		{
			Connection connection = createConnection();

			String query = "SELECT * FROM atm";
			PreparedStatement preparedStatement =connection.prepareStatement(query);

			ResultSet resultSet =preparedStatement.executeQuery();

			System.out.println("ACC_NO\tNAME\tPIN\tBALANCE");

			while(resultSet.next())
			{
				System.out.println(resultSet.getString(1) + "\t" +resultSet.getString(2) + "\t" +resultSet.getInt(3) + "\t" +resultSet.getDouble(4));
			}

			connection.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	@Override
	public void deleteAccount()
	{
		System.out.println("ENTER ACCOUNT NUMBER : ");
		String accountNumber = scanner.next();

		System.out.println("ENTER PIN : ");
		int pin = scanner.nextInt();

		try
		{
			Connection connection = createConnection();

			String query = "DELETE FROM atm WHERE account_number=? and pin=?";
			PreparedStatement preparedStatement =connection.prepareStatement(query);

			preparedStatement.setString(1, accountNumber);
			preparedStatement.setInt(2, pin);

			int row = preparedStatement.executeUpdate();

			if(row != 0)
				System.out.println("ACCOUNT DELETED SUCCESSFULLY");
			else
				System.out.println("INVALID ACCOUNT NUMBER OR PIN!!!");

			connection.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}

