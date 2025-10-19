/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn4.question_four_telecombilling;

/**
 *
 * @author Yoga
 */
public class TelecomBilling {

    public static void main(String[] args) {
        // Create a new subscriber
        Subscriber subscriber = new Subscriber();

        // Load airtime
        double loadedAirtime = 10000;
        subscriber.loadAirtime(loadedAirtime);

        System.out.println("--- Telecom Billing System ---");
        System.out.printf("Loaded Airtime: UGX %.2f\n", loadedAirtime);
        System.out.printf("Airtime after 10%% tax: UGX %.2f\n", subscriber.getAirtimeBalance());

        // Make a call
        int callDurationInMinutes = 5;
        subscriber.makeCall(callDurationInMinutes);

        System.out.printf("Call duration: %d minutes\n", callDurationInMinutes);
        System.out.printf("Remaining Balance: UGX %.2f\n", subscriber.getAirtimeBalance());
    }
}