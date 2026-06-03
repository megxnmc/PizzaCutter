// MEM
// 2026-06-03
//
// Description: This program calculates and displays the number of slices and slice size
// to cut a pizza based on the diameter.
// The program also asks the user for numeric input of the pizza diameter.

// Import Text Scanner
import java.util.Scanner;


public class PizzaCutter {
  static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    // Declare Variables
    double diameter;
    boolean validInput = false;

    // Loop until the user enters a valid diameter
    do {
      System.out.print("Please enter the diameter of your pizza: ");
      diameter = input.nextDouble();

      if (diameter >= 6 && diameter <= 24) {
        validInput = true;
      } else {
        System.out.println("Error: Pizza must have a diameter in the range of 6\" to 24\"! Please try again.");
      }
    } while (!validInput);
  }
}
