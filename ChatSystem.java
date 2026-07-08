package chatApp;

import java.util.ArrayList;

public class ChatSystem {

	ArrayList<User> users = new ArrayList<>();
	User currentUser;
	
	public void registerUser(User u) {
	    if (getUserByName(u.getName()) != null) {
	        System.out.println("Username already exists. Try another.");
	        return;
	    }
		users.add(u);
		System.out.println("User created with ID: "+u.getId());
	}
	

	public User login(String name) {
	    currentUser = getUserByName(name);
	    return currentUser;
	}
	
	public void logout() {
		currentUser = null;
	}
	
	public boolean userAvailability() {
		if(users.size()==0) {
			return false;
		}
		return true;
	}
	
	public void showAllUsers() {

		int i=1;

		if(userAvailability()) {
			System.out.println("Users of Console ChatApp: ");
			for(User u : users) {
				System.out.println("User "+i+": "+u.getName());
				i++;
			}
		}
		else {
			System.out.println("No Users found");
		}
	}
	
	public User getUserByName(String name) {
		for(User u : users) {
			if(u.getName().equalsIgnoreCase(name)) {
				return u;
			}
		}
		return null;
		
	}
}
