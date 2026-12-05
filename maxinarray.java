public class maxinarray {
    public static void main(String[] args) {
        int[] arr = {23, 21, 45, 16, 74, 25, 785};
        int res = Integer.MIN_VALUE;
        for (int i = 0; i <= arr.length -1; i++){
            if(arr[i] > res){
                res = arr[i];
            }
        }
        System.out.println(res);
    }
}
