public class Conditionaltatement {
    public static void main(String[] args) {
        int marks = 89;
        int day = 2;

        if (marks >= 95) {
            System.out.println("Grade A");
        } else if (marks >= 90){
            System.out.println("Grade b");
        } else if (marks >= 85) {
            System.out.println("Grade C");
        } else {
            System.out.println("Grade D");
        }

        switch (day) {
            case 1: {
                System.out.println("Monday");
                break;
            }
            case 2 : {
                System.out.println("Tuesday");
                break;
            }
            case 3 : {
                System.out.println("Wednesday");
                break;
            }
            case 4 : {
                System.out.println("Thursday");
                break;
            }
            default: {
                System.out.println("Invalid Day");
            }
        }
    }
}
