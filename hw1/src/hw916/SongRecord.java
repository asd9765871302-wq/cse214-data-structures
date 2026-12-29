/**
 * <code>SongRecord</code> class contains information about a particular audio file. 
 * 
 * recitation: Data Structure Fall 2024
 * 
 **/ 
package hw916;
public class SongRecord 
{
	// Member variables  
    /**  
     *  @param title
     *  The title of the song. 
     */  
	private String title;
	/**   
     *  @param artist
     *  The artist of the song. 
     */  
	private String artist;
	 /**  
     *  @param minutes
     *  The length of the song in minutes.  
     *  Note: The number of minutes must be positive. 
     */  
	private int minutes;
	 /**  
     *  @param seconds
     *  The length of the song in seconds. 
     *  Note: The seconds should be within the range of 0 to 59.  
     */  
	private int seconds;
	
	// Constructor  
    /**  
     * The default constructor initializes all member variables to their default values.
     */ 
	public SongRecord()
	{
		this.title="";
		this.artist="";
		this.minutes=0;
		this.seconds=0;
	}
	 /**  
     * Gets the title of the song.  
     *   
     * @return The title of the song.  
     */  
	public String getTitle()
	{
		return title;
	}
	 /**  
     * Sets the title of the song.  
     *   
     * @param title The new title of the song.  
     */  
	public void setTitle(String title)
	{
		this.title=title;
	}
	/**  
     * Gets the artist of the song.  
     *   
     * @return The artist of the song.  
     */  
	public String getArtist()
	{
		return artist;
	}
	/**  
     * Sets the artist of the song.  
     *   
     * @param artist The new artist of the song.  
     */  
	public void setArtist(String artist)
	{
		this.artist=artist;
	}
	/**  
     * Gets the length of the song in seconds.  
     *   
     * @return The length of the song in seconds, which should be within the range of 0 to 59.  
     */  
	public int getSeconds()
	{
		return seconds;
	}
	 /**  
     * Sets the length of the song in seconds.  
     * Throws an IllegalArgumentException if the new value is less than 0 or greater than 59.  
     *   
     * @param seconds The new length of the song in seconds.  
     * @throws IllegalArgumentException If the new value is outside the range of 0 to 59.  
     */ 
	public void setSeconds(int seconds) throws IllegalArgumentException{
		if (seconds<0 || seconds>59)
		{
			throw new IllegalArgumentException("Seconds must be between 0 and 59.");
		}
		this.seconds=seconds;
	}
	 /**  
     * Gets the length of the song in minutes.  
     *   
     * @return The length of the song in minutes.  
     */  
	public int getMinutes()
	{
		return minutes;
	}
	/**  
     * Sets the length of the song in minutes.  
     * Throws an IllegalArgumentException if the new value is negative.  
     *   
     * @para minutes The new length of the song in minutes.  
     * @throws IllegalArgumentException If the new value is negative.  
     */  
	public void setMinutes(int minutes) throws IllegalArgumentException
	{
		if (minutes<0)
		{
			throw new IllegalArgumentException("Minutes cannot be negative.");
		}
		this.minutes=minutes;
	}
	/**  
     * Returns a string representation of the SongRecord, formatted as a single line.  
     *   
     * @return A string containing the song's information.  
     */  
    @Override  
	public String toString()
	{
		return String.format("          %s              %s             %d:%02d", title, artist, minutes, seconds); 
	}
	
} 

