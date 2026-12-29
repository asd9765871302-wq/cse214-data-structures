package hw3;
import java.util.ArrayList; 
import java.util.NoSuchElementException;
/**
 * RequestQueue must be derived as a subclass of ArrayList from the Java API. 
 * 
 * recitation: Data Structure Fall 2024
 * 
 **/ 
public class RequestQueue<T> extends ArrayList<T> 
{
	private static final long serialVersionUID=-6227845426815573701L;
	/**  
     * construct super()
     */ 
	public RequestQueue()
	{
		super();
	}
	//enqueue
	/**  
	 * Add an element to the queue
     * @param item
     */ 
	public void enqueue(T item)
	{
		this.add(item);
	}
	//dequeue
	/**  
	 * Subtract one element from the queue
     * 
     */ 
	public T dequeue()
	{
		if (this.isEmpty())
		{  
            throw new NoSuchElementException("Queue is empty");  
        }  
		return this.remove(0);
	}
	//size
	/**  
	 * Queue size
     * 
     */ 
	@Override
	public int size()
	{
		return super.size();
	}
	
	@Override
	/**  
	 * Determines whether the queue is empty
     * 
     */ 
	public boolean isEmpty()
	{
		return super.isEmpty();
	}
	
}
