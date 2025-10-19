/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn4.question_four_babyfeeder;

/**
 *
 * @author Yoga
 */
public class BabyFeeder {

    public static void main(String[] args) {
        // Constants
        double cupSize = 0.5; // liters

        // Create Food objects
        Food porridge = new Food("Porridge", 2, 0.5 * cupSize, 45);
        Food milk = new Food("Milk", 2, cupSize, 30);

        // Calculate total times
        int totalPorridgeTime = porridge.calculateTotalTime();
        int totalMilkTime = milk.calculateTotalTime();
        int totalTime = totalPorridgeTime + totalMilkTime;

        // Output
        System.out.println("--- Baby Feeding Schedule ---");
        System.out.println("Total time to finish the " + porridge.getName() + ": " + totalPorridgeTime + " minutes");
        System.out.println("Total time to finish the " + milk.getName() + ": " + totalMilkTime + " minutes");
        System.out.println("Total time to finish both: " + totalTime + " minutes");
    }
}