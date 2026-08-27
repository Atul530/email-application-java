package emailApp;

import java.util.Scanner;

public class email {
	private String firstName;
	private String lastName;
	private String password;
	private String department;
	private String email;
	private int mailboxCapacity=500;
	private int defaultPasswordLength=8;
	private String alternateEmail;
	private String companySuffix="yourcompany.com";
	
//	Constructor to receive the firstname and lastname
	public email(String firstName, String lastName) {
		this.firstName=firstName;
		this.lastName=lastName;

		//Call a method asking for department and than return department
		this.department=setDepartment();

		//Call a method that return a random password
		this.password=randomPassword(defaultPasswordLength);
		
		//Combine Element for the email
		email=firstName.toLowerCase()+"."+lastName.toLowerCase()+"@"+department+"."+companySuffix;
	}
//	Ask for	Department
	private String setDepartment() {
		System.out.println("Department Code\n1 for Sales\n2 for Development\n3 for Accounting\n0 for Nothing\nSelect your Department");
		Scanner sc=new Scanner(System.in);
		int deptChoice=sc.nextInt();
		sc.close();
		if(deptChoice==1) return "sales";
		else if(deptChoice==2) return "development";
		else if(deptChoice==3) return "accounting";
		else return "";
	}
//	Generate random password
	private String randomPassword(int length) {
		String passwordSet="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890!@#$%^&*_+=-";
		char[] password=new char[length];
		for(int i=0;i<length;i++) {
			int rand=(int) (Math.random()*passwordSet.length());
			password[i]=passwordSet.charAt(rand);
		}
		return new String(password);
	}
	
// 	Set mailboxCapacity
	public void setMailboxCapacity(int capacity) {
		this.mailboxCapacity=capacity;
	}
	
//	Set alternate Email
	public void setAlternateEmail(String altEmail) {
		this.alternateEmail=altEmail;
	}
	
//	Change Password
	public void changePassword(String password) {
		this.password=password;
	}
	
//	Get MailBoxCapacity
	public int getMailboxCapacity() {
		return mailboxCapacity;
	}
	
//	Get alternate Email
	public String getAlternateEmail() {
		return "Alternate Email: "+alternateEmail;
	}
	
//	get password
	public String getPassword() {
		return password;
	}
	
	public String showDetails() {
		return "DISPLAY NAME: "+firstName+" "+lastName+"\n"+
				"COMPANY MAIL: "+email+"\n"+
				"PASSWORD: "+password+"\n"+
				"MAILBOX CAPACITY: "+mailboxCapacity+"mb\n"+
				"DEPARTMENT: "+department+"\n"+
				"ALTERNATE MAIL: "+alternateEmail;
	}
}
