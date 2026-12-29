package hw2;
/**
 * ItemList contains
 * references to the head and tail of a list of ItemInfoNode nodes.
 * 
 * recitation: Data Structure Fall 2024
 * 
 * @param head -the head of the list
 * @param tail -the tail of the list
 * @param current-the current node of the list
 **/ 
public class ItemList 
{
	private ItemInfoNode head;
	private ItemInfoNode tail;
	private ItemInfoNode current;
	// Constructor
	public ItemList()
	{
		this.head=null;
		this.tail=null;
		this.current=null;
	}
	/**  
     *Inserts the info into the list in its correct position based on its rfidTagNumber.
     *@param name -the name of item
     *@param rfidTag -the rfid tag of item
     *@param price -the price of item
     *@param initPosition-the original location of item
     *@TimeComplexity O(n) This is because we may need to traverse the entire linked list 
     *to find the insertion position.
     */ 
	public void insertInfo(String name, String rfidTag, double price, String initPosition)
	{
		//Create a node
		ItemInfo info=new ItemInfo();
		info.setName(name);
		info.setPrice(price);
		info.setOriginalLocation(initPosition);
		info.setRfidTagNumber(rfidTag);
		ItemInfoNode newNode=new ItemInfoNode();
		newNode.setInfo(info);
		//Determine whether the node is empty.
		if(head==null)
		{
			head=newNode;
			tail=newNode;
			current=newNode;
		}
		else 
		{
			current=head;
			//Finding the Node Insertion Position
			while(current!= null&&current.getInfo().getRfidTagNumber().compareTo(newNode.getInfo().getRfidTagNumber())<=0)
			{
				current=current.getNext();
			}
			//There are three cases in which a node can be inserted.
			if(current==head)
			{
				newNode.setNext(head);
				head=newNode;
			}
			else if(current==null)
			{
				newNode.setPrev(tail);
				tail.setNext(newNode);
				tail=newNode;
			}
			else 
			{
				ItemInfoNode preNode=current.getPrev();
				
				newNode.setNext(current);
				current.setPrev(newNode);
				
				newNode.setPrev(preNode);
				preNode.setNext(newNode);
				
				if(current.getNext()==null)
				{
					tail=current;
				}
			}
			
		}
	}
	/**  
     *This method is used to remove nodes.
     *@param removeNode -The target node to be removed
     *@TimeComplexity O(1) The node that needs to be removed is given directly
     */ 
	public void removeNode(ItemInfoNode removeNode)
	{
		//isEmpty
		if(removeNode==null)
		{
			return;
		}
		ItemInfoNode prevNode=removeNode.getPrev();
		ItemInfoNode nextNode=removeNode.getNext();
		//removing
		if(prevNode==null)
		{
			head=nextNode;
		}else
		{
			if (nextNode!=null) 
			{  
				prevNode.setNext(nextNode); 
				nextNode.setPrev(prevNode);  
			} 
			else 
			{   
				tail=prevNode;  
			} 
		}	
	}
	/**  
     *Removes all nodes in the list that have current location listed as "out" 
     *and displays a list of all items that have been removed in this fashion.
     *@TimeComplexity O(n) This is because we may need to traverse the entire linked list 
     *to find the insertion position. 
     */ 
	public void removeAllPurchased()
	{
		current=head;
		System.out.println("                               Original        Current"); 
		System.out.println("Item Name         RFID         Location        Location     Price"); 
		System.out.println("---------       ---------     ---------        ---------   ------"); 
		//Traverse the linked list while it is not empty and search for the target.
		while(current!=null)
		{
			if(current.getInfo().getCurrentLocation().equals("out"))
			{
				System.out.printf("%-15s %-13s %-16s %-11s %-8s%n",  
	                    current.getInfo().getName(),  
	                    current.getInfo().getRfidTagNumber(),  
	                    current.getInfo().getOriginalLocation(),  
	                    current.getInfo().getCurrentLocation(),  
	                    current.getInfo().getPrice()); 
				ItemInfoNode nextNode=current.getNext();
				removeNode(current);
				current=nextNode;
			}
			else
			{
				current=current.getNext();
			}
			
		}
	}
	/**  
     *Moves an item with a given rfidTagNumber from a source location to a dest location.
     *
     *Throws an IllegalArgumentException  
     *if dest is of an invalid format (that it is not a cart, shelf, or "out") 
     *and also if source is equal to "out"
     *
     *@param rfidTag -the rfid of the item
     *@param source -the current location of the item
     *@param dest -The dest location of the item
     *@return isItemFound -It indicates whether the move was successful.
     *@throws IllegalArgumentException
     *if dest is of an invalid format (that it is not a cart, shelf, or "out") 
     *and also if source is equal to "out"
     *@TimeComplexity O(n) This is because we may need to traverse the entire linked list 
     *to find the insertion position.
     */ 
	public boolean moveItem(String rfidTag, String source, String dest) throws IllegalArgumentException
	{  
		//Determine whether the position meets the criteria. If it does not, throw an exception.
        if ("out".equals(source)) 
        {  
            throw new IllegalArgumentException("Cannot move an item that is already marked as 'out'.");  
        }  
        if ("out".equals(dest))
        {  
            throw new IllegalArgumentException("Invalid destination location: " + dest);  
        } 
        current=head;  
        //The initial value of the return value is false, and it becomes true if the move is successful.
        boolean isItemFound=false; 
        //Traverse the linked list while it is not empty and search for the target.
        while (current!=null)
        {  
            ItemInfo itemInfo=current.getInfo();  
            if (rfidTag.equals(itemInfo.getRfidTagNumber())&&source.equals(itemInfo.getCurrentLocation()))
            {  
                itemInfo.setCurrentLocation(dest);  
                isItemFound=true;  
                break; 
            } 
            current=current.getNext();  
        } 
        //Print a message indicating that the print job did not complete successfully.
        if(!isItemFound)
        {
        	System.out.println("The product cannot be found.");
        }
        return isItemFound;  
    }  
	/**  
     *Prints a neatly formatted list of all items currently in the list.
     *@TimeComplexity O(n) This is because we may need to traverse the entire linked list 
     *to find the insertion position.
     */ 
	public void printAll()
	{
		System.out.println("                               Original        Current"); 
		System.out.println("Item Name         RFID         Location        Location     Price"); 
		System.out.println("---------       ---------     ---------        ---------   ------");  
        current=head;  
        //Traverse the linked list and print
        while (current!=null) 
        {  
        	System.out.printf("%-15s %-13s %-16s %-11s %-8s%n",  
                    current.getInfo().getName(),  
                    current.getInfo().getRfidTagNumber(),  
                    current.getInfo().getOriginalLocation(),  
                    current.getInfo().getCurrentLocation(),  
                    current.getInfo().getPrice()); 
        	current=current.getNext();  
        } 
    }  
	/**  
     *Prints a neatly formatted list of all items in a specified current location. 
     *@param location-print by this location
     *@TimeComplexity O(n) This is because we may need to traverse the entire linked list 
     *to find the insertion position.
     */ 
	public void printByLocation(String location)
	{
		System.out.println("                               Original        Current"); 
		System.out.println("Item Name         RFID         Location        Location     Price"); 
		System.out.println("---------       ---------     ---------        ---------   ------"); 
        current=head;
        while (current!=null) 
        {  
        	if(current.getInfo().getCurrentLocation().equals(location))
        	{
        		System.out.printf("%-15s %-13s %-16s %-11s %-8s%n",  
                    current.getInfo().getName(),  
                    current.getInfo().getRfidTagNumber(),  
                    current.getInfo().getOriginalLocation(),  
                    current.getInfo().getCurrentLocation(),  
                    current.getInfo().getPrice()); 
        	}
        	current=current.getNext(); 
        }    
    } 
	/**  
     *Take every item that is currently in the store and on the wrong shelf and places it 
     *back where it belongs (its original location). 
     *@TimeComplexity O(n) This is because we may need to traverse the entire linked list 
     *to find the insertion position.
     */ 
	public void cleanStore()
	{
		
		System.out.println("                               Original        Current"); 
		System.out.println("Item Name         RFID         Location        Location     Price"); 
		System.out.println("---------       ---------     ---------        ---------   ------");  
        current=head;
        while (current!=null) 
        {  
        	if(current.getInfo().getCurrentLocation().startsWith("s")&&
        			!(current.getInfo().getOriginalLocation().equals(current.getInfo().getCurrentLocation())))
        	{
        		System.out.printf("%-15s %-13s %-16s %-11s %-8s%n",  
                    current.getInfo().getName(),  
                    current.getInfo().getRfidTagNumber(),  
                    current.getInfo().getOriginalLocation(),  
                    current.getInfo().getCurrentLocation(),  
                    current.getInfo().getPrice());
        			current.getInfo().setCurrentLocation(current.getInfo().getOriginalLocation());
        	}
        	current=current.getNext();  
        }  
            
	}
	/**  
     *Goes through a given cart and checks out each item (changes its location to "out").
     *@TimeComplexity O(n) This is because we may need to traverse the entire linked list 
     *to find the insertion position. 
     */ 
	public double cheakOut(String cartNumber) throws IllegalArgumentException
	{
		double allprice=0.0;
		System.out.println("                               Original        Current"); 
		System.out.println("Item Name         RFID         Location        Location     Price"); 
		System.out.println("---------       ---------     ---------        ---------   ------");  
		current= head;
		while (current != null) 
		{
			if (!cartNumber.matches("^c[0-9]{3}$"))
			{  
				throw new IllegalArgumentException("An empty shopping cart");  
		    } 
			if(current.getInfo().getCurrentLocation().equals(cartNumber))
			{	
				System.out.printf("%-15s %-13s %-16s %-11s %-8s%n", 
	                    current.getInfo().getName(),  
	                    current.getInfo().getRfidTagNumber(),  
	                    current.getInfo().getOriginalLocation(),  
	                    current.getInfo().getCurrentLocation(),  
	                    current.getInfo().getPrice());
	        			current.getInfo().setCurrentLocation(current.getInfo().getOriginalLocation());
	        	current.getInfo().setCurrentLocation("out");
	        	allprice+=current.getInfo().getPrice();
			}
			current=current.getNext();
		}
		
		return allprice;
	}
	/**  
     *Print according to rfid tag
     *@param rfidTag-print by this tag
     *@TimeComplexity O(n) This is because we may need to traverse the entire linked list 
     *to find the insertion position.
     */ 
	public void printByRfidTag(String rfidTag)
	{
		System.out.println("                               Original        Current"); 
		System.out.println("Item Name         RFID         Location        Location     Price"); 
		System.out.println("---------       ---------     ---------        ---------   ------"); 
        current=head;
        while (current!=null) 
        {  
        	if(current.getInfo().getRfidTagNumber().equals(rfidTag))
        	{
        		System.out.printf("%-15s %-13s %-16s %-11s %-8s%n",  
                    current.getInfo().getName(),  
                    current.getInfo().getRfidTagNumber(),  
                    current.getInfo().getOriginalLocation(),  
                    current.getInfo().getCurrentLocation(),  
                    current.getInfo().getPrice()); 
        	}
        	current=current.getNext(); 
        }  
             
    } 
}
	
	



