/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package percantages;

/**
 *
 * @author 26060310
 */
public class Percantages {

    /**
     * @param args the command line arguments
     */
    
    public static double computePercent(double first, double second) {
        double percent = (first / second) * 100;
        return percent;
    }

     public static void main(String[] args) {

        double num1 = 2.0;
        double num2 = 5.0;

        double percent1 = computePercent(num1, num2);
        double percent2 = computePercent(num2, num1);

        System.out.println(num1 + " is " + percent1 + " percent of " + num2);
        System.out.println(num2 + " is " + percent2 + " percent of " + num1);
    }
}
