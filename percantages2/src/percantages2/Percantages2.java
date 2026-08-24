/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package percantages2;

/**
 *
 * @author 26060310
 */
import java.util.Scanner;
public class Percantages2 {

    /**
     * @param args the command line arguments
     */
    public static double computePercent(double first, double second) {
        double percent = (first / second) * 100;
        return percent;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        double percent1 = computePercent(num1, num2);
        double percent2 = computePercent(num2, num1);

        System.out.println(num1 + " is " + percent1 + " percent of " + num2);
        System.out.println(num2 + " is " + percent2 + " percent of " + num1);
    }
}
