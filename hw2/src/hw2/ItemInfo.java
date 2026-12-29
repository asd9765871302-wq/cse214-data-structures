package hw2;
/**
 * This class (ItemInfo) contains various information 
 * about a specific item that can or has been sold in a given department store.
 * 
 * recitation: Data Structure Fall 2024
 * 
 * @param name -the name of item
 * @param price -the price of price
 * @param originalLocation
 * -a String that encodes the original shelf position of the item.
 * @param currentLocation
 * -a String that represents the location of the item at the current time.
 * @param rfidTagNumber
 * -a String that encodes the radio frequency for scanning the item.
 **/ 
public class ItemInfo {

	private String name;
	double  price;
	private String originalLocation;
	private String currentLocation;
	private String rfidTagNumber;
	//constructor
	public ItemInfo()
	{
		
	}
	//getter
	/**  
     * Gets the name of the item.  
     *   
     * @return The name of the item.  
     */ 
	public String getName()
	{
		return this.name;
	}
	/**  
     * Gets the price of the item.  
     *   
     * @return The price of the item.  
     */ 
	public double getPrice()
	{
		return this.price;
	}
	/**  
     * Gets the original location of the item.  
     *   
     * @return The original location of the item.  
     */ 
	public String getOriginalLocation()
	{
		return this.originalLocation;
	}
	/**  
     * Gets the current location of the item.  
     *   
     * @return The current location of the item.  
     */ 
	public String getCurrentLocation()
	{
		return this.currentLocation;
	}
	/**  
     * Gets the rfidtag of the item.  
     *   
     * @return The rfidtag of the item.  
     */ 
	public String getRfidTagNumber()
	{
		return this.rfidTagNumber;
	}
	//setter
	/**  
     * Sets the name of the item   
     *   
     * @param name-the name of item
     */ 
	public void setName(String name)
	{
		this.name=name;
	}
	/**  
     * Sets the price of the item. 
     * Throws an IllegalArgumentException if the new value is less than 0.  
     *   
     * @param price-the price of the item.  
     * @throws IllegalArgumentException If the new value is less than 0 .  
     */ 
	public void setPrice(double price) throws IllegalArgumentException
	{
		if(price<=0)
		{
			throw new IllegalArgumentException("The price must be greater than zero.");
		}
		this.price=price;
		
	}
	/**  
     * Sets the original location of the item. Let originalLocation equals currentLocation.
     * Throws an IllegalArgumentException if the location is Illegal.
     *   
     * @param originalLocationthe original location of the item.  
     * @throws IllegalArgumentException if the location is Illegal.
     */ 
	public void setOriginalLocation(String originalLocation)
	{
		
		if (originalLocation == null || originalLocation.length() != 6 || !originalLocation.matches("^s[0-9]{5}$"))
		{  
            throw new IllegalArgumentException("The original location must be a string of 6 characters, starting with 's', followed by 5 digits.");  
        }
        this.originalLocation = originalLocation; 
        this.currentLocation = originalLocation; 
	}
	/**  
     * Sets the current location of the item. 
     * Throws an IllegalArgumentException if the location is Illegal.
     *   
     * @param currentLocation-current location of the item.  
     * @throws IllegalArgumentException if the location is Illegal.
     */ 
	public void setCurrentLocation(String currentLocation)
	{
		 if (!(currentLocation.equals("out") || currentLocation.matches("^s[0-9]{5}$") || currentLocation.matches("^c[0-9]{3}$")))
		 {  
	            throw new IllegalArgumentException("The current position must be either \"out\" or a string that starts with \"s\" followed by 5 digits or a string that starts with \"c\" followed by 3 digits.");  
	     }  
	     this.currentLocation = currentLocation;  
	}
	/**  
     * Sets the rfidTagNumber of the item. 
     * Throws an IllegalArgumentException if the rfidTagNumber is Illegal.
     *   
     * @param rfidTagNumber -rfidTag of the item.  
     * @throws IllegalArgumentException if the rfidTagNumberis Illegal.
     */ 
	public void setRfidTagNumber(String rfidTagNumber)  throws IllegalArgumentException
	{
		if (rfidTagNumber == null || rfidTagNumber.length() != 9 || !rfidTagNumber.matches("^[0-9A-Fa-f]+$")) 
		{  
            throw new IllegalArgumentException("The RFID tag number must be a 9-character hexadecimal string.");  
        }  
        this.rfidTagNumber = rfidTagNumber.toUpperCase(); 
	}
}
