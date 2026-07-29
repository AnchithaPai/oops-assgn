import java.util.Arrays;
public class ArrayOperations {
public static void main(String[] args) {
int[] numbers = {5, 3, 9, 1, 7};
String[] strings = {"apple", "orange", "banana", "grape", "pear"};
Arrays.sort(numbers);
System.out.println("Sorted numbers array: " + Arrays.toString(numbers));
Arrays.sort(strings);
System.out.println("Sorted strings array: " + Arrays.toString(strings));
int[] numbers2 = {2, 4, 6, 8, 10};
String numbersString = Arrays.toString(numbers2);
System.out.println("Array elements as string: " + numbersString);
int[] arrayToFill = new int[5];
Arrays.fill(arrayToFill, 1, 4, 7);
System.out.println("Array after filling: " + Arrays.toString(arrayToFill));
int[] sourceArray = {1, 2, 3, 4, 5};
int[] destinationArray = new int[sourceArray.length];
System.arraycopy(sourceArray, 0, destinationArray, 0, sourceArray.length);
System.out.println("Copied array: " + Arrays.toString(destinationArray));
}
}

