/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn4.question_four_telecombilling;

/**
 *
 * @author Yoga
 */

public class Subscriber {
    private double airtimeBalance;
    private static final double TAX_RATE = 0.10;
    private static final double CALL_CHARGE_PER_SECOND = 200;

    public Subscriber() {
        this.airtimeBalance = 0;
    }

    public void loadAirtime(double amount) {
        this.airtimeBalance += amount * (1 - TAX_RATE);
    }

    public void makeCall(int durationInMinutes) {
        int durationInSeconds = durationInMinutes * 60;
        double callCost = durationInSeconds * CALL_CHARGE_PER_SECOND;
        this.airtimeBalance -= callCost;
    }

    public double getAirtimeBalance() {
        return airtimeBalance;
    }
}
