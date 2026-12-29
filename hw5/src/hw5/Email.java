package hw5;
/**
 *This class will contain the following information about each email.
 * 
 * recitation: Data Structure Fall 2024
 * 
 **/ 
import java.util.GregorianCalendar;
import java.io.Serializable;

public class Email implements Serializable 
{
	
	private static final long serialVersionUID=1L;
	private String to;
	private String cc;
	private String bcc;
	private String subject;
	private String body;
	private GregorianCalendar timestamp;
	/**
     * Default constructor for creating an `Email` object.
     * When created, it initializes the `timestamp` to the current time by creating a new `GregorianCalendar` instance.
    */
	public Email()
	{
		this.timestamp=new GregorianCalendar();
	}
	 /**
     * Get the recipient's address.
     *
     * @return Returns the recipient's address string.
     */
	public String getTo()
	{
		return to;
	}
	/**
     * Set the recipient's address.
     *
     * @param to The recipient's address string to be set.
     */
	public void setTo(String to) 
	{
		this.to=to;
	}
	/**
     * Get the carbon copy (CC) address.
     *
     * @return Returns the CC address string.
     */
	public String getCc() 
	{
		return cc;
	}
	/**
     * Set the carbon copy (CC) address.
     *
     * @param cc The CC address string to be set.
     */
	public void setCc(String cc) 
	{
		this.cc=cc;
	}  
	/**
    * Get the blind carbon copy (BCC) address.
    *
    * @return Returns the BCC address string.
    */
	
	public String getBcc()
	{
		return bcc;
	}
	 /**
	 * Set the blind carbon copy (BCC) address.
	 *
	 * @param bcc The BCC address string to be set.
	 */
	public void setBcc(String bcc)
	{
		this.bcc=bcc;
	}
	/**
     * Get the subject of the email.
     *
     * @return Returns the subject string of the email.
     */
	public String getSubject() 
	{
		return subject;
	}
	/**
     * Set the subject of the email.
     *
     * @param subject The subject string to be set.
     */
	public void setSubject(String subject) 
	{
		this.subject=subject;
	}
	/**
     * Get the body of the email.
     *
     * @return Returns the body string of the email.
     */
	public String getBody()
	{
		return body;
	}
	/**
     * Set the body of the email.
     *
     * @param body The body string to be set.
     */
	public void setBody(String body)
	{
		this.body=body;
	}
	/**
     * Get the timestamp of the email in a formatted string.
     * The format is "year.month.day hour:minute:second".
     *
     * @return Returns the formatted timestamp string of the email.
     */
	public String getTimestamp()
	{
		int year=timestamp.get(GregorianCalendar.YEAR);
        int month=timestamp.get(GregorianCalendar.MONTH);
        int day=timestamp.get(GregorianCalendar.DAY_OF_MONTH);
        int hour=timestamp.get(GregorianCalendar.HOUR_OF_DAY);
        int minute=timestamp.get(GregorianCalendar.MINUTE);
        int second=timestamp.get(GregorianCalendar.SECOND);
        return year + "." + (month + 1)+ "." + day + " " + hour + ":" + minute + ":" + second;
	}
	/**
     * Set the timestamp of the email.
     *
     * @param timestamp The `GregorianCalendar` object representing the timestamp to be set.
     */
	public void setTimestamp(GregorianCalendar timestamp)
	{
		this.timestamp=timestamp;
	}
	
	
}
