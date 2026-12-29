/**
 * recitation: This class defines a custom exception for handling situations where a playList is already full.
 **/ 
package hw916;
/** 
 * @param message
 *  - A String parameter that provides details or the reason for the exception occurrence.
 */
public class FullPlayListException  extends Exception
{
	public FullPlayListException(String message)
	{
		super(message);
	}
}
