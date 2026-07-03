// MEM
// 2026-06-03
//
// Description: This program calculates and displays the number of slices and slice size
// to cut a pizza based on the diameter.
// The program also asks the user for numeric input of the pizza diameter.

// Import Text Scanner
import java.util.Scanner;


public class PizzaCutter {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    final int[] DIAMETERS = {8, 12, 14, 16, 20, 24};
    final int[] SLICES = {4, 6, 8, 10, 12, 16};

    // Declare Variables
    double diameter;
    boolean validInput = false;

    // Loop until the user enters a valid diameter
    do {
      System.out.print("Please enter the diameter of your pizza: ");
      while (!input.hasNextDouble()) {
        System.out.println("That's not a valid diameter. Try again.");
        input.next();
      }
      diameter = input.nextDouble();

      if (diameter >= 6 && diameter <= 24) {
        validInput = true;
      } else {
        System.out.println("Error: Pizza must have a diameter in the range of 6\" to 24\" inclusive! Please try again.");
      }
    } while (!validInput);

    // Determine the number of slices based on diameter
    int slices = 16;

    for (int index = 0; index < SLICES.length; index++) {
      if (diameter < DIAMETERS[index]) {
        slices = SLICES[index];
        break;
      }
    }
    /*
    if (diameter < 8) {
      slices = 4;
    } else if (diameter < 12) {
      slices = 6;
    }  else if (diameter < 14) {
      slices = 8;
    } else if (diameter < 16) {
      slices = 10;
    } else if (diameter < 20) {
      slices = 12;
    } else {
      slices = 16;
    }
     */

    // Calculate total pizza area
    double radius = diameter / 2;
    double totalArea = Math.PI * Math.pow(radius, 2);

    // Calculate area per slice
    double areaPerSlice = totalArea / slices;

    // Display results
    System.out.printf("A %.0f\" pizza will yield %d slices. %n", diameter, slices);
    System.out.printf("Each slice will have an area of %.2f square inches.%n", areaPerSlice);

    input.close();
  }
}
