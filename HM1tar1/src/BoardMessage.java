import java.util.Date;

public class BoardMessage extends Message
{
	private PriorityType priority;
	
	public PriorityType getPriority() {
		return priority;
	}
	
	public void setPriority(PriorityType priority)
	{
		if (priority == null)
			throw new IllegalArgumentException("Priority cannot be null");
		this.priority = priority;
	}
	
	public BoardMessage(String sender, String content, Date sendDate, boolean isSpam, PriorityType priority)
	{
		super(sender, content, sendDate, isSpam);
		setPriority(priority);
	}
	
	public BoardMessage(String sender, String content, boolean isSpam)
	{
		this(sender, content, new Date(), isSpam, PriorityType.REGULAR);
	}

	@Override
	public String toString()
	{
		return super.toString() + ", Priority: " + priority;
	}
	
	@Override
	public String generatePreview()
	{
		int len = Math.min(content.length(), 15);
		return "[Board] " + sender + ": " + content.substring(0, len) + "...";
	}
	
	public void markAsUrgent()
	{
		setPriority(PriorityType.URGENT);
	}
	
}