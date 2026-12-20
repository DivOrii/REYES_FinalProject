package hydrostaticbuoyancy;

import java.util.Scanner;

public class MAINfinal {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice;

        System.out.println(" HYDROSTATIC PRESSURE & BUOYANCY CHECKER");

        // User inputs
        System.out.print("\nEnter fluid density (kg/m^3): ");
        double density = input.nextDouble();

        System.out.print("Enter fluid depth (m): ");
        double depth = input.nextDouble();

        System.out.print("Enter displaced fluid volume (m^3): ");
        double volume = input.nextDouble();

        System.out.print("Enter object's mass (kg): ");
        double mass = input.nextDouble();

        System.out.print("Enter atmospheric/reference pressure (Pa): ");
        double pressure = input.nextDouble();

        System.out.print("Enter gravitational acceleration (m/s^2): ");
        double gravity = input.nextDouble();

        // Create object
        HydrostaticBuoyancy solver = new HydrostaticBuoyancy(
                pressure, density, depth, volume, mass, gravity);

        do {

            System.out.println("\n MAIN MENU: ");
            System.out.println("1. Calculate Gauge Pressure");
            System.out.println("2. Calculate Absolute Pressure");
            System.out.println("3. Calculate Buoyant Force");
            System.out.println("4. Calculate Object Weight");
            System.out.println("5. Determine Float or Sink Status");
            System.out.println("6. Display All Results");
            System.out.println("7. Run Depth Simulation");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.printf("Gauge Pressure: %.2f Pa%n",
                            solver.calculateGaugePressure());
                    break;

                case 2:
                    System.out.printf("Absolute Pressure: %.2f Pa%n",
                            solver.calculateAbsolutePressure());
                    break;

                case 3:
                    System.out.printf("Buoyant Force: %.2f N%n",
                            solver.calculateBuoyantForce());
                    break;

                case 4:
                    System.out.printf("Object Weight: %.2f N%n",
                            solver.calculateWeight());
                    break;

                case 5:
                    System.out.println("Object Status: "
                            + solver.determineStatus());
                    break;

                case 6:
                    System.out.println("\n -- ENGINEERING RESULTS -- ");

                    System.out.printf("Gauge Pressure: %.2f Pa%n",
                            solver.calculateGaugePressure());

                    System.out.printf("Absolute Pressure: %.2f Pa%n",
                            solver.calculateAbsolutePressure());

                    System.out.printf("Buoyant Force: %.2f N%n",
                            solver.calculateBuoyantForce());

                    System.out.printf("Object Weight: %.2f N%n",
                            solver.calculateWeight());

                    System.out.printf("Net Force: %.2f N%n",
                            solver.calculateNetForce());

                    System.out.println("Float/Sink Status: "
                            + solver.determineStatus());

                    break;

                case 7:
                    solver.simulateDepthSweep();
                    break;

                case 0:
                    System.out.println("Thank you for using the simulator !!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
