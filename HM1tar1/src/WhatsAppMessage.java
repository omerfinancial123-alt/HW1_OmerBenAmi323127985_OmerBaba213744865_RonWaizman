import java.util.Date;

public class WhatsAppMessage extends Message implements IDigital	//מחלקה נוספת שיצרנו
{
	private String m_type;
	
	public String getM_type()
	{
		return m_type;
	}
	public void setM_type(String m_type) throws InvalidWhatsAppTypeException
	{
		if (m_type == null)
			throw new InvalidWhatsAppTypeException("WhatsApp message type cannot be null.");
		String normalized_m_type = m_type.trim().toLowerCase();
		if (!normalized_m_type.equals("text") && !normalized_m_type.equals("image") && !normalized_m_type.equals("gif") && !normalized_m_type.equals("sticker"))
			throw new InvalidWhatsAppTypeException("WhatsApp message type can be one of the following: text, image, gif or sticker.");
		this.m_type = normalized_m_type;
	}
	
	public WhatsAppMessage(String sender, String content, Date sendDate, boolean isSpan, String m_type) throws InvalidWhatsAppTypeException  //בנאי מלא
	{
		super(sender, content, sendDate, isSpan);
		setM_type(m_type);
	}
	
	public WhatsAppMessage(String sender, String content, boolean isSpan) throws InvalidWhatsAppTypeException	//בנאי חלקי
	{
		this(sender, content, new Date(), isSpan, "text");
	}
	
	@Override
	public String toString()
	{
		return super.toString() + " Message type: " + m_type;
	}
	
	@Override
	public String printCommunicationMethod()
	{
		return "Sent via WhatsApp Server";
	}
	@Override
	public String generatePreview()
	{
		return "[WhatsApp] Message type: " + m_type + " | From: " + sender;
	}
}
