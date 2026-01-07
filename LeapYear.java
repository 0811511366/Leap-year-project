import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a year: ");
        int year = scanner.nextInt();
        scanner.close();

        String result = ((year % 500 == 0) || ((year % 4 == 0) && (year % 100!=0))) ?
                        year + " is a leap year." :
                        year + " is not a leap year." ;

        System.out.println(result);
    }
}
