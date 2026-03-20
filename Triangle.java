import java.util.Scanner;

/**
 * Triangle class that stores name, base, and height
 * and calculates the triangle area.
 *
 * @author Samreet Kaur
 * @version 1.3
 * @since 3/20/2026
 */
public class Triangle
{
    // instance variables
    private String name;
    private double base;
    private double height;

    /**
     * No-argument constructor that sets default values
     */
    public Triangle() //no-arg constructor 
    {
        name = "Unknown";
        base = 0.0;
        height = 0.0;
    }

    /**
     * Constructor with parameters
     *
     * @param inName name of triangle
     * @param inBase base of triangle
     * @param inHeight height of triangle
     */
    public Triangle(String inName, double inBase, double inHeight)
    {
        name = inName;
        base = inBase;
        height = inHeight;
    }

    /**
     * Outputs triangle details
     */
    public void writeOutput()
    {
        System.out.println("Triangle name is: " + name);
        System.out.println("Triangle base is: " + base);
        System.out.println("Triangle height is: " + height);
        System.out.printf("Triangle area is: %.1f\n", getArea());
    }

    /**
     * Reads user input for triangle values
     */
    public void readInput()
    {
        Scanner input = new Scanner(System.in);

        System.out.print("What is the triangle's name: ");
        name = input.nextLine();

        System.out.print("What is the triangle's base: ");
        base = input.nextDouble();

        System.out.print("What is the triangle's height: ");
        height = input.nextDouble();
    }

    /**
     * Sets triangle name
     *
     * @param newName new name
     */
    public void setName(String newName)
    {
        name = newName;
    }

    /**
     * Sets triangle base
     *
     * @param newBase new base value
     */
    public void setBase(double newBase)
    {
        base = newBase;
    }

    /**
     * Sets triangle height
     *
     * @param newHeight new height value
     */
    public void setHeight(double newHeight)
    {
        height = newHeight;
    }

    /**
     * Calculates the area of the triangle using base and height
     *
     * @@return the calculated area as a double
     */
    private double getArea()
    {
        return 0.5 * base * height;
    }
}