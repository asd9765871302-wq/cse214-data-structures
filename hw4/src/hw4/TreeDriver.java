package hw4;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
/**
 * TreeDriver class that serves as the main driver for the Tree application.
 * It handles user input, loads a tree from a file, starts a help session,
 * traverses the tree in preorder, and provides a quit option.
 * 
 * recitation: Data Structure Fall 2024
 * 
 */
public class TreeDriver
{
	 /**
     * Main method that serves as the entry point of the application.
     * It initializes a Tree object, reads user input, and processes commands.
     *
     * @param args Command-line arguments (not used in this implementation).
     * @throws IOException If an I/O error occurs while reading from the file.
     */
	public static void main(String[] args) throws IOException 
	{
		
		Tree tree=new Tree();
		Scanner scanner=new Scanner(System.in);
		String input;
		
		while(true)
		{	
			// Display the menu options  
			// Loop until the user selects the quit option  
			System.out.println("L - Load a Tree.");
			System.out.println("H - Begin a Help Session.");
			System.out.println("T - Traverse the Tree in preorder.");
			System.out.println("Q - Quit");
			System.out.print("Choice>");  
			input=scanner.nextLine();
			switch(input.toUpperCase())
			{
				case"L":
					System.out.print("\nEnter the file name>");
					//String filePath= "exampleTextA.txt";
					String filePath=scanner.nextLine();
					makeATree(scanner,filePath,tree);
					break;
				case"H":
					System.out.println("\nHelp Session Starting...");
					tree.beginSession();
					System.out.println("\nThank you for using this automated help service!\n");
					break;
				case"T":
					System.out.println("\nTraversing the tree in preorder:");
					Traverse(scanner, tree);
					break;
				case"Q":
					quit();
					return;
				default:
					System.out.print("\nThis is illegal. Please select again.\n");
				}
			}
			   
	}
	 /**
     * Reads a tree from a file and populates the Tree object.
     *
     * @param scanner   Scanner object for reading user input (used for file path).
     * @param filePath  Path to the file containing the tree data.
     * @param tree      Tree object to be populated with data from the file.
     * @throws IOException If an I/O error occurs while reading from the file.
     */
	public static void makeATree(Scanner scanner,String filePath,Tree tree) throws IOException
	{
        BufferedReader br=null;
        try 
        {
			br=new BufferedReader(new FileReader(filePath));
		} 
        catch (FileNotFoundException e)
        {
			e.printStackTrace();
		}
        String line=null,parentLabel=null,label = null,message=null, prompt=null;
        
        
        if ((line = br.readLine())!=null) 
	    {
	        label= line;
	    }
	    if ((line = br.readLine())!=null) 
	    {
	        prompt= line;
	    }
	    if ((line = br.readLine())!=null) 
	    {
	        message= line;
	    }
	    tree.addNode(label, prompt, message, parentLabel);
	    
	    
        while((line = br.readLine())!=null)
		{
		    String[] parts = line.split(" ", 2);
		    parentLabel = parts[0]; 
        	for(int i=0;i<3;i++)
        	{
        		if ((line = br.readLine())!=null) 
			    {
			        label=line;
			    }
        		else break;
			    if ((line = br.readLine())!=null) 
			    {
			        prompt=line;
			    }
			    else break;
			    if ((line = br.readLine())!=null) 
			    {
			        message=line;
			    }
			    else break;
			    tree.addNode(label, prompt, message, parentLabel);
		    }
		}
        br.close();
        System.out.println("\nTree created successfully!\n");
	}
	 /**
     * Traverses the tree in preorder and prints the nodes' messages.
     *
     * @param scanner Scanner object for reading user input (not used in this method).
     * @param tree    Tree object to be traversed.
     */
	public static void Traverse(Scanner scanner,Tree tree)
	{
		tree.preorder();
	}
	/**
     * Quits the application and prints a farewell message.
     */
	public static void quit()
	{
		System.out.println("Thank you for using our automated help services!");  
	    System.exit(0);  
	}
}


