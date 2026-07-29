import java.util.ArrayList;
public class ArrayListOperations {
public static void main(String[] args) {
ArrayList<String> arrayList = new ArrayList<>();
arrayList.add("Apple");
arrayList.add("Banana");
arrayList.add("Orange");
System.out.println("Initial ArrayList: " + arrayList);
arrayList.add(1, "Grapes");
System.out.println("After inserting 'Grapes' at index 1: " + arrayList);
arrayList.set(2, "Mango");
System.out.println("After modifying element at index 2 to 'Mango': " + arrayList);
String elementAtIndex = arrayList.get(0);
System.out.println("Element at index 0: " + elementAtIndex);
arrayList.remove(3);
System.out.println("After removing element at index 3: " + arrayList);
arrayList.clear();
System.out.println("After clearing the ArrayList: " + arrayList);
}
}

