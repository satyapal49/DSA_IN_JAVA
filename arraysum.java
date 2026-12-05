public class arraysum {
    public static void main(String[] args) {
        int[] arr = {23, 21, 45, 16, 74, 25, 785};
        int sum = 0;
        for(int i : arr){
            sum = sum + i;
        }
        System.out.println(sum);
    }
}
