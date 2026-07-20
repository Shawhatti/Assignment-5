/*
 * Class: CMSC203
 * Instructor:Grigoriy Grinberg
 * Description: Reads sales data files and writes summary results.
 * Due:07/20/2026
 * Platform/compiler: Eclipse
 *
 * I pledge that I have completed the programming
 * assignment independently.
 *
 * Name:Adam Shawhatti
 */
package application;

import java.io.*;
import java.util.*;

public class SalesFileIO {

    /**
     * Reads sales data from a file and stores it in a ragged 2D array.
     */
    public static double[][] readSalesData(String filename) throws FileNotFoundException {

        ArrayList<double[]> rows = new ArrayList<>();

        Scanner file = new Scanner(new File(filename));

        while (file.hasNextLine()) {

            String line = file.nextLine().trim();

            // Ignore blank lines
            if (line.isEmpty()) {
                continue;
            }

            // Split on any whitespace (spaces or tabs)
            String[] tokens = line.split("\\s+");

            double[] row = new double[tokens.length];

            for (int i = 0; i < tokens.length; i++) {
                row[i] = Double.parseDouble(tokens[i]);
            }

            rows.add(row);
        }

        file.close();

        double[][] data = new double[rows.size()][];

        for (int i = 0; i < rows.size(); i++) {
            data[i] = rows.get(i);
        }

        return data;
    }


    /**
     * Writes sales totals and statistics to an output file.
     */
    public static void writeSummary(String filename, double[][] data) throws IOException {

        PrintWriter out = new PrintWriter(filename);

        out.printf("Total sales: %.2f%n",
                SalesDataUtility.getTotal(data));

        out.printf("Average sale: %.2f%n",
                SalesDataUtility.getAverage(data));

        for (int i = 0; i < data.length; i++) {

            out.printf("Row %d total: %.2f%n",
                    i,
                    SalesDataUtility.getRowTotal(data, i));

        }

        int maxColumns = 0;

        for (double[] row : data) {

            if (row.length > maxColumns)
                maxColumns = row.length;

        }

        for (int c = 0; c < maxColumns; c++) {

            out.printf("Column %d total: %.2f%n",
                    c,
                    SalesDataUtility.getColumnTotal(data, c));

        }

        out.printf("Highest Sale: %.2f%n",
                SalesDataUtility.getHighestInArray(data));

        out.printf("Lowest Sale: %.2f%n",
                SalesDataUtility.getLowestInArray(data));

        out.close();

    }

}