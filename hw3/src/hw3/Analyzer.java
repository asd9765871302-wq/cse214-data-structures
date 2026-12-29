package hw3;
import java.util.Scanner;
/**
 *Analyzer containing a main method which prompts the user, on separate lines, 
 *for each of the 4 parameters required for the simulate method of the Simulator class. 
 * 
 * recitation: Data Structure Fall 2024
 * 
 **/ 
public class Analyzer 
{
	public static void main(String[] args)
	{
		try (Scanner scanner = new Scanner(System.in))
		{
			System.out.println("Welcome to the Elevator simulator!\n");
			System.out.print("Please enter the probability of arrival for Requests:");
			double probability=scanner.nextDouble();
			System.out.print("Please enter the number of floors:");
			int floors=scanner.nextInt();
			System.out.print("Please enter the number of elevators: ");
			int elevatorNum=scanner.nextInt();
			System.out.print("Please enter the length of the simulation (in time units):");
			int allTime=scanner.nextInt();
			
			double averageTime=Simulator.simulator(probability, floors, elevatorNum, allTime);
			
			System.out.println("Average Wait Time:"+averageTime);
		}
		

	}

}
