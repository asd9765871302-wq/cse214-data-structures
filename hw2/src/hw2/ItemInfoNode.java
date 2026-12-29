package hw2;
/**
 * ItemInfoNode contains a reference to an ItemInfo object 
 * as well as to two other ItemInfoNode objects, referred to as prev and next. 
 * 
 * recitation: Data Structure Fall 2024
 * 
 * @param info -ItemInfo object
 * @param prev -ItemInfoNode objects ,referred to as prev.
 * @param next -ItemInfoNode objects ,referred to as next.
 **/ 
public class ItemInfoNode {

	private ItemInfo info;
	private ItemInfoNode prev;
	private ItemInfoNode next;
	//constructor
	public ItemInfoNode()
	{
		this.info=null;
		this.prev=null;
		this.next=null;
	}
	//getter
	/**  
     * Gets the info of the itemNode.  
     *   
     * @return The info of the itemNode.  
     */ 
	public ItemInfo getInfo()
	{
		return this.info;
	}
	/**  
     * Gets the next of the itemNode.  
     *   
     * @return The next of the itemNode.  
     */
	public ItemInfoNode getNext()
	{
		return this.next;
	}
	/**  
     * Gets the prev of the itemNode.  
     *   
     * @return The prev of the itemNode.  
     */
	public ItemInfoNode getPrev()
	{
		return this.prev;
	}
	//setter
	/**  
     * sets the info of the itemNode.  
     *   
     * @param info The info of the itemNode.  
     */
	public void setInfo(ItemInfo info)
	{
		this.info=info;
	}
	/**  
     * sets the next of the itemNode.  
     *   
     * @param next The next of the itemNode.  
     */
	public void setNext(ItemInfoNode next)
	{
		this.next=next;
	}
	/**  
     * sets the prev of the itemNode.  
     *   
     * @param prev The prev of the itemNode.  
     */
	public void setPrev(ItemInfoNode prev)
	{
		this.prev=prev;
	}
}
