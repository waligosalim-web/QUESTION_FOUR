/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn4.question_four_babyfeeder;

/**
 *
 * @author Yoga
 */

public class Food {
    private String name;
    private double totalAmount; // in liters
    private double amountPerFeeding; // in liters
    private int timePerFeeding; // in minutes

    public Food(String name, double totalAmount, double amountPerFeeding, int timePerFeeding) {
        this.name = name;
        this.totalAmount = totalAmount;
        this.amountPerFeeding = amountPerFeeding;
        this.timePerFeeding = timePerFeeding;
    }

    public int calculateTotalTime() {
        int numberOfFeedings = (int) (this.totalAmount / this.amountPerFeeding);
        return numberOfFeedings * this.timePerFeeding;
    }

    public String getName() {
        return name;
    }
}
