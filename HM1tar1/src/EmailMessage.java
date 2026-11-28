import java.util.Date;
import java.util.ArrayList;

public class EmailMessage extends Message implements IDigital
{
	private String subject;
	private ArrayList<File> attachments;
	
	public String getSubject()
	{
		return subject;
	}
	public void setSubject(String subject)
	{
		if (subject == null || subject.trim().isEmpty())
			throw new IllegalArgumentException("Email subject cannot be empty");
		this.subject = subject;
	}
	
	public ArrayList<File> getAttachments() {
		return attachments;
	}
	public void setAttachments(ArrayList<File> attachments)
	{
		if (attachments == null)
			throw new IllegalArgumentException("Attachments list cannot be null");
		this.attachments = attachments;
	}
	
	public EmailMessage(String sender, String content, Date sendDate, boolean isSpam, String subject, ArrayList<File> attachments)
	{
		super(sender, content, sendDate, isSpam);
		setSubject(subject);
		setAttachments(attachments);
	}
	
	public EmailMessage(String sender, String content, boolean isSpam, String subject)
	{
		this(sender, content, new Date(), isSpam, subject, new ArrayList<>());
	}
	
	@Override
	public String toString()
	{
		return super.toString() + ", Subject: " + subject + ", Attachments: " + attachments;
	}
	@Override
	public String generatePreview()
	{
		return "[Email] Subject: " + subject + " | From: " + sender;
	}
	
	@Override
	public String printCommunicationMethod()
	{
		return "Sent via Email Server";
	}
	
	public void addAttachment(File fileToAdd)
	{
		if (fileToAdd == null)
			throw new IllegalArgumentException("File cannot be null");
		attachments.add(fileToAdd);
	}
	
	public void removeAttachment(File fileToRemove) throws AttachmentException
	{
		if (fileToRemove == null || !attachments.remove(fileToRemove)) {
			throw new AttachmentException("This file does not exist in the system.");
		}
	}
}