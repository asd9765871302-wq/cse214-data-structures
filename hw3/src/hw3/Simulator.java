package hw3;
/**
 * Simulator will be used to actually carry out the simulation.
 * 
 * recitation: Data Structure Fall 2024
 * 
 **/ 
public class Simulator 
{
	/**
	 * @param probability
	 * @param floors
	 * @param elevatorNum
	 * @param allTime
	 * 
	 **/ 
	public static double simulator(double probability,int floors,int elevatorNum,int allTime)
	{
		Elevator[] elevators;
		if (probability<0.0||probability>1.0)
		{  
			throw new IllegalArgumentException("Probability must be between 0.0 and 1.0");  
	    }  
		//The initialization stage
		int requestNum=0;
		int currentTime=0;
		int allTimeEntered=0;
		RequestQueue<Request> requestQueue=new RequestQueue<>();
		elevators = new Elevator[elevatorNum];  
        for (int i = 0; i < elevatorNum; i++)
        {  
            elevators[i] = new Elevator(); 
        }
        //Start the simulation based on the simulation time.
        while(currentTime<allTime)
        {	//Generate a random request.
	        BooleanSource booleanSource=new BooleanSource(probability);
	        if(booleanSource.requestArrived())
	        {
	        	Request request=new Request(floors);
	        	requestQueue.enqueue(request);
	        }
	        //Assign requests to the elevator.
	        
	        for(int i=0;i<elevatorNum;i++)
	        {
	        	if(!requestQueue.isEmpty())
	        	{
		        	if (elevators[i].getElevatorState()==0)
		        	{
						elevators[i].setRequest(requestQueue.dequeue());
		        		if(elevators[i].getRequest().getSouceFloor()==elevators[i].getRequest().getDestinationFloor())
		        		{
		        			elevators[i].setElevatorState(0);
		        			requestNum+=1;
		        		}
		        		else
		        		{
		        			elevators[i].setElevatorState(1);
		        		}
		        		
		        	}
	        	}
	        	
	        }
	        
	        
			//Elevator Behavior Simulation
	        for(int i=0;i<elevatorNum;i++)
	        {
	        	switch(elevators[i].getElevatorState())
	        	{
	        		case 1:
	        			if (elevators[i].getCurrentFloor()<elevators[i].getRequest().getSouceFloor()) 
		        		{  
		        			elevators[i].setCurrentFloor(elevators[i].getCurrentFloor()+1);  
		        			elevators[i].getRequest().setTimeEntered(elevators[i].getRequest().getTimeEntered()+1);
		        		        
		        		} 
		        		else if (elevators[i].getCurrentFloor()>elevators[i].getRequest().getSouceFloor())
		        		{  
		        			elevators[i].setCurrentFloor(elevators[i].getCurrentFloor()-1);   
		        			elevators[i].getRequest().setTimeEntered(elevators[i].getRequest().getTimeEntered()+1);    
		        		} 
		        		else
		        	    {
		        			requestNum+=1;
		        			allTimeEntered+=elevators[i].getRequest().getTimeEntered();
		        	        elevators[i].setElevatorState(2);
		        	    }
	        			break;
	        		case 2:
	        			if (elevators[i].getCurrentFloor()<elevators[i].getRequest().getDestinationFloor()) 
		       			{  
		       				 elevators[i].setCurrentFloor(elevators[i].getCurrentFloor()+1);  
		       		        
		       			 } 
		       			 else if (elevators[i].getCurrentFloor()>elevators[i].getRequest().getDestinationFloor())
		       			 {  
		       			 	elevators[i].setCurrentFloor(elevators[i].getCurrentFloor()-1);   
		       		        
		       			 } 
		       			 else 
		             	 {
		       			    elevators[i].setElevatorState(0);
		             	 }
	        			break;
	        	}	
        	}
	        if(!requestQueue.isEmpty())
	        {
	        	for(int j=0;j<requestQueue.size();j++)
        		requestQueue.get(j).setTimeEntered(requestQueue.get(j).getTimeEntered()+1);
	        }
	        currentTime+=1;
        }
		//Calculation of waiting time
		//Simulation termination and result output
        System.out.println("Total Wait Time:"+allTimeEntered);
		System.out.println("Total Requests:"+requestNum);
        return (double)allTimeEntered/requestNum;
	}

	
}
