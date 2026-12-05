public class countnoofdigit {
    public static void main(String[] args) {

        // count no of digit
        int digit = 665559989;
        int res = 0;

        while (digit > 0) {
            digit = digit / 10;
            res++;
        }
        System.out.println(res);
    }
}
