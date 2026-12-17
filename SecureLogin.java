import java.util.*;

public class SecureLogin{
public static void main(String[] args){
           Scanner sc = new Scanner(System.in);
           String UserName = "Admin";
           String UserPass = "Admin@123";
           int max = 3;
           int attepts = 0;
           boolean  loggedIn = false; 
          while(attepts < max && !loggedIn) {
                  System.out.println("UserName : ");
                  String username = sc.nextLine();
		  System.out.println("Enter Password");
                  String pass = sc.nextLine();
                  if(username.equals(UserName) && pass.equals(UserPass)){
                          loggedIn = true;
                  } else { 
                      System.out.println("!!!!!!!!!!UserName or Password Incorect!!!!!!! :( ");
		      max--;
                      System.out.println("Warning remaining Attepts { " + (max)+" }");
                      
                  }
           }
         if(loggedIn){
            System.out.println("Logged In Sucessfully !! :) ");
 	} else{
            System.out.println("Authentication Falied");
           }
     } 
}