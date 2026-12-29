/**
 * recitation: The PlaylistOperations Java application tests the methods of the PlayList class 
 * and allows the user to manipulate a single PlayList object by performing operations on it.
 **/ 
package hw916;
import java.util.Scanner; 
public class PlayListOperations 
{
	/**  
	 * The main entry point for the playList application.  
	 *   
	 * The main method runs a menu driven application which first creates an empty PlayList 
	 * and then prompts the user for a menu command selecting the operation.
	 */  
	public static void main(String[] args) 
	{
		// Create a new playList 
		PlayList playList=new PlayList();
		// Create a Scanner object to read input from the user 
		Scanner scanner=new Scanner(System.in);
		String input;
		// Display the menu options  
		System.out.println("A) Add Song");
		System.out.println("B) Print Songs by Artist");
		System.out.println("G) Get Song");
		System.out.println("R) Remove Song");
		System.out.println("P) Print All Songs");
		System.out.println("S) Size");
		System.out.println("Q) Quit");
	    // Loop until the user selects the quit option  
		while(true)
		{	
			System.out.print("Select a menu option:");  
			input=scanner.nextLine();
			switch(input.toUpperCase())
			{
				case"A":
					addSong(scanner,playList);
					break;
				case"G":
					getSong(scanner,playList);
					break;
				case"R":
					removeSong(scanner,playList);
					break;
				case"P":
					printAllSongs(playList);
					break;
				case"B":
					printSongsByArtist(scanner,playList);
					break;
				case"S":
					size(playList);
					break;
				case"Q":
					quit();
					return;
				default:
					System.out.print("This is illegal. Please select again.\n");
			}
		}
		   
	}
	/**  
	 * Adds a new song to a playList at a specified position.  
	 *   
	 * @param scanner A Scanner object used to read input from the user.  
	 * @param playList The playList to which the song will be added.  
	 * @throws IllegalArgumentException If the provided position is invalid,  
	 * or if any of the song details are invalid.  
	 * @throws FullPlayListException If the playList is already full and cannot accept more songs.  
	 */  
	public static void addSong(Scanner scanner,PlayList playlist)
	{
		System.out.print("Enter the song title:");
		String title=scanner.nextLine();
		System.out.print("Enter the song artist:");
		String artist=scanner.nextLine();
		System.out.print("Enter the song length (minutes):");
		int minutes=scanner.nextInt();
		scanner.nextLine();
		System.out.print("Enter the song length (seconds):");
		int seconds=scanner.nextInt();
		scanner.nextLine();
		System.out.print("Enter the position:");
		int position=scanner.nextInt();
		scanner.nextLine();
		try 
		{
			SongRecord song=new SongRecord();
			song.setTitle(title);
			song.setArtist(artist);
			song.setMinutes(minutes);
			song.setSeconds(seconds);
			playlist.addSong(song, position); 
			System.out.printf("Song Added: %s by %s\n",title,artist);
		}
		catch(IllegalArgumentException e)
		{
			System.out.println(e.getMessage()); 
		}
		catch(FullPlayListException e) 
		{
			System.out.println("The playlist is full, cannot add more songs.");
		}
		
	}
	/**  
	 * Retrieves and prints the details of a song from a playlist based on its position.  
	 *   
	 * @param scanner A Scanner object used to read input from the user.  
	 * @param playList The playList from which to retrieve the song.  
	 * @throws IllegalArgumentException If the provided position is invalid (e.g., negative or out of bounds).  
	 */  
	public static void getSong(Scanner scanner,PlayList playlist)
	{
	
		System.out.print("Enter the position:");
		int position=scanner.nextInt();
		scanner.nextLine();
		try 
		{
			System.out.print("Song#     Title           Artist          Length\n");
			System.out.print("------------------------------------------------\n");
			playlist.getSong(position).toString();
			System.out.printf(position+playlist.getSong(position).toString()+"\n");
		}
		catch(IllegalArgumentException e)
		{
			System.out.println(e.getMessage()); 
		}
		
	}
	/**  
	 * Removes a song from a playList at a specified position.  
	 *   
	 * @param scanner A Scanner object used to read input from the user,
	 * specifically the position of the song to remove.  
	 * @param playList The playList from which to remove the song.  
	 * @throws IllegalArgumentException If the provided position is invalid.
	 */  
	public static void removeSong(Scanner scanner,PlayList playlist)
	{
		System.out.print("Enter the position:");
		int position=scanner.nextInt();
		scanner.nextLine();
		try
		{
			playlist.removeSong(position);
			System.out.printf("Song Removed at position "+position+"\n");
		}
		catch(IllegalArgumentException e)
		{
			System.out.println(e.getMessage()); 
		}
	}
	/**  
	 * Prints all songs in a playList.  
	 *   
	 * @param playList The playList from which to print all songs.  
	 */ 
	public static void printAllSongs(PlayList playlist)
	{
		playlist.printAllSongs();
	}
	/**  
	 * Prints all songs by a specified artist from a playList.  
	 *   
	 * @param scanner -A Scanner object used to read input from the user.  
	 * @param playList -The playList from which to search for songs by the specified artist. 
	 */  
	public static void printSongsByArtist(Scanner scanner,PlayList playlist)
	{
		System.out.print("Enter the artist:");
		// Read the artist name from the user
		String inputArtist=scanner.nextLine();
		// Create a new playList to hold songs by the specified artist
		PlayList newList=new PlayList();
		newList=PlayList.getSongsByArtist(playlist,inputArtist);
		if (newList != null)
		{  
	        newList.printAllSongs();  
	    } else 
	    {   
			System.out.print("Song#     Title           Artist          Length\n");
			System.out.print("------------------------------------------------\n");
	    }  
		
	}
	/**  
	 * Prints the number of songs in the playList.  
	 *   
	 * @param playList-The playList object whose size is to be printed. 
	 * @param size-the number of songs
	 */  
	public static void size(PlayList playList)
	{
		int size=0;
		size=playList.size;
		System.out.print("There are "+size +" song(s) in the current playlist.\n");
	}
	/**  
	 * Terminates the program execution.  
	 */  
	public static void quit()
	{
		System.out.println("Program terminating normally...");  
	    System.exit(0);  
	}  
	
}
