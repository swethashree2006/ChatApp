package chatApp;
import java.time.*;

public class Message {
	private User sender;
	private User receiver;
	private String text;
	private LocalTime timestamp;
	
	public Message(User sender, User receiver, String text, LocalTime timestamp) {
		this.sender = sender;
		this.receiver = receiver;
		this.text = text;
		this.timestamp = timestamp;
	}

	public User getSender() {
		return sender;
	}

	public void setSender(User sender) {
		this.sender = sender;
	}

	public User getReceiver() {
		return receiver;
	}

	public void setReceiver(User receiver) {
		this.receiver = receiver;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public LocalTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalTime timestamp) {
		this.timestamp = timestamp;
	}
	
	
}
