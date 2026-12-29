package hw4;
/**
 * TreeNode stores the data in each node.
 * 
 * recitation: Data Structure Fall 2024
 * 
 * @param left -Three references to other TreeNodes. Left, Middle, Right
 * @param middle -Three references to other TreeNodes. Left, Middle, Right
 * @param right -Three references to other TreeNodes. Left, Middle, Right
 * @param label -The "name" of this TreeNode. 
 * @param message -The message will be displayed to the screen.
 * @param prompt -The prompt will be displayed to the screen as a possible answer to a question.
 * @param leftResult -The result of traversal
 * @param rightResult -The result of traversal
 * @param middleResult -The result of traversal
 **/ 
public class TreeNode 
{                  
    private TreeNode left;
    private TreeNode middle;
    private TreeNode right;
  
    private String label;
    private String message;
    private String prompt;
    
    private TreeNode leftResult;
    private TreeNode rightResult;
    private TreeNode middleResult;
   
    /**  
     * Constructor
     */ 
    public TreeNode(String label, String message, String prompt)
    {
        this.label=label;
        this.message=message;
        this.prompt=prompt;
    }
    //getter and setter
    /**
     * Gets the left child of the node.
     *
     * @return The left child node.
     */
    public TreeNode getLeft()
    {
        return left;
    }
    /**
     * Sets the left child of the node.
     *
     * @param left The left child node to set.
     */
    public void setLeft(TreeNode left)
    {
        this.left=left;
    }
    /**
     * Gets the middle child of the node. This is not typical in standard binary trees,
     * but may be used in specific tree structures.
     *
     * @return The middle child node.
     */
    public TreeNode getMiddle()
    {
        return middle;
    }
 
    /**
     * Sets the middle child of the node.
     *
     * @param middle The middle child node to set.
     */
    public void setMiddle(TreeNode middle)
    {
        this.middle=middle;
    }
 
    /**
     * Gets the right child of the node.
     *
     * @return The right child node.
     */
    public TreeNode getRight()
    {
        return right;
    }
 
    /**
     * Sets the right child of the node.
     *
     * @param right The right child node to set.
     */
    public void setRight(TreeNode right)
    {
        this.right=right;
    }
 
    /**
     * Gets the label of the node.
     *
     * @return The label of the node.
     */
    public String getLabel()
    {
        return label;
    }
 
    /**
     * Sets the label of the node.
     *
     * @param label The label to set for the node.
     */
    public void setLabel(String label)
    {
        this.label=label;
    }
 
    /**
     * Gets the message associated with the node.
     *
     * @return The message associated with the node.
     */
    public String getMessage()
    {
        return message;
    }
 
    /**
     * Sets the message associated with the node.
     *
     * @param message The message to set for the node.
     */
    public void setMessage(String message)
    {
        this.message=message;
    }
 
    /**
     * Gets the prompt associated with the node.
     *
     * @return The prompt associated with the node.
     */
    public String getPrompt()
    {
        return prompt;
    }
 
    /**
     * Sets the prompt associated with the node.
     *
     * @param prompt The prompt to set for the node.
     */
    public void setPrompt(String prompt)
    {
        this.prompt=prompt;
    }
    /**
     * Checks if the current node is a leaf node. A leaf node is defined as a node that has no children (left, middle, or right).
     *
     * @return true if the node is a leaf, false otherwise.
     */
    public boolean isLeaf()
    {
    	boolean isleaf=false;
        if (this.left==null&&this.middle==null&&this.right==null)
        {
        	isleaf=true;
        }
        return isleaf;
    }
    /**
     * Performs a preorderPrint traversal print of the current node and all its descendants.
     * preorderPrint traversal visits the node itself before recursively visiting its children.
     */
    public void preorderPrint()
    {
    	System.out.println("label:"+this.label);
    	System.out.println("prompt:"+this.prompt);
    	System.out.println("message:"+this.message+"\n");
    	
		if (left!=null)
			left.preorderPrint();
		if (middle!=null)
			middle.preorderPrint();
		if (right!=null)
			right.preorderPrint();
		
    }
    /**
     * Finds and returns a reference to the first node with the specified label using a preGetNodeReference traversal.
     * preGetNodeReference traversal visits the node itself before recursively visiting its children.
     *
     * @param label The label to search for.
     * @return A reference to the first node with the specified label, or null if no such node is found.
     */
    public TreeNode preGetNodeReference(String label)
    {
    	
    	if (this.label.trim().equals(label.trim()))
    	{
    	    return this;
    	}
		if (left!=null)
			leftResult=left.preGetNodeReference(label);
		if (middle!=null)
			middleResult=middle.preGetNodeReference(label);
		if (right!=null)
			rightResult=right.preGetNodeReference(label);
		
	    if (leftResult!=null)
	        return leftResult;
	    if (middleResult!=null)
	        return middleResult;
	    if (rightResult!=null)
	        return rightResult;
		
		return null;
    }
}
