public class StringOperations {
    public static void main(String[] args) {
    String originalString = "Welcome! You Are Practicing Strings Concept";
    String uppercaseString = originalString.toUpperCase();
    System.out.println("Uppercase String: " + uppercaseString);
    String lowercaseString = originalString.toLowerCase();
    System.out.println("Lowercase String: " + lowercaseString);
    int lengthOfString = originalString.length();
    System.out.println("Length of the String: " + lengthOfString);
    int indexOfCourse = originalString.indexOf("Course");
    if (indexOfCourse != -1) {
    System.out.println("Index of 'Course': " + indexOfCourse);
    } else {
    System.out.println("Substring 'Course' not found in the string.");
    }
    }
    }
    
    