import java.util.Scanner;

public class HelloWorld {
public static void main(String[] args) {

System.out.println("Hello, World!");

Scanner scanner = new Scanner(System.in);

System.out.println("Please enter your name:");
String nameString = scanner.nextLine();

System.out.println("What is you favorite food?");
String foodString = scanner.nextLine();

System.out.println("What is your favorite color?");
String colorString = scanner.nextLine();

scanner.close();


System.out.println("Hello," + nameString + "! Your favorite food is " + foodString + ".");
    
    }
}