public class StringTest {
    public static void main(String[] args) {
        String name = "  Satyapal raj  ";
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
        System.out.println(name.contains("raj")); // true because the string contains the substring "raj"
        System.out.println(name.startsWith("Saty")); // true because the string starts with the substring "Saty"
        System.out.println(name.endsWith("raj")); // true because the string ends with the substring "raj"
        System.out.println(name.indexOf("raj")); // returns the index of the first occurrence of the substring "raj" in the string
        System.out.println(name.lastIndexOf("raj")); // returns the index of the last occurrence of the substring "raj" in the string
        System.out.println(name.replace("raj", "R")); // replaces the substring "raj" with "R" in the string
        System.out.println(name.toUpperCase()); // converts the string to uppercase
        System.out.println(name.toLowerCase()); // converts the string to lowercase
        System.out.println(name.trim()); // removes the leading and trailing spaces from the string
        System.out.println(name.hashCode()); // false because the string is not empty
        int n = 10;
        String nStr = String.valueOf(n); // converts the integer to a string
        System.out.println(nStr); // prints the string representation of the integer
    }
}
 