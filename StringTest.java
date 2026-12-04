public class StringTest {
    public static void main(String[] args) {
        String name = "Satyapal raj";
        int length = name.length();
        System.out.println(length);
        char c = name.charAt(name.length() - 1); // getting the last character of the string because the index of the last character is always length - 1
        System.out.println(c); // prints the last character of the string
        String name2 = "Satyapal Raj";
        System.out.println(name.equals(name2)); // false because the strings are not identical
        System.out.println(name.equalsIgnoreCase(name2)); // true because it ignores the case of the string
        System.out.println(name.compareTo(name2)); // returns a positive number because the first string is greater than the second string
        System.out.println(name.compareToIgnoreCase(name2)); // returns a positive number because it ignores the case of the string
        String subname = name.substring(0,8);
        System.out.println(subname); // getting the first 8 characters of the string
}
}
 