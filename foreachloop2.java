public class foreachloop2 {
    public static void main(String[] args) {
        int[] arr = {22, 344, 345, 34, 51, 42, 64};
        for( int i : arr){
            if(i == 343){
                System.out.println("Found");
            }else {
                System.out.println("Not fOund");
                break;
            }
        }
    }
}
