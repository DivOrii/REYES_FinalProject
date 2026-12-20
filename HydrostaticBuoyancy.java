package hydrostaticbuoyancy;

public class HydrostaticBuoyancy {

    // Private attributes
    private double pressure;
    private double density;
    private double depth;
    private double volume;
    private double mass;
    private double gravity;

    // Default constructor
    public HydrostaticBuoyancy() {
        setPressure(101325.0);
        setDensity(1000.0);
        setDepth(0.0);
        setVolume(0.001);
        setMass(1.0);
        setGravity(9.81);
    }

    // Parameterized constructor
    public HydrostaticBuoyancy(double pressure, double density,
            double depth, double volume, double mass, double gravity) {

        setPressure(pressure);
        setDensity(density);
        setDepth(depth);
        setVolume(volume);
        setMass(mass);
        setGravity(gravity);
    }

    // Setters with validation
    public void setPressure(double pressure) {
        if (pressure < 0 || Double.isNaN(pressure)
                || Double.isInfinite(pressure)) {
            System.out.println("Invalid pressure. Defaulting to 101325 Pa.");
            this.pressure = 101325.0;
        } else {
            this.pressure = pressure;
        }
    }

    public void setDensity(double density) {
        if (density <= 0 || Double.isNaN(density)
                || Double.isInfinite(density)) {
            System.out.println("Invalid density. Defaulting to 1000 kg/m^3.");
            this.density = 1000.0;
        } else {
            this.density = density;
        }
    }

    public void setDepth(double depth) {
        if (depth < 0 || Double.isNaN(depth)
                || Double.isInfinite(depth)) {
            System.out.println("Invalid depth. Defaulting to 0 meters.");
            this.depth = 0.0;
        } else {
            this.depth = depth;
        }
    }

    public void setVolume(double volume) {
        if (volume <= 0 || Double.isNaN(volume)
                || Double.isInfinite(volume)) {
            System.out.println("Invalid volume. Defaulting to 0.001 m^3.");
            this.volume = 0.001;
        } else {
            this.volume = volume;
        }
    }

    public void setMass(double mass) {
        if (mass <= 0 || Double.isNaN(mass)
                || Double.isInfinite(mass)) {
            System.out.println("Invalid mass. Defaulting to 1 kg.");
            this.mass = 1.0;
        } else {
            this.mass = mass;
        }
    }

    public void setGravity(double gravity) {
        if (gravity <= 0 || Double.isNaN(gravity)
                || Double.isInfinite(gravity)) {
            System.out.println("Invalid gravity. Defaulting to 9.81 m/s^2.");
            this.gravity = 9.81;
        } else {
            this.gravity = gravity;
        }
    }

    // Getters
    public double getPressure() {
        return pressure;
    }

    public double getDensity() {
        return density;
    }

    public double getDepth() {
        return depth;
    }

    public double getVolume() {
        return volume;
    }

    public double getMass() {
        return mass;
    }

    public double getGravity() {
        return gravity;
    }

    // 1. Calculate hydrostatic gauge pressure
    public double calculateGaugePressure() {
        return density * gravity * depth;
    }

    // 2. Calculate absolute pressure
    public double calculateAbsolutePressure() {
        return pressure + calculateGaugePressure();
    }

    // 3. Calculate buoyant force
    public double calculateBuoyantForce() {
        return density * volume * gravity;
    }

    // 4. Calculate object's weight
    public double calculateWeight() {
        return mass * gravity;
    }

    // 5. Calculate net force
    public double calculateNetForce() {
        return calculateBuoyantForce() - calculateWeight();
    }

    // 6. Determine floating or sinking status
    public String determineStatus() {
        if (calculateBuoyantForce() > calculateWeight()) {
            return "FLOATING";
        } else if (calculateBuoyantForce() < calculateWeight()) {
            return "SINKING";
        } else {
            return "NEUTRALLY BUOYANT";
        }
    }

    // 7. Parametric sweep for different depths
    public void simulateDepthSweep() {

        double[] depths = {0, 2, 4, 6, 8, 10};

        System.out.println("\n DEPTH SIMULATION ");
        System.out.printf("%-12s %-20s %-20s%n",
                "Depth (m)", "Gauge Pressure (Pa)",
                "Absolute Pressure (Pa)");

        System.out.println("----------------------------------------------------------");

        for (int i = 0; i < depths.length; i++) {

            double gauge = density * gravity * depths[i];
            double absolute = pressure + gauge;

            System.out.printf("%-12.2f %-20.2f %-20.2f%n",
                    depths[i], gauge, absolute);
        }
    }
}
