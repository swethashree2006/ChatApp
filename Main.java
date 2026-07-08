package chatApp;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		
		Scanner S = new Scanner(System.in);
		
		int choice;
		ChatSystem chat = new ChatSystem();
		
		do {
			System.out.println("Welcome to Console ChatApp");
			System.out.println("1. Register user\n2.Login\n3. Send message\n4. View inbox\n5.Sent Messages\n6. Show all users\n7. Logout\n8. Exit");
			choice = S.nextInt();
			S.nextLine();
			
		switch(choice) {
		
			case 1:
					System.out.println("Enter username: ");
					String username = S.nextLine();
					User u = new User(username);
					chat.registerUser(u);
					break;
				
			case 2:
					System.out.println("Enter username: ");
					String uname = S.nextLine();
					User user = chat.getUserByName(uname);
					if(user!=null) {
						chat.login(uname);
						user.login();
					}
					else {
						System.out.println("Register to Login.");
					}
					break;
		
			case 3:
				if(chat.currentUser!=null) {
					if(chat.currentUser.isLogin()) {
						System.out.println("Enter the username to whom you want to send message: ");
						String name = S.nextLine();
						if(!chat.currentUser.getName().equalsIgnoreCase(name)) {
							User receiver = chat.getUserByName(name);
							User sender = chat.currentUser;
							if(receiver!=null) {
								System.out.println("Enter the message: ");
								String message = S.nextLine();
								sender.sendMessage(receiver, message);
							}
							else {
								System.out.println("User not found ❌");
							}
						}
						else {
							System.out.println("You can't message to yourself.");
						}
					}
				}
				else {
					System.out.println("Login to continue.");
				}
				break;
				
			case 4:
				if(chat.currentUser!=null) {
					if(chat.currentUser.isLogin()) {
						chat.currentUser.viewInbox();
					}
				}
				else {
					System.out.println("Login to continue.");
				}
				break;
				
			case 5:
				if(chat.currentUser!=null) {
					if(chat.currentUser.isLogin()) {
						chat.currentUser.sentMessages();
					}
				}
				else {
					System.out.println("Login to continue.");
				}
				break;
				
			case 6:
				chat.showAllUsers();
				break;
				
			case 7:
				if(chat.currentUser!=null) {
					chat.currentUser.logout();
					chat.logout();
				}
				else {
					System.out.println("You are not Logged in.");
				}
				break;
				
			case 8:
				System.out.println("Thank you for using our Service.Bye!!");
				break;
				
			default:
				System.out.println("Invalid choice");
			}
		}while(choice!=8);
		
		S.close();

	}

}
