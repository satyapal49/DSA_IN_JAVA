public class LogicalOperator {
    public static void main(String[] args) {
        int marksRam = 33;
        int ramAge = 17;
        System.out.println(ramAge <= 18 && marksRam >= 30); // ram Age is less than 18 & marks greater than 30 thats why result true
        System.out.println(ramAge>=18 && marksRam >=32); // ram Age is not greater than 18 & marks not greater than 32 thats why result false
        System.out.println(ramAge <= 18 || marksRam >= 30); // ram Age is less than 18 & marks greater than 30 thats why result true
        System.out.println(ramAge>=18 || marksRam >=32); // ram Age is not greater than 18 & marks not greater than 32 thats why result false
        System.out.println(!(ramAge <= 18 && marksRam >= 30)); // ram Age is less than 18 & marks greater than 30 thats why result false because we are using not operator
        System.out.println(!(ramAge>=18 && marksRam >=32)); // ram Age is not greater than 18 & marks not greater than 32 thats why result true because we are using not operator
    }
}
