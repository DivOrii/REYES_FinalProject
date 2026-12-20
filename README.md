# Hydrostatic Fluid Pressure & Archimedes Buoyancy Checker

**Student:** REYES, Cristina Marie  
**Program:** Bachelor of Science in Computer Engineering, 1st Year  
**Course:** Programming Logic and Design (CpE & ECE)  
**Programming Language:** Java  
**Project Type:** Object-Oriented Programming (OOP)

---

## 1. Project Description

The Hydrostatic Fluid Pressure & Archimedes Buoyancy Checker is a Java console application that calculates fluid pressure and buoyant force based on basic engineering physics formulas.

The program allows users to enter fluid properties and object measurements to determine the gauge pressure, absolute pressure, buoyant force, object weight, and whether an object will float, sink, or remain neutrally buoyant.

It also includes a depth simulation that shows how fluid pressure changes at different depths.

## 2. Formulas Used

The following formulas are applied in the program:

**1. Hydrostatic Gauge Pressure**

P = ρgh

**2. Absolute Pressure**

P absolute = P₀ + ρgh

**3. Archimedes' Buoyant Force**

Fb = ρVg

**4. Object Weight**

W = mg

**5. Net Force**

Fnet = Fb - W

**6. Floating and Sinking Condition**

- Fb > W = Floating
- Fb < W = Sinking
- Fb = W = Neutrally Buoyant

Where:

- P = Gauge pressure
- P₀ = Atmospheric or reference pressure
- ρ = Fluid density
- g = Gravitational acceleration
- h = Depth
- V = Displaced fluid volume
- m = Object mass
- Fb = Buoyant force
- W = Object weight

## 3. Main Program Functions

The program contains the following methods:

| Method | Purpose |
|---|---|
| `calculateGaugePressure()` | Calculates pressure caused by fluid depth. |
| `calculateAbsolutePressure()` | Calculates total pressure, including reference pressure. |
| `calculateBuoyantForce()` | Determines the upward force exerted by the fluid. |
| `calculateWeight()` | Calculates the object's gravitational weight. |
| `calculateNetForce()` | Compares buoyant force and object weight. |
| `determineStatus()` | Identifies whether the object floats, sinks, or is neutrally buoyant. |
| `simulateDepthSweep()` | Displays pressure changes at different depths using an array and loop. |

## 4. AI Assistance and Development Prompts

During the development of this project, I used ChatGPT to help me understand the assigned engineering topic, identify the appropriate formulas, plan the Java methods, and check possible programming errors.

The following are examples of the prompts used during the development process.

### A. Understanding the Assigned Topic

- "What is Hydrostatic Fluid Pressure and Archimedes' Buoyancy Principle?"
- "What formulas should I use for my assigned topic, Hydrostatic Fluid Pressure & Archimedes Buoyancy Checker?"
- "Can you explain the difference between gauge pressure and absolute pressure?"
- "How can I determine if an object will float or sink using buoyant force?"

### B. Understanding the Required Functions

- "What are the important functions that I should include in my Java program?"
- "What methods can I create for calculating gauge pressure, absolute pressure, and buoyant force?"
- "How can I make a function that determines whether an object floats or sinks?"
- "What should I include in my depth simulation to satisfy the array and loop requirement?"

### C. Planning the OOP Structure

- "How should I separate my Main.java and HydrostaticBuoyancy.java files?"
- "Which attributes should be private in my solver class?"
- "How do I use a default constructor and a parameterized constructor for my project?"
- "Can you explain how getters and setters work in my program?"
- "How can I validate user inputs without making the program crash?"

### D. Coding Hints and Error Checking

- "Can you help me check if my formulas are correctly implemented in Java?"
- "What should I check if my program produces an incorrect pressure calculation?"
- "How can I prevent negative values for density, mass, and volume?"
- "How do I fix errors involving constructors, getters, setters, and method calls?"
- "Can you check if my printf table is properly aligned?"
- "How can I make sure my simulation loop displays the correct pressure for every depth?"

### E. Testing and Understanding the Output

- "Can you give me sample input values so I can test my calculations?"
- "Can you manually verify the expected output using my formulas?"
- "How do I know if my float or sink result is correct?"
- "What should I explain if my instructor asks how my program works?"

## 5. Important Coding Considerations

While developing the program, I considered the following:

1. **Separate Classes:** Keep calculations inside `HydrostaticBuoyancy.java` and user interaction inside `Main.java`.
2. **Encapsulation:** Use private attributes to protect the object's physical properties.
3. **Constructors:** Use default and parameterized constructors to initialize the values.
4. **Input Validation:** Check for invalid physical values, including negative pressure, density, depth, volume, mass, and gravity.
5. **Modular Methods:** Separate each engineering calculation into its own method for easier testing and maintenance.
6. **Arrays and Loops:** Use an array of depth values and a for loop to simulate pressure changes.
7. **Formatted Output:** Use `System.out.printf()` to display calculated values in an organized table.

## 6. Error Checking and Verification

The program was reviewed using the following checks:

- Checked whether the hydrostatic pressure formula uses the correct density, gravity, and depth.
- Verified that absolute pressure includes the reference pressure.
- Checked whether buoyant force uses the displaced fluid volume.
- Compared buoyant force against object weight to determine the object's status.
- Tested validation rules for invalid physical values.
- Checked the depth simulation to ensure that pressure increases as depth increases.
- Compared sample program results with manually calculated answers.

## 7. Project Files

- `MAINfinal.java` – Handles user input, menu options, and console output.
- `HydrostaticBuoyancy.java` – Contains private attributes, constructors, getters, setters, validation, and engineering calculations.

## 8. AI Usage Disclosure

ChatGPT was used as an assistance tool during the development of this project. It helped with understanding the assigned engineering formulas, identifying possible methods, organizing the OOP structure, providing coding examples, and suggesting error-checking procedures. Kudos to ai assistant helping me understand this nightmare.

The final implementation was reviewed and tested using sample values and manual calculations to understand the formulas and verify the program's expected results.

Thy student is responsible for understanding the source code, its calculations, and its implementation. Ehe
