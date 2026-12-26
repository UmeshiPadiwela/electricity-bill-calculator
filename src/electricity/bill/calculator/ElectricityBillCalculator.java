package electricity.bill.calculator;

import java.util.Scanner;
import java.util.InputMismatchException;

public class ElectricityBillCalculator {
    public static double calculateElectricityCharge(double unitsConsumed) {
        double electricityCharge;

        if (unitsConsumed <= 30) {
            electricityCharge = unitsConsumed * 5;
        } else if (unitsConsumed <= 60) {
            electricityCharge = (30 * 5) + ((unitsConsumed - 30) * 8);
        } else if (unitsConsumed <= 100) {
            electricityCharge = (30 * 5) + (30 * 8) + ((unitsConsumed - 60) * 12);
        } else {
            electricityCharge = (30 * 5) + (30 * 8) + (40 * 12) + ((unitsConsumed - 100) * 20);
        }
        return electricityCharge;
    }

    public static void displayBill(String customerName,
            String accountNumber, double unitsConsumed, double electricityCharge, double fixedCharge, double totalBill) {

        System.out.println("\n========== ELECTRICITY BILL ==========");
        System.out.println("Customer Name       : " + customerName);
        System.out.println("Account Number      : " + accountNumber);
        System.out.printf("Units Consumed      : %.2f%n", unitsConsumed);
        System.out.println("--------------------------------------");

        System.out.printf("Electricity Charge  : Rs. %.2f%n", electricityCharge);
        System.out.printf("Fixed Monthly Charge: Rs. %.2f%n", fixedCharge);

        System.out.println("--------------------------------------");
        System.out.printf("TOTAL BILL          : Rs. %.2f%n", totalBill);
        System.out.println("======================================");

        if (unitsConsumed <= 30) {
            System.out.println("Consumption Level: Low");
        } else if (unitsConsumed <= 100) {
            System.out.println("Consumption Level: Medium");
        } else {
            System.out.println("Consumption Level: High");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Customer Name: ");
        String customerName = input.nextLine();
        
        System.out.print("Enter Account Number: ");
        String accountNumber = input.nextLine();

        System.out.print("Enter Electricity Units Consumed: ");

        try {
            double unitsConsumed = input.nextDouble();
            if (unitsConsumed <= 0) {
                System.out.println("Invalid input! Units must be greater than zero.");
            } else {
                double electricityCharge = calculateElectricityCharge(unitsConsumed);
                double fixedCharge = 100;
                double totalBill = electricityCharge + fixedCharge;
                displayBill(customerName, accountNumber, unitsConsumed, electricityCharge, fixedCharge, totalBill );

                System.out.println("\nThank you for using Electricity Bill Calculator!");
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a numeric value.");
        } finally {
            input.close();
        }
    }
}
