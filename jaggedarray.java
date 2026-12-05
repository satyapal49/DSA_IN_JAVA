public class jaggedarray {
    public static void main(String[] args) {
        // Jagged Array
        int[][] arr = {
            {3, 6},
            {6, 45, 78},
            {98, 54}
        };
        for(int i = 0; i< arr.length; i++){
            for(int j = 0; j<arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
