/**
 * recitation:  PlayList class stores all SongRecord objects that belong to a particular playList. 
 **/ 
package hw916;
public class PlayList {
	// Member variables  
    /**  
     * @param MAXNUMSONGS 
     * defines the maximum number of songs that can be stored in the playList.  
     */  
	private static final int MAXNUMSONGS=50;
	/**  
     * @param size 
     * keeps track of the current number of songs in the playList.  
     */  
	 int size=0;
	/**  
     * @param songs
     * is an array of SongRecord objects, representing the songs in the playlist.  
     */ 
	SongRecord[] songs;
	
	// Constructor  
    /**  
     * <dt>Postcondition:
     * <dd>This PlayList has been initialized to an empty list of SongRecords.
     */  
	public PlayList()
	{
		songs=new SongRecord[MAXNUMSONGS];
	}
	/**  
     * Generate a copy of this PlayList.
     * 
     * @return The return value is a copy of this PlayList. 
     * Subsequent changes to the copy will not affect the original, nor vice versa. 
     * that the return value must be typeCast to a PlayList before it can be used.
     */  
	@Override
	public Object clone()
	{
		
		PlayList listClone=new PlayList();
		listClone.size=this.size;
		
		for(int i=0;i<this.size;i++)
		{
			listClone.songs[i].setTitle(this.songs[i].getTitle());
			listClone.songs[i].setArtist(this.songs[i].getArtist());
			listClone.songs[i].setMinutes(this.songs[i].getMinutes());
			listClone.songs[i].setSeconds(this.songs[i].getSeconds());
		}
		return listClone;
	}
	/**  
     *Compare this PlayList to another object for equality.
     *@param obj
     *is an object in which this PlayList is compared.
     *@return Returns
	 *A return value of true indicates that obj refers to a PlayList object 
	 *with the same SongRecords in the same order as this PlayList. 
	 *Otherwise, the return value is false.
     */ 
	@Override
	public boolean equals(Object obj)
	{
		boolean isEquals=true;
		if(this!=obj||obj==null)
		{
			isEquals=false;
		}
		PlayList other = (PlayList) obj; 
		if(other.size!=this.size)
		{
			isEquals=false;
		}
		for(int i=0;i<this.size;i++)
		{
			if(this.songs[i].getTitle()!=other.songs[i].getTitle()&&
			   this.songs[i].getArtist()!=other.songs[i].getArtist()&&
			   this.songs[i].getSeconds()!=other.songs[i].getSeconds()&&
			   this.songs[i].getMinutes()!=other.songs[i].getMinutes())
			{
				isEquals=false;
			}
		}
		return isEquals;
	}
	/**
	 * Determines the number of SongRecords currently in this PlayList.
	 * 
	 * <dt>Preconditions
	 * <dd>This PlayList object has been instantiated.
	 * 
	 * @Return
	 * The number of SongRecords in this PlayList. 
	 */
	public int size()
	{
		return this.size();
	}
	/**
	 * @param song - the new SongRecord object to add to this PlayList
	 * @param position - the position in the playList where the song will be inserted
	 * 
	 * <dt>Preconditions
	 * <dd>This SongRecord object has been instantiated 
	 * and 1 < position < songs_currently_in_playlist + 1.
	 * The number of SongRecord objects in this PlayList is less than max_songs.
	 * 
	 * <dt>Postcondition
     * <dd>The new SongRecord is now stored at the desired position in the PlayList.
     * All SongRecords that were originally in positions greater than 
     * or equal to position are moved back one position
	 * @Throws IllegalArgumentException
     * Indicates that position is not within the valid range.
	 * @Throws FullPlaylistException
	 * Indicates that there is no more room 
	 * inside of the PlayList to store the new SongRecord object.
	 * @Return
	 * The number of SongRecords in this PlayList. 
	 */
	public void addSong(SongRecord song, int position) throws IllegalArgumentException,FullPlayListException 
	{
		int songsCurrentlyInPlayList=this.size;
		if(position<1||position>songsCurrentlyInPlayList + 1)
		{
			throw new IllegalArgumentException("Invalid position for adding the new song.");
		}
		if(position>MAXNUMSONGS)
		{
			throw new FullPlayListException("The playlist is full, cannot add more songs.");
		}
		for(int i=songsCurrentlyInPlayList-1;i>=position-1;i--)
		{
			songs[i+1]=songs[i];
		}
		songs[position-1]=song;
		this.size++;
	}
	/**
	 * @param position - the position in the playList where the song will be removed from.
	 * 
	 * <dt>Preconditions
	 * <dd>This PlayList object has been instantiated and 1 < position < songs_currently_in_playlist.
	 * 
	 * <dt>Postcondition
     * <dd>The SongRecord at the desired position in the PlayList has been removed.
     * All SongRecords that were originally in positions greater 
     * than or equal to position are moved forward one position.
     * 
	 * @Throws IllegalArgumentException
     * Indicates that position is not within the valid range.
	 */
	public void removeSong(int position) throws IllegalArgumentException 
	{
		int songsCurrentlyInPlayList=this.size;
		if(position<1|| position>=songsCurrentlyInPlayList + 1)
		{
			throw new IllegalArgumentException("No song at this position  to remove.");
		}
		for(int i=position-1;i<=songsCurrentlyInPlayList-1;i++)
		{
			songs[i]=songs[i+1];
		}
		size--;
	}
	/**
	 * Get the SongRecord at the given position in this PlayList object.
	 * @param position - position of the SongRecord to retrieve
	 * 
	 * <dt>Preconditions
	 * <dd>This PlayList object has been instantiated and 1 < position < songs_currently_in_playlist.
     * 
	 * @Throws IllegalArgumentException
     * Indicates that position is not within the valid range.
     * 
     * @return
     * The SongRecord at the specified position in this PlayList object.
	 */
	public SongRecord getSong(int position) throws IllegalArgumentException
	{
		int songsCurrentlyInPlayList=this.size;
		if(position<=1|| position>=songsCurrentlyInPlayList + 1)
		{
			throw new IllegalArgumentException("This is an invalid position.");
		}
		return songs[position-1];
	}
	/**
	 * Prints a neatly formatted table of each SongRecord in the PlayList 
	 * on its own line with its position number as shown in the sample output.
	 * 
	 * <dt>Preconditions
	 * <dd>This PlayList object has been instantiated.
     *
     * <dd>Postcondition:
     *A neatly formatted table of each SongRecord in the PlayList
     *on its own line with its position number has been displayed to the user.
	 */
	public void printAllSongs()
	{
		System.out.print("Song#     Title           Artist          Length\n");
		System.out.print("------------------------------------------------\n");
		if (this != null) 
		{    
	      for(int i=0;i<size;i++)
		  {
			System.out.printf(i+1 +"%s\n",songs[i].toString());
		  }
	    }
	}
	/**
	 *Generates a new PlayList containing all SongRecords 
	 *in the original PlayList performed by the specified artist.
	 * 
	 * @param originalList - the original PlayList
	 * @param artist - the name of the artist
	 * <dt>Preconditions
	 * <dd>The PlayList referred to by originalList has been instantiated.
     *
     * <dd>Postcondition:
     *A neatly formatted table of each SongRecord in the PlayList
     *on its own line with its position number has been displayed to the user.
     *
     *@return
     *A new PlayList object containing all SongRecords 
     *in the original PlayList performed by the specified artist.
	 */
	public static PlayList getSongsByArtist(PlayList originalList, String artist)
	{
		PlayList newList=new PlayList();
		int newSize=0;
		for(int i=0;i<originalList.size;i++)
		{
			if(artist.equals(originalList.songs[i].getArtist()))
			{
				newList.songs[newSize]=originalList.songs[i];
				newSize++;
				newList.size++;
			}
			
		}
		return newList;
	}
	/**
	 *Gets the String representation of this PlayList object,
	 * which is a neatly formatted table of each SongRecord
	 * in the PlayList on its own line with its position number as shown in the sample output.
	 * 
     *@return
     *The String representation of this PlayList object.
	 */
	@Override
	public String toString()
	{
		String table="";
		for(int i=0;i<size;i++)
		{
			table+="i   "+songs[i].toString()+"\n";
		}
		return table;
	}
}
