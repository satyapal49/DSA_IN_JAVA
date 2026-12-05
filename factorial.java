public  class factorial {
    public static void main(String[] args) {
        int f = 9;
        int res = 1;
        while (f > 0) {
            res = res * f;
            f--;
        }
        System.out.println(res);
    }
}