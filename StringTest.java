public class StringTest {
    public static void main(String[] args) {
        String name = "Satyapal Raj";
        int length = name.length();
        System.out.println(length);
        char c = name.charAt(name.length() - 1); // getting the last character of the string because the index of the last character is always length - 1
        System.out.println(c); // prints the last character of the string
        String name2 = "Satyapal raj";
        System.out.println(name.equals(name2)); // false because the strings are not identical
        System.out.println(name.equalsIgnoreCase(name2)); // true because it ignores the case of the string

    }
}
 