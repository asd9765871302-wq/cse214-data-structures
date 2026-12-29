package hw2;
import java.util.Scanner;
/**
 * This class will contain a main method that provides a menu with the following 
 * options to interact with the program and update the store inventory information:
 * 
 * recitation: Data Structure Fall 2024
 **/ 
public class DepartmentStore
{
	public static void main(String[] args) 
	{
		//Print the initial prompt
		System.out.println("Welcome!\n");
		System.out.println("C - Clean store");
		System.out.println("I - Insert an item into the list");
		System.out.println("L - List by location");
		System.out.println("M - Move an item in the store");
		System.out.println("O - Checkout");
		System.out.println("P - Print all items in store");
		System.out.println("R - Print by RFID tag number");
		System.out.println("U - Update inventory system");
		System.out.println("Q - Exit the program.");
		
		Scanner scanner=new Scanner(System.in);
		String input;
		
		ItemList itemList=new ItemList();
		//while and switch 
		while(true)
		{
			System.out.print("Please select an option:");
			input=scanner.nextLine();
			switch(input.toUpperCase())
			{
				case"C":
					System.out.println("The following item(s) have been moved back to their original locations:");
					itemList.cleanStore();
					break;
				case"I":
					insertList(scanner,itemList);
					break;
				case"L":
					System.out.print("Enter the location:");
					String location=scanner.nextLine();
					itemList.printByLocation(location);
					break;
				case"M":
					moveList(scanner,itemList);
					break;
				case"O":
					System.out.print("Enter the cart number:");
					String cartNumber=scanner.nextLine();
					try 
					{
						double allprice=itemList.cheakOut(cartNumber);
						System.out.println("The total cost for all merchandise in cart 105 was $"+allprice);
					}
					catch(IllegalArgumentException e)
					{
						System.out.println(e.getMessage()); 
					}
					break;
				case"P":
					itemList.printAll();
					break;
				case"R":
					System.out.print("Enter the RFID:");
					String rfidTag=scanner.nextLine();
					itemList.printByRfidTag(rfidTag);
					break;
				case"U":
					System.out.println("The following item(s) have removed from the system:");
					itemList.removeAllPurchased();
					break;
				case"Q":
					System.out.println("GoodBye!");  
				    System.exit(0);
					return;
				default:
					System.out.print("This is illegal. Please select again.\n");
			}
		}

	}
	/**
	 * Prompts the user for the information about a new item. 
	 * 
	 * @param scanner
	 * @param itemList
	 **/ 
	public static void insertList(Scanner scanner,ItemList itemList)
	{
		System.out.print("Enter the name:");
		String name=scanner.nextLine();
		System.out.print("Enter the RFID:");
		String rfidTag=scanner.nextLine();
		System.out.print("Enter the original location:");
		String originalLocation=scanner.nextLine();
		System.out.print("Enter the price:");
		double price=scanner.nextDouble();
		scanner.nextLine();
		
		try 
		{
			itemList.insertInfo(name, rfidTag, price, originalLocation);
		}
		catch(IllegalArgumentException e)
		{
			System.out.println(e.getMessage()); 
		}
		
	}
	/**
	 *Prompts the user for an rfidTagNumber, a source location, 
	 *and a destination location of an item to move.
	 * 
	 *@param scanner
	 *@param itemList
	 **/ 
	public static void moveList(Scanner scanner,ItemList itemList)
	{
		System.out.print("Enter the RFID:");
		String rfidTag=scanner.nextLine();
		System.out.print("Enter the original location:");
		String originalLocation=scanner.nextLine();
		System.out.print("Enter the new location:");
		String newLocation=scanner.nextLine();
		try 
		{
			itemList.moveItem(rfidTag,originalLocation,newLocation);
		}
		catch(IllegalArgumentException e)
		{
			System.out.println(e.getMessage()); 
		}
	}
}
