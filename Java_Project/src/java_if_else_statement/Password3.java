package java_if_else_statement;

import java.util.Scanner;

public class Password3 {

	public static void main(String[] args) {
		String username, password;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter username:");//username:user
        username = s.nextLine();
        System.out.print("Enter password:");//password:user
        password = s.nextLine();
        if(username.equals("Yogesh") && password.equals("@1234"))
        {
            System.out.println("Authentication Successful");
        }
        else
        {
            System.out.println("Authentication Failed");
        }

	}

}
