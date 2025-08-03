import java.util.Scanner;
import java.lang.Math;

public class ArmstrongNumber {

    static boolean isArmstrongNumber(int num) {
        int originalNumber = num;
        int numberOfdigits = String.valueOf(num).length();
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum = sum + Math.pow(digit, numberOfdigits);
            num = num / 10;
        }
        return sum == originalNumber;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();

        if (isArmstrongNumber(num)) {
            System.out.println("This number is an Armstrong Number");

        } else {
            System.out.println("This number is not an Armstrong Number");
        }
    }
}