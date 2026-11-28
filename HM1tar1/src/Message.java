import java.util.Date;
import java.util.ArrayList;

public abstract class Message
{
	protected String sender;
	protected String content;
	protected Date sendDate;
	protected boolean isSpam;
	
	public String getSender()
	{
		return sender;
	}
	public void setSender(String sender)
	{
		if (sender == null || sender.trim().isEmpty())
			throw new IllegalArgumentException("Sender name cannot be empty");
		this.sender = sender;
	}
	
	public String getContent()
	{
		return content;
	}
	public void setContent(String content)
	{
		if (content == null || content.trim().isEmpty())
			throw new IllegalArgumentException("Message content cannot be empty");
		this.content = content;
	}
	
	public Date getSendDate()
	{
		return sendDate;
	}
	
	public boolean getIsSpam()
	{
		return isSpam;
	}
	public void setIsSpam(boolean isSpam)
	{
		this.isSpam = isSpam;
	}
	
	public Message(String sender, String content, Date sendDate, boolean isSpam)   //בנאי מלא 
	{
		setSender(sender);
		setContent(content);
		if (sendDate == null)
			throw new IllegalArgumentException("Send date cannot be null");
		this.sendDate = sendDate;
		setIsSpam(isSpam);
	}
	
	public Message(String sender, String content, boolean isSpam)   // בנאי חלקי
	{
		this(sender, content, new Date(), isSpam);
	}
	
	@Override
	public String toString()
	{
		return "Sender: " + sender + ", Content: " + content + ", Date: " + sendDate + ", Is spam: " + isSpam;
	}
	
	public boolean find(ArrayList<String> words)
	{
		if (words == null)
			return false;
		for(String word : words)
		{
			if (word != null && content.contains(word))
				return true;
		}
		return false;
	}
	
	public boolean isLong()
	{
		return this.content.length() > 300;
	}
	
	public abstract String generatePreview();
	
}
