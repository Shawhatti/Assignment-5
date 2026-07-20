/*
 * Class: CMSC203
 * Instructor:Grigoriy Grinberg
 * Description: Runs the console version of the sales processor.
 * Due:07/20/2026
 * Platform/compiler: Eclipse
 *
 * I pledge that I have completed the programming
 * assignment independently.
 *
 * Name:Adam Shawhatti
 */
package application;

import java.util.Scanner;

public class SalesAppDriver {
	  /**
     * Prompts the user for input and output files, then processes sales data.
     */
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        try {

            System.out.print("Enter input filename: ");
            String input = keyboard.nextLine();

            System.out.print("Enter output filename: ");
            String output = keyboard.nextLine();

            double[][] sales = SalesFileIO.readSalesData(input);

            SalesFileIO.writeSummary(output, sales);

            System.out.println("Summary written successfully.");

        }

        catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        keyboard.close();

    }

}