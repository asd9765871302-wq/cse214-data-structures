package hw5;
/**
 * The Mailbox class represents an email mailbox system. It manages multiple folders (including inbox and trash by default)
 * and provides various operations such as adding/removing folders, composing emails, deleting emails, moving emails between folders,
 * and sorting emails within folders. It also handles serialization and deserialization to save and load the mailbox state.
 * 
 * recitation: Data Structure Fall 2024
 * 
 **/ 
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

public class Mailbox implements Serializable
{
	private static final long serialVersionUID=1L;
	private Folder inbox=new Folder("inbox");
	private Folder trash=new Folder("trash");
	private ArrayList<Folder> folders;
	/**
     * Default constructor for creating a new `Mailbox` instance.
     * Initializes the list of folders and adds the inbox and trash folders to it.
     */
	public Mailbox()
	{
		folders = new ArrayList<>();
		folders.add(inbox);
		folders.add(trash);
	}

	/**
     * Adds a new folder to the mailbox.
     * Checks if the folder name already exists. If so, throws an IllegalArgumentException.
     * Otherwise, adds the folder to the list of folders.
     *
     * @param folder The folder object to be added to the mailbox.
     */
	public void addFolder(Folder folder)
	{

		for (Folder folder2 : folders) {
            if (folder2.getName().equals(folder.getName()))
            {
                throw new IllegalArgumentException("The folder name already exists. You cannot add a folder with a duplicate name.");
            }
        }
		folders.add(folder);
	}
	/**
     * Deletes a folder from the mailbox by its name.
     * Searches through the list of folders. If the folder is found, it's removed.
     * If the folder is not found, prints a message indicating that there is no such folder.
     *
     * @param name The name of the folder to be deleted.
     */

	public void deleteFolder(String name)
	{
		boolean removeFolder=false;
		int folderNum=folders.size();
		for (int i=0;i<folderNum;i++)
		{
            if (folders.get(i).getName().equals(name))
            {
            	folders.remove(folders.get(i));
            	removeFolder=true;
            	return;
            }
        }
		if(!removeFolder)
		{
			System.out.println("There is no such folder.");
		}
	}
	/**
     * Composes a new email and adds it to the inbox.
     * Prompts the user to enter recipient (To), carbon copy recipients (CC), blind carbon copy recipients (BCC),
     * subject line, and body of the email using the Scanner to read user input.
     * Then adds the created email to the inbox and prints a confirmation message.
     */
	public void composeEmail()
	{
		Scanner scanner=new Scanner(System.in);
		Email email=new Email();
		System.out.print("\nEnter recipient (To): ");
		email.setTo(scanner.nextLine());
		System.out.print("Enter carbon copy recipients (CC):");
		email.setCc(scanner.nextLine());
		System.out.print("Enter blind carbon copy recipients (BCC): ");
		email.setBcc(scanner.nextLine());
		System.out.print("Enter subject line:");
		email.setSubject(scanner.nextLine());
		System.out.print("Enter body:");
		email.setBody(scanner.nextLine());

		inbox.addEmail(email);
		
		System.out.print("\nEmail successfully added to Inbox.\n");
	}
	/**
     * Deletes an email by moving it to the trash folder.
     *
     * @param email The email object to be deleted (moved to trash).
     */
	public void deleteEmail(Email email)
	{

		trash.addEmail(email);

	}
	/**
     * Clears all the emails in the trash folder.
     * Iterates through the list of emails in the trash and removes each one.
     */
	public void clearTrash() 
	{
	    int size=trash.getEmails().size();
	    for (int i=size-1;i>=0;i--) 
	    {
	        trash.removeEmail(i);
	    }
	}
	/**
     * Moves an email from one folder to another specified target folder.
     *
     * @param email  The email object to be moved.
     * @param target The target folder where the email will be moved to.
     */
	public void moveEmail(Email email, Folder target)
	{
		if(target==null)
		{
			inbox.addEmail(email);
		}
		target.addEmail(email);

	}
	/**
     * Retrieves a folder from the mailbox by its name.
     * Searches through the list of folders. If the folder is found, it's returned.
     * If the folder is not found, prints a message indicating that there is no such folder and returns null.
     *
     * @param name The name of the folder to be retrieved.
     * @return Returns the found folder object or null if not found.
     */
	public Folder getFolder(String name)
	{
		boolean isHave=false;
		for (Folder nowFolder:folders)
		{
            if (nowFolder.getName().equals(name))
            {
            	isHave=true;
            	return nowFolder ;
            }
        }
		if(!isHave)
		{
			System.out.println("There is no such folder.\n");
		}
		return null;
	}
	/**
     * The main method of the program, which serves as the entry point.
     * Loads the mailbox from a serialized file (if exists), then presents a menu to the user with various options
     * for mailbox operations. Keeps looping until the user chooses to quit.
     *
     * @param args Command-line arguments (not used in this context).
     */
	public static void main(String[] args)
	{

		Mailbox mailbox=loadMailbox();
		Scanner scanner=new Scanner(System.in);
		String input;

		while(true)
		{
			System.out.println("Mailbox:");
			System.out.println("--------");
			for(Folder nowfolder:mailbox.folders)
			{
				System.out.println(nowfolder.getName());
			}
			System.out.println("");
			System.out.println("A – Add folder");
			System.out.println("R – Remove folder");
			System.out.println("C – Compose email");
			System.out.println("F – Open folder");
			System.out.println("I – Open Inbox");
			System.out.println("T – Open Trash");
			System.out.println("E – Empty Trash");
			System.out.println("Q – Quit\n");
			System.out.print("Enter a user option:");
			input=scanner.nextLine();
			switch(input.toUpperCase())
			{
				case"A":
					System.out.print("Enter folder name:");
					String addname=scanner.nextLine();
					Folder folder=new Folder(addname);
					mailbox.addFolder(folder);
					break;
				case"R":
					System.out.print("Enter folder name:");
					String removename=scanner.nextLine();
					mailbox.deleteFolder(removename);
					break;
				case"C":
					mailbox.composeEmail();
					break;
				case"F":
					System.out.print("Enter folder name:");
					String getName=scanner.nextLine();
					Folder getFolder=mailbox.getFolder(getName);

					if(getFolder==null)
					{
	
						break;
					}
					printCurrentFolder(getFolder);
					openFolderOperation(scanner,getFolder,mailbox);
					break;
				case"I":
					printCurrentFolder(mailbox.inbox);
					openFolderOperation(scanner,mailbox.inbox,mailbox);
					break;
				case"T":
					printCurrentFolder(mailbox.trash);
					openFolderOperation(scanner,mailbox.trash,mailbox);
					break;
				case"E":
					//E – Empty Trash
					mailbox.clearTrash();
					System.out.println("The trash can has been emptied.\n");
					break;
				case"Q":
					saveMailbox(mailbox);
					quit();
					return;
				default:
					System.out.println("There was an error in the input. Please re-enter.");

			}
			System.out.print("\n");
		}

	}
	/**
     * Handles the operations available when a folder is opened, such as moving emails, deleting emails,
     * viewing email contents, sorting emails by different criteria, and returning to the mailbox.
     * Keeps looping until the user chooses to return to the mailbox.
     *
     * @param scanner      The Scanner object used to read user input.
     * @param currentFolder The currently opened folder.
     * @param mailbox      The overall mailbox object.
     */
	public static void openFolderOperation(Scanner scanner,Folder currentFolder,Mailbox mailbox )
	{
		if(currentFolder.getEmails().size()==0)
		{
			return;
		}
		while(true)
		{
			System.out.println("M – Move email");
			System.out.println("D – Delete email");
			System.out.println("V – View email contents");
			System.out.println("SA – Sort by subject line in ascending order");
			System.out.println("SD – Sort by subject line in descending order");
			System.out.println("DA – Sort by date in ascending order");
			System.out.println("DD – Sort by date in descending order");
			System.out.println("R – Return to mailbox");
			System.out.print("Enter a user option:");
			String input=scanner.nextLine();
			switch(input.toUpperCase())
			{
				case "M":
					System.out.print("Enter the index of the email to move:");
					int index=scanner.nextInt();
					index--;
					scanner.nextLine();
					System.out.println("\nFolders:");
					for (Folder element : mailbox.folders)
					{
					System.out.println(element.getName());
					}
					
					System.out.printf("\nSelect a folder to move \"%s\" to:",currentFolder.getEmails().get(index).getSubject());

				
					mailbox.moveEmail(currentFolder.getEmails().get(index), mailbox.getFolder(scanner.nextLine()));

					
					System.out.printf("%s successfully moved.\n",currentFolder.getEmails().get(index).getSubject());
					
					currentFolder.removeEmail(index);
					
					printCurrentFolder(currentFolder);

					break;
				case "D":
					System.out.print("\nEnter the index of the email to move to trash:");
					int indexD=scanner.nextInt();
					indexD--;
					scanner.nextLine();
					mailbox.deleteEmail(currentFolder.getEmails().get(indexD));
					currentFolder.removeEmail(indexD);
					System.out.println("\nThe removal was successful.");
					printCurrentFolder(currentFolder);
					break;
				case "V":
					System.out.print("Enter the index of the email :");
					int indexV=scanner.nextInt();
					indexV--;
					scanner.nextLine();
					System.out.println("\nTo:"+currentFolder.getEmails().get(indexV).getTo());
					System.out.println("CC:"+currentFolder.getEmails().get(indexV).getCc());
					System.out.println("BCC:"+currentFolder.getEmails().get(indexV).getBcc());
					System.out.println("Subject:"+currentFolder.getEmails().get(indexV).getSubject());
					System.out.println(""+currentFolder.getEmails().get(indexV).getBody());
					printCurrentFolder(currentFolder);
					break;
				case "SA":
					currentFolder.sortBySubjectAscending();
					currentFolder.setCurrentSortingMethod("SA");

					printCurrentFolder(currentFolder);
					break;
				case "SD":
					currentFolder.sortBySubjectDescending();
					currentFolder.setCurrentSortingMethod("SD");

					printCurrentFolder(currentFolder);
					break;
				case "DA":
					currentFolder.sortByDateAscending();
					currentFolder.setCurrentSortingMethod("DA");

					printCurrentFolder(currentFolder);
					break;
				case "DD":
					currentFolder.sortByDateDescending();
					currentFolder.setCurrentSortingMethod("SD");

					printCurrentFolder(currentFolder);
					break;
				case "R":
					return;
				default:
					System.out.print("\nThere was an error in the input. Please re-enter.\n\n");

			}
			
		}

	}
	/**
     * Exits the program gracefully and prints a thank you message.
     */
	public static void quit()
	{
		System.out.println("Thank you for using our automated help services!");
	    System.exit(0);
	}
	/**
     * Loads the mailbox from a serialized file named "mailbox.obj".
     * If the file exists, deserializes it and returns the loaded mailbox object.
     * If the file doesn't exist, prints a message indicating that the previous save was not found
     * and returns a new, empty mailbox object.
     *
     * @return Returns the loaded or newly created mailbox object.
     */
    public static Mailbox loadMailbox()
    {
        File file=new File("mailbox.obj");
        if (file.exists()) 
        {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("mailbox.obj")))
            {
                return (Mailbox) ois.readObject();
            } catch (IOException | ClassNotFoundException e)
            {
                e.printStackTrace();
            }
        }
        else
        {
        	System.out.println("Previous save not found, starting with an empty mailbox.");
        }
        return new Mailbox(); 
    }
    /**
     * Saves the current state of the mailbox to a serialized file named "mailbox.obj".
     * If there's an issue with writing to the file (IOException), prints the stack trace of the error.
     *
     * @param mailbox The mailbox object to be saved.
     */
    public static void saveMailbox(Mailbox mailbox) 
    {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("mailbox.obj"))) 
        {
            oos.writeObject(mailbox);
        } catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
    /**
     * Prints the details of the current folder, including its name, and if there are emails in it,
     * shows the index, timestamp, and subject of each email in a formatted table.
     * If the folder is empty, prints a message indicating that it's empty.
     *
     * @param currentFolder The folder whose details are to be printed.
     */
    public static void printCurrentFolder(Folder currentFolder)
    {
    	System.out.println("\n"+currentFolder.getName());
    	if(currentFolder.getEmails().size()==0)
		{
			System.out.print("this folder is empty.\n");
		}
		else
		{
			System.out.println("Index |        Time         | Subject");
			System.out.println("-------------------------------------");
			for(int i=0;i<currentFolder.getEmails().size();i++)
			{
				System.out.println("  "+(i+1)+"   |"+currentFolder.getEmails().get(i).getTimestamp()
						+"   | "+currentFolder.getEmails().get(i).getSubject());
			}
		}
    	System.out.println("");
    }
}
