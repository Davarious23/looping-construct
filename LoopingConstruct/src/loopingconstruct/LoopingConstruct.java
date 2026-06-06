package loopingconstruct;

import java.util.Scanner;

public class LoopingConstruct {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int count = 0;
        double number;
        double total = 0;
        double max = Double.MIN_VALUE;
        double min = Double.MAX_VALUE;

        while (count < 5) {

            System.out.print("Enter floating-point value " + (count + 1) + ": ");
            number = input.nextDouble();

            total += number;

            if (number > max) {
                max = number;
            }

            if (number < min) {
                min = number;
            }

            count++;
        }

        double average = total / 5;
        double interest = total * 0.20;

        System.out.println("\nResults");
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
        System.out.println("Interest on Total at 20%: " + interest);

        input.close();
    }
}
