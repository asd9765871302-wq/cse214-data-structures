package hw5;
/**
 * This class represents an email folder and will handle all of the logic for adding and removing emails.
 * It contains the following data values:
 * 
 * recitation: Data Structure Fall 2024
 * 
 **/ 
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;
import java.io.Serializable;

public class Folder implements Serializable
{
	private static final long serialVersionUID=1L;
	private ArrayList<Email> emails;
	private String name;
	private String currentSortingMethod="SD";

	/**
     * Constructor to create a new Folder instance with a given name.
     * Initializes the list of emails as an empty ArrayList and sets the folder's name.
     *
     * @param name The name to be assigned to the folder.
     */
	public Folder(String name)
	{
		this.name=name;
		emails=new ArrayList<>();
	}
	//getter and setter
	/**
     * Getter method for retrieving the list of emails in the folder.
     *
     * @return Returns the ArrayList containing all the emails in the folder.
     */
	public ArrayList<Email> getEmails() 
	{
		return emails;
	}

	/**
     * Setter method for setting the list of emails in the folder.
     *
     * @param emails The ArrayList of emails to be set for the folder.
     */
	public void setEmails(ArrayList<Email> emails) 
	{
		this.emails=emails;
	}
	/**
     * Getter method for retrieving the name of the folder.
     *
     * @return Returns the name of the folder as a string.
     */
	public String getName() 
	{
		return name;
	}
	/**
     * Setter method for setting the name of the folder.
     *
     * @param name The new name to be assigned to the folder.
     */
	public void setName(String name) 
	{
		this.name=name;
	}
	/**
     * Getter method for retrieving the current sorting method applied to the emails in the folder.
     *
     * @return Returns the current sorting method as a string.
     */
	public String getCurrentSortingMethod()
	{
		return currentSortingMethod;
	}
	/**
     * Setter method for setting the current sorting method applied to the emails in the folder.
     *
     * @param currentSortingMethod The new sorting method to be applied, which should be one of the valid sorting method strings (e.g., "SD", "SA", "DA", "DD").
     */
	public void setCurrentSortingMethod(String currentSortingMethod)
	{
		this.currentSortingMethod=currentSortingMethod;
	}
	/**
     * Adds an email to the folder.
     * After adding the email, it sorts the emails in the folder based on the current sorting method.
     * The sorting methods include sorting by subject (ascending or descending) or by date (ascending or descending).
     *
     * @param email The email object to be added to the folder.
     */
	public void addEmail(Email email)
	{
		emails.add(email);
		if(currentSortingMethod.equals("SD"))
		{
			sortBySubjectDescending();
		}
		if(currentSortingMethod.equals("SA"))
		{
			sortBySubjectAscending();
		}
		if(currentSortingMethod.equals("DA"))
		{
			sortByDateAscending();
		}
		if(currentSortingMethod.equals("DD"))
		{
			sortByDateDescending();
		}
	}
	/**
     * Removes an email from the folder at the specified index.
     * Throws an IndexOutOfBoundsException if the provided index is out of range.
     *
     * @param index The index of the email to be removed from the folder.
     * @return Returns the removed email object.
     */
	public Email removeEmail(int index)
	{
		if (index<0||index>=emails.size())
		{
			throw new IndexOutOfBoundsException("The index is out of range. The valid index range is 0 to "+ (emails.size()- 1));
        }

        return emails.remove(index);	
	}
	/**
     * Sorts the emails in the folder in ascending order based on their subjects.
     * If the list of emails is null or empty, the method simply returns without performing any sorting operation.
     * It uses a custom Comparator to compare the subjects of the emails.
     */
   public void sortBySubjectAscending() 
   {
        if (emails==null||emails.isEmpty()) 
        {
            return;
        }

        Comparator<Email> subjectComparator=new Comparator<Email>()
        {
            @Override
            public int compare(Email email1, Email email2)
            {
                return email1.getSubject().compareTo(email2.getSubject());
            }
        };

        Collections.sort(emails, subjectComparator);
    }
   /**
    * Sorts the emails in the folder in descending order based on their subjects.
    * If the list of emails is null or empty, the method simply returns without performing any sorting operation.
    * It uses a custom Comparator to compare the subjects of the emails.
    */
	public void sortBySubjectDescending()
	{
		 if (emails==null||emails.isEmpty()) 
	     {
	        return;
	     }
		 
	    Comparator<Email> subjectComparator=new Comparator<Email>()
	    {
	        @Override
	        public int compare(Email email1, Email email2) 
	        {
	            return email2.getSubject().compareTo(email1.getSubject());
	        }
	    };

        Collections.sort(emails, subjectComparator);
	}
	/**
     * Sorts the emails in the folder in ascending order based on their timestamps.
     * If the list of emails is null or empty, the method simply returns without performing any sorting operation.
     * It uses a custom Comparator to compare the timestamps of the emails.
     */
	public void sortByDateAscending()
	{
        if (emails==null||emails.isEmpty()) 
        {
            return;
        }

        
        Comparator<Email> dateComparator=new Comparator<Email>() 
        {
            @Override
            public int compare(Email email1, Email email2)
            {
                return email1.getTimestamp().compareTo(email2.getTimestamp());
            }
        };

        
        Collections.sort(emails, dateComparator);
    }
	/**
     * Sorts the emails in the folder in descending order based on their timestamps.
     * If the list of emails is null or empty, the method simply returns without performing any sorting operation.
     * It uses a custom Comparator to compare the timestamps of the emails.
     */
	public void sortByDateDescending()
	{
		if (emails==null||emails.isEmpty()) 
        {
            return;
        }

        
        Comparator<Email> dateComparator=new Comparator<Email>() 
        {
            @Override
            public int compare(Email email1, Email email2)
            {
                return email2.getTimestamp().compareTo(email1.getTimestamp());
            }
        };

        
        Collections.sort(emails, dateComparator);
	}

	
}
