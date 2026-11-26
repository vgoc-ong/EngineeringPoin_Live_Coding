/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package engineeringpoint;

import java.util.Scanner;

/**
 *
 * @author GOC-ONG_CPE113
 */
public class EngineeringPoint {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      
         // Constructor for X1 and Y1/Point A
        System.out.print("Enter Point A x-coordinate: ");
        double x1 = input.nextDouble();
        System.out.print("Enter Point A y-coordinate: ");
        double y1 = input.nextDouble();

        // Constructor for X2 and Y2/Point B
        System.out.print("Enter Point B x-coordinate: ");
        double x2 = input.nextDouble();
        System.out.print("Enter Point B y-coordinate: ");
        double y2 = input.nextDouble();

       // Constructor for X3 and Y3/Point C
        System.out.print("Enter Point C x-coordinate: ");
        double x3 = input.nextDouble();
        System.out.print("Enter Point C y-coordinate: ");
        double y3 = input.nextDouble();

       // Initialize the JavaClass using constructor
        EngineeringPoint1 pointA = new EngineeringPoint1(x1, y1);
        EngineeringPoint1 pointB = new EngineeringPoint1(x2, y2);
        EngineeringPoint1 pointC = new EngineeringPoint1(x3, y3);

      //Calculate the Distance and Slopes from different points
        double distanceAB = pointA.calculateDistance(pointB);
        double slopeAB = pointA.calculateSlope(pointB);

        double distanceBC = pointB.calculateDistance(pointC);
        double slopeBC = pointB.calculateSlope(pointC);

        double distanceAC = pointA.calculateDistance(pointC);
        double slopeAC = pointA.calculateSlope(pointC);

   //Print the outputs.
        System.out.println("\n===== ENGINEERING DISTANCE AND SLOPE ANALYZER =====\n");
        System.out.printf("Point A: (%.2f, %.2f)%n", pointA.getX(), pointA.getY());
        System.out.printf("Point B: (%.2f, %.2f)%n", pointB.getX(), pointB.getY());
        System.out.printf("Point C: (%.2f, %.2f)%n%n", pointC.getX(), pointC.getY());

        System.out.printf("Distance (A to B): %.2f units | Slope: %.2f%n", distanceAB, slopeAB);
        System.out.printf("Distance (B to C): %.2f units | Slope: %.2f%n", distanceBC, slopeBC);
        System.out.printf("Distance (A to C): %.2f units | Slope: %.2f%n", distanceAC, slopeAC);

        input.close();
    }
}
