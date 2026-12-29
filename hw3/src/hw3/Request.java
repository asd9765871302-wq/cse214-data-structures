package hw3;  
import java.lang.Math;
/**
 * Request 
 * 
 * recitation: Data Structure Fall 2024
 * 
 * @param sourceFloor 
 * @param destinationFloor
 * @param timeEntered
 * 
 **/ 
public class Request 
{
	private int sourceFloor;
	private int destinationFloor;
	private int timeEntered;
	/**  
     * A constructor that takes as a parameter the number of floors in the building.
     */ 
	public Request(int floors)
	{
		this.sourceFloor = (int)(Math.random() * (floors + 1))+1; 
	    this.destinationFloor =(int)(Math.random() * (floors + 1))+1;   
	    this.timeEntered=0;
	}
	//getter
	/**   
     * @return souceFloor.  
     */  
	public int getSouceFloor()
	{
		return sourceFloor;
	}
	/**   
     * @return destinationFloor.  
     */  
	public int getDestinationFloor()
	{
		return destinationFloor;
	}
	/**   
     * @return timeEntered;.  
     */  
	public int getTimeEntered()
	{
		return timeEntered;
	}
	//Setter
	/**  
     * @param souceFloor 
     */  
	public void setSouceFloor(int souceFloor)
	{
		this.sourceFloor=souceFloor;	
	}
	/**  
     * @param destinationFloor
     */ 
	public void setDestinationFloor(int destinationFloor)
	{
		this.destinationFloor=destinationFloor;	
	}
	/**  
     * @param timeEntered
     */ 
	public void setTimeEntered(int timeEntered)
	{
		this.timeEntered=timeEntered;	
	}
}
