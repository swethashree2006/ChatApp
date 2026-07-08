package chatApp;

import java.util.ArrayList;

public class User {
	
	private String username;
	private int id;
	private static int idCounter = 100;
	private ArrayList<Message> inbox = new ArrayList<>();
	private ArrayList<Message> sentMessages = new ArrayList<>();
	private boolean loggedIn = false;
	
	User(String username){
		this.username = username;
		this.id = generateId();
	}

    public void login() {
    	loggedIn = true;
        System.out.println(username + " logged in ✅");
    }

    public void logout() {
        loggedIn = false;
        System.out.println(username + " logged out ✅");
    }
    
    public boolean isLogin() {
    	return loggedIn;
    }

	private int generateId() {
		return idCounter++;
	}

	public String getName() {
		return username;
	}
	
	public int getId() {
		return id;
	}	
	
	public void sendMessage(User receiver, String text) {
	    Message msg = new Message(this, receiver, text, java.time.LocalTime.now());
	    sentMessages.add(msg);
	    receiver.ReceiveMessage(msg);
	    System.out.println("From: " + this.username);
	    System.out.println("To: " + receiver.getName());
	    System.out.println("Message: " + text);
	    System.out.println("Message Sent ✅\n");
	}

	
	public void ReceiveMessage(Message msg) {
		inbox.add(msg);
	}
	
	public void viewInbox() {
		if(inbox.size()!=0) {
			System.out.println("Inbox: ");
			for(Message m : inbox) {
				System.out.println("From: "+m.getSender().getName()+" - "+"\""+m.getText()+"\" at "+m.getTimestamp());
			}
		}
		else {
			System.out.println("Inbox is empty.");
		}	
	}
	
	public void sentMessages() {
		if(sentMessages.size()!=0) {
			System.out.println("Message Sent: ");
			for(Message m : sentMessages) {
				System.out.println("To: "+m.getReceiver().getName()+" - "+"\""+m.getText()+"\" at "+m.getTimestamp());
			}
		}
		else {
			System.out.println("No messages sent.");
		}	
	}
	
}
