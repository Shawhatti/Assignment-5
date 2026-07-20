/*
 * Class: CMSC203
 * Instructor:Grigoriy Grinberg
 * Description: Calculates sales totals, averages, and highest/lowest values.
 * Due:07/20/2026
 * Platform/compiler: Eclipse
 *
 * I pledge that I have completed the programming
 * assignment independently.
 *
 * Name:Adam Shawhatti
 */
package application;

public class SalesDataUtility {

    /**
     * Calculates the total of all sales in the array.
     */
    public static double getTotal(double[][] data) {
        double total = 0;

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                total += data[i][j];
            }
        }

        return total;
    }

    /**
     * Calculates the average sale value in the array.
     */
    public static double getAverage(double[][] data) {

        double total = 0;
        int count = 0;

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                total += data[i][j];
                count++;
            }
        }

        return total / count;
    }

    /**
     * Calculates the total sales for a specific row.
     */
    public static double getRowTotal(double[][] data, int row) {

        double total = 0;

        for (int i = 0; i < data[row].length; i++) {
            total += data[row][i];
        }

        return total;
    }

    /**
     * Calculates the total sales for a specific column.
     * Skips rows that do not contain that column.
     */
    public static double getColumnTotal(double[][] data, int col) {

        double total = 0;

        for (int i = 0; i < data.length; i++) {

            if (col < data[i].length) {
                total += data[i][col];
            }

        }

        return total;
    }

    /**
     * Finds the highest sale value in a specific row.
     */
    public static double getHighestInRow(double[][] data, int row) {

        double highest = data[row][0];

        for (int i = 1; i < data[row].length; i++) {

            if (data[row][i] > highest) {
                highest = data[row][i];
            }

        }

        return highest;
    }

    /**
     * Finds the lowest sale value in a specific row.
     */
    public static double getLowestInRow(double[][] data, int row) {

        double lowest = data[row][0];

        for (int i = 1; i < data[row].length; i++) {

            if (data[row][i] < lowest) {
                lowest = data[row][i];
            }

        }

        return lowest;
    }

    /**
     * Finds the highest sale value in the entire array.
     */
    public static double getHighestInArray(double[][] data) {

        double highest = data[0][0];

        for (int i = 0; i < data.length; i++) {

            for (int j = 0; j < data[i].length; j++) {

                if (data[i][j] > highest) {
                    highest = data[i][j];
                }

            }

        }

        return highest;
    }

    /**
     * Finds the lowest sale value in the entire array.
     */
    public static double getLowestInArray(double[][] data) {

        double lowest = data[0][0];

        for (int i = 0; i < data.length; i++) {

            for (int j = 0; j < data[i].length; j++) {

                if (data[i][j] < lowest) {
                    lowest = data[i][j];
                }

            }

        }

        return lowest;
    }

}