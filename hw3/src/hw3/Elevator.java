package hw3;
/**
 * Elevator
 * 
 * recitation: Data Structure Fall 2024
 * 
 * @param currentFloor
 * @param elevatorState
 * @param request
 * 
 **/ 
public class Elevator
{
	//Define state constants
	public static final int IDLE=0;  
    public static final int TO_SOURCE=1;  
    public static final int TO_DESTINATION=2; 
    // Member variables 
    private int currentFloor;  
    private int elevatorState;  
    private Request request; 
	//Constructor
    public Elevator() 
    {  
        this.request=null;  
        this.elevatorState=IDLE;  
        this.currentFloor=1;  
    }  
	//getter
    /**   
     * @return  currentFloor.  
     */  
    public int getCurrentFloor()
    {
    	return currentFloor;
    }
    /**   
     * @return  elevatorState.  
     */ 
    public int getElevatorState()
    {
    	return elevatorState;
    }
    /**   
     * @return  request.  
     */ 
    public Request getRequest()
    {
    	return request;
    }
	//setter
    /**  
     * @param currentFloor 
     */  
    public void setCurrentFloor(int currentFloor)
    {
    	this.currentFloor=currentFloor;
    }
    /**  
     * @param request
     */ 
    public void setRequest(Request request)
    {
    	this.request=request;
    }
    /**  
     * @param elevatorState
     */ 
    public void setElevatorState(int elevatorState)
    {
    	this.elevatorState=elevatorState;
    }
}
