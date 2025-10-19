/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.groupf.question4_c;

/**
 *
 * @author osama
 */
public class QUESTION4_c {

    public static void main(String[] args) {

        double initialLoad = 10000;
        double chargePercentage = 0.10;
        double callRatePerSecond = 200;
        int callDurationInMinutes = 5;

        double totalCharge = initialLoad * chargePercentage;
        double callDurationInSeconds = callDurationInMinutes * 60;
        double totalCallCharge = callDurationInSeconds * callRatePerSecond;

        double balance = initialLoad - totalCharge - totalCallCharge;

        System.out.println("User's balance: UGX " + balance);
    }
}