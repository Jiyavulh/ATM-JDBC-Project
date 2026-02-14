package com.atm;

import java.util.Scanner;

public class ATM_Main {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		//upcasting
		IATM atm=new ATM();
		while(true)
		{
			System.out.println("WELCOME ALL...");
			System.out.println("1.CREATE AN ACCOUNT\n2.DEPOSIT\n3.WITHDRAW\n4.CHECK BALANCE\n5.UPDATION\n6.DISPLAY ALL DETAILES\n7.DELETE ACCOUNT\n8.EXIT");
			System.out.println("CHOOSE AN OPTION :");
			int option=scanner.nextInt();
			switch(option)
			{
			case 1://create an account
				atm.createAccount();
				break;
				
			case 2://deposit operation
				atm.deposit();
				break;
				
			case 3://withdraw operation
				atm.withdraw();
				break;
			case 4://check balance
				atm.checkBalance();
				break;
			case 5://updation
				atm.update();
				break;
			case 6://display all details
				atm.displayAll();
				break;
			case 7://delete account
				atm.deleteAccount();
				break;

			case 8:
				System.out.println("THANK YOU!..");
				System.exit(0);//stop execution
				break;
				default:
						try {
							throw new InvalidChoiceException("SELECT PROPER CHOICE!!!");
						}
						catch (InvalidChoiceException e) {
							System.err.println(e.getMessage());
							// TODO: handle exception
						}
			}
		}
	}
}
