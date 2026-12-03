import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * This program reads pairs of integers (term number and expected Fibonacci
 * value) from input.txt, calculates the Fibonacci term recursively, compares
 * it to the expected value, and writes the results to output.txt.
 *
 * @author  Yoma Ozoh
 * @version 1.0
 * @since   2026-12-02
 */
// Defines the main Fibonacci utility class
public final class Fibonacci {

    /**
     * Private constructor to prevent instantiation of utility class.
     *
     * @throws IllegalStateException if called.
     */
    // Prevents anyone from creating an object of this class
    private Fibonacci() {
        // Throws an error if instantiated
        throw new IllegalStateException("Utility class");
    // Ends the private constructor
    }

    /**
     * Recursively calculates the nth term in the Fibonacci sequence.
     *
     * @param term the non-negative term index in the Fibonacci sequence
     * @return the Fibonacci number at the given term
     */
    // Declares the recursive Fibonacci method
    public static long recFib(final int term) {
        // Checks if the first base case (term 0) is reached
        if (term == 0) {
            // Returns 0 since the 0th Fibonacci term is 0
            return 0;
        // Checks if the second base case  is reached
        } else if (term == 1) {
            // Returns 1 since the 1st Fibonacci term is 1
            return 1;
        // Runs when the term is greater than 1
        } else {
            // Returns the sum of the two preceding Fibonacci terms
            return recFib(term - 1) + recFib(term - 2);
        }
    }

    /**
     * Main entry point: reads input.txt, verifies Fibonacci values,
     * and writes results or error messages to output.txt.
     *
     * @param args command-line arguments (not used)
     */
    // Starts the main method where execution begins
    public static void main(final String[] args) {
        final File inputFile = new File("input.txt");
        final File outputFile = new File("output.txt");

        // Opens a Scanner to read lines from input.txt
        try (Scanner scanner = new Scanner(inputFile);
             // Opens a PrintWriter to write to output.txt
             PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {

            // Loops if there's another line in input.txt
            while (scanner.hasNextLine()) {
                // Reads the next line and removes spaces
                final String line = scanner.nextLine().trim();

                // Checks if the current line is completely blank
                if (line.isEmpty()) {
                    writer.println("Error: Invalid input."
                    + "Blank line detected.");
                    continue;
                }

                // Splits the line
                final String[] parts = line.split("\\s+");

                // Checks if there are not exactly two items on the line
                if (parts.length != 2) {
                    writer.println(
                        "Error: Invalid input. Please enter two integers "
                        + "(term and expected value)."
                    );
                    continue;
                }

                // try block ir order to  convert both strings to numbers
                try {
                    // Converts the first item into the term integer
                    final int term = Integer.parseInt(parts[0]);
                    // Converts the second item into the long value
                    final long expected = Long.parseLong(parts[1]);

                    // Checks if the term number is negative
                    if (term < 0) {
                        // Writes a negative-term error message to output.txt
                        writer.println(
                            "Error: Term number cannot be negative."
                        );
                    // Runs if the number is 0 or positive
                    } else {
                        // Calls recFib and stores the calculated value
                        final long calculated = recFib(term);
                        // Checks whether the calculated
                        // value matches the expected value
                        final boolean isMatch = calculated == expected;
                        // Writes the comparison result to output.txt
                        writer.println(
                            "Term " + term + ": Calculated = " + calculated
                            + ", Expected = " + expected + " -> Match: "
                             + isMatch
                        );
                    }
                // Catches inputs where if it is not a valid integer
                } catch (NumberFormatException e) {
                    // Starts writing a number-format
                    // error message to output.txt
                    writer.println(
                        "Error: Invalid input. Please enter two integers "
                        + "(term and expected value)."
                    );
                }
            }

            // Prints a confirmation message to the console
            System.out.println("Results Done.");

        // Catches any file reading or writing errors
        } catch (IOException e) {
            // Prints the file error
            System.out.println("Error accessing files");
        }
    }
}
