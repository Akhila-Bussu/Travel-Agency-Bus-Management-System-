package bus_app_project;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BusMainClass {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		List<Bus>li =new ArrayList<Bus>();
		String s="🚌🚌WELCOME TO TRAVEL AGENCY🚌🚌";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			System.out.print(ch);
		try {
			Thread.sleep(200);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		}
		System.out.println();
		while(true)
		{
		System.out.println("Select an Option");
		System.out.println("1.Add a Bus");
		System.out.println("2.Remove a Bus");
		System.out.println("3.Update a Bus");
		System.out.println("4.Display all Bus Details");
		System.out.println("5.Exit");
		int option =sc.nextInt();
		switch(option)
		{
		case 1:
		{
			Bus bus=BusBusiness.addBus();
			li.add(bus);
			System.out.println("Bus Added Sucessfully...");
			System.out.println(bus);
		}break;
		case 2:
		{
			BusBusiness.removeBus(li);
		}break;
		case 3:
		{
			BusBusiness.dispalyAllBusDetails(li);
		}break;
		case 4:{
			System.out.println("Exit Sucessfully...");
			System.exit(0);
		}break;
		default:System.out.println("Invalid Input..");
	}
		sc.close();
}
}
}
