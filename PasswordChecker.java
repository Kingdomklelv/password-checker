import java.util.Scanner;

public class PasswordChecker {
  public static void main(String[] args){

    // PASSWORD CHECKER PROGRAM

    Scanner scanner = new Scanner(System.in);

    boolean keepRunning = true;  // BOOLEAN

    while(keepRunning){
      System.out.print("Enter in your password : ");
      String userPassword = scanner.nextLine();
      System.out.println();
      String correctPassword = "king@123";

      if(userPassword.equals(correctPassword)){
        System.out.println("Your password is " + userPassword);          // LOOP TO KEEP RUNNING THE CODE AS LONG AS USER PASSWORD IS FALSE, IF TRUE THEN BREAK
        System.out.println("You are now logged in");
        break;
      }
      else{
        System.out.println("Incorrect password");
        System.out.println("Password must contain a character, a number and a string");
      }
    }
  }
}