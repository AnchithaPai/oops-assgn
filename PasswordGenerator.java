import java.util.Scanner;
public class PasswordGenerator {
public static String generatePassword(String firstName, String middleName, String lastName, int age) {
char firstInitial = firstName.charAt(0);
char middleInitial = middleName.charAt(0);
char lastInitial = lastName.charAt(0);
String ageString = String.valueOf(age);
String password = String.valueOf(firstInitial) + middleInitial + lastInitial + ageString;
return password;
}
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
System.out.print("Enter first name: ");
String firstName = scanner.nextLine();
System.out.print("Enter middle name: ");
String middleName = scanner.nextLine();
System.out.print("Enter last name: ");
String lastName = scanner.nextLine();
System.out.print("Enter age: ");
int age = scanner.nextInt();
String password = generatePassword(firstName, middleName, lastName, age);
System.out.println("Generated Password: " + password);
scanner.close();
}
}

