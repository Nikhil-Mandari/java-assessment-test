import java.util.Scanner;

public class SumOfDigits {
    public static void main(){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
                int number = sc.nextInt();
                int sum = 0;

                while (number > 0) {
                    int digit = number % 10;
                    sum = sum + digit;
                    number = number / 10;
                }
                System.out.println("Sum of digits = " + sum);
                sc.close();
            }
        }
