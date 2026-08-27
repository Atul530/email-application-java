package emailApp;

import java.util.Scanner;

public class emailApp {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter First Name: ");
		String fname=sc.nextLine();
		System.out.println("Enter Last Name: ");
		String lname=sc.nextLine();
		email em1=new email(fname,lname);
		System.out.println(em1.showDetails());
		System.out.println("For More Options Press 1");
		int options=sc.nextInt();
		while(options==1) {
			System.out.println("Select Option: \n1-Change Password \n2-Set Alternate Mail\n3-Set Mail Capacity \n4-Show Details about Account \n5-Exit");
			int UserInput=sc.nextInt();
			sc.nextLine();
			if(UserInput==1) {
				String oldPassword=em1.getPassword();
				System.out.println("Enter old Password: ");
				String op=sc.nextLine();
				if(op.equals(oldPassword)) {
					System.out.println("Enter new Password: ");
					String newPassword=sc.nextLine();
					em1.changePassword(newPassword);
				}
				else {
					System.out.println(oldPassword+" "+op);
					System.out.println(oldPassword.getClass()+" "+op.getClass());
					System.out.println("Authorization Failed");
				}
			}
			else if(UserInput==2) {
				System.out.println("Enter mail: ");
				String mail=sc.nextLine();
				em1.setAlternateEmail(mail);
			}
			else if(UserInput==3) {
				System.out.println("Enter new Capacity: ");
				int capacity=sc.nextInt();
				sc.nextLine();
				em1.setMailboxCapacity(capacity);
			}
			else if(UserInput==4) {
				System.out.println(em1.showDetails());
			}
			else {
				System.out.println("Exiting....");
				break;
			}
		}
		System.out.println("Session End");
		sc.close();
	}
}
