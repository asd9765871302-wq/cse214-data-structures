package hw4;
import java.util.Scanner; 
/**
 * Tree class representing a tree structure for storing and managing nodes.
 * Each node can have a left child, a middle child, and a right child.
 * 
 * recitation: Data Structure Fall 2024
 * 
 **/ 
public class Tree
{
	/**
     * The root node of the tree.
     */
	private TreeNode root;
	/**
     * Constructs an empty tree with no root node.
     */
	public Tree()
	{
		this.root=null;
	}
	/**
     * Adds a new node to the tree.
     *
     * @param label     The label of the new node.
     * @param prompt    The prompt displayed to the user for this node.
     * @param message   The message displayed to the user when this node is reached.
     * @param parentLabel The label of the parent node to which the new node should be attached.
     * @return True if the node was successfully added, false otherwise.
     */
	public boolean addNode(String label, String prompt, String message, String parentLabel)
	{
		boolean isBeAdded=false;
		TreeNode newTreeNode =new TreeNode(label, message, prompt);
		//获取父节点
		TreeNode parentTreeNode=getNodeReference(parentLabel);
		//添加节点

	    if (parentTreeNode==null)
	    {
	        if (root==null)
	        {
	            root=newTreeNode;
	            isBeAdded=true;
	        }
	        else 
	        {
	        	isBeAdded=true;
	        }
	    }
		else
		{
			if(parentTreeNode.getLeft()==null)
		    {
				parentTreeNode.setLeft(newTreeNode);
		    }
			else if(parentTreeNode.getMiddle()==null)
			{
				parentTreeNode.setMiddle(newTreeNode);
			}
			else if(parentTreeNode.getRight()==null)
			{
				parentTreeNode.setRight(newTreeNode);
			}
			isBeAdded=true;
		}
	
		return isBeAdded;
	}
	/**
     * Retrieves a reference to the node with the specified label.
     *
     * @param label The label of the node to retrieve.
     * @return A reference to the node with the specified label, or null if the node does not exist.
     */
	public TreeNode getNodeReference(String label)
	{
		
		TreeNode goalNode=null;
		if(root!=null)
		{
			goalNode=root.preGetNodeReference(label);
		}
		
		return goalNode;
	}
	/**
     * Performs a preorder traversal of the tree and prints the nodes' messages.
     */
	public void preorder()
	{
		if(root!=null)
		root.preorderPrint();
	
	}
	/**
     * Starts a conversation session with the user, 
     * allowing them to navigate the tree and view messages.
     */
	public void beginSession()
	{                         
	    TreeNode nowparent=root;
	    boolean  isexit=false;
	    System.out.println(nowparent.getMessage());
	    
		while(!nowparent.isLeaf()&& !isexit)
		{	
			if(nowparent.getLeft()!=null)
			System.out.println("1 "+nowparent.getLeft().getPrompt());
			if(nowparent.getMiddle()!=null)
			System.out.println("2 "+nowparent.getMiddle().getPrompt());
			if(nowparent.getRight()!=null)
			System.out.println("3 "+nowparent.getRight().getPrompt());
			System.out.println("0 Exit Session.");
			System.out.print("Choice>"); 
			
			Scanner scanner=new Scanner(System.in);
			int choice=scanner.nextInt();
			switch(choice)
			{
				case 1:
					if(nowparent.getLeft()!=null)
					nowparent=nowparent.getLeft();
					break;
				case 2:
					if(nowparent.getMiddle()!=null)
					
					nowparent=nowparent.getMiddle();
					break;
				case 3:
					if(nowparent.getRight()!=null)
						
					nowparent=nowparent.getRight();
					break;
				case 0:
					isexit=true;
			}
			if(!isexit)
			System.out.println("\n"+nowparent.getMessage());
		}
	}
}
