package hw3;

/**
 * Generate random elevator requests based on the provided probabilities.
 * recitation: Data Structure Fall 2024
 * 
 * @param probability
 **/ 
public class BooleanSource
{
	private double probability;
	//construct
	public BooleanSource(double probability)
	{  
		if (probability<0.0||probability>1.0)
		{  
			throw new IllegalArgumentException("Probability must be between 0.0 and 1.0");  
	    }  
		    this.probability=probability;  
	}  
	/**
	 * requestArrived() 
	 * 
	 * @return returns true a percentage of the time equal to probability (and otherwise it returns false).
	 **/ 
	public boolean requestArrived() 
	{
	    double rand=Math.random(); 
	    return rand<probability;  
	}  
}
