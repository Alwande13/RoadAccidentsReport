/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package roadaccidentsreport;

import java.util.Scanner;

public class RoadAccidentsReport {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int capeTownCars, capeTownBikes;
        int joburgCars, joburgBikes;
        int portElizabethCars, portElizabethBikes;

        try {
            System.out.print("Enter the number of car accidents for Cape Town: ");
            capeTownCars = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter the number of motorbike accidents for Cape Town: ");
            capeTownBikes = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter the number of car accidents for Johannesburg: ");
            joburgCars = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter the number of motorbike accidents for Johannesburg: ");
            joburgBikes = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter the number of car accidents for Port Elizabeth: ");
            portElizabethCars = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter the number of motorbike accidents for Port Elizabeth: ");
            portElizabethBikes = Integer.parseInt(scanner.nextLine());

            // Calculate totals for each city
            int totalCapeTown = capeTownCars + capeTownBikes;
            int totalJoburg = joburgCars + joburgBikes;
            int totalPortElizabeth = portElizabethCars + portElizabethBikes;

            // Display results
            System.out.println("\n***** Road Accident Data Entry *****");
            System.out.println("Cape Town Total Accidents: " + totalCapeTown);
            System.out.println("Johannesburg Total Accidents: " + totalJoburg);
            System.out.println("Port Elizabeth Total Accidents: " + totalPortElizabeth);

            // Determine city with highest accidents
            String highestCity;
            int highestTotal;

            if (totalCapeTown > totalJoburg && totalCapeTown > totalPortElizabeth) {
                highestCity = "Cape Town";
                highestTotal = totalCapeTown;
            } else if (totalJoburg > totalCapeTown && totalJoburg > totalPortElizabeth) {
                highestCity = "Johannesburg";
                highestTotal = totalJoburg;
            } else {
                highestCity = "Port Elizabeth";
                highestTotal = totalPortElizabeth;
            }

            System.out.println("\nCity with highest accidents: " + highestCity + " (" + highestTotal + ")");

        } catch (NumberFormatException e) {
            System.out.println("Please enter numbers only!");
        }

        scanner.close();
    }
}
