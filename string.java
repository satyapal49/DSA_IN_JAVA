public class string {
    public static void main(String[] args) {
        String s = new String("ram"); // creating a new string object stored in heap memory
        String t = new String("ram"); // creating another new string object stored in heap memory
        System.out.println(t == s); // what will be the output of this statement? false because both s and t are different objects in heap memory

        String s1 = "ram"; // creating a string literal stored in string pool
        String t1 = "ram"; // creating another string literal stored in string pool
        System.out.println(t1 == s1); // what will be the output of this statement? true because both s1 and t1 are referring to the same string literal in the string pool
    }
}