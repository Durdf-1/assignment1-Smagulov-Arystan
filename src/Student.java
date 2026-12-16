/**
 * Represents a student with basic academic information.
 * All fields are private (encapsulation); access is through getters and setters.
 */
public class Student {

    // Private fields (data hiding)
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    /**
     * Creates a student. GPA and credits start at 0.
     */
    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }

    // ----- Getters and setters -----

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        // Validation: GPA must be in the range 0.0 - 4.0
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Error: GPA must be between 0.0 and 4.0. Value not changed.");
        }
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits >= 0) {
            this.credits = credits;
        } else {
            System.out.println("Error: credits cannot be negative. Value not changed.");
        }
    }

    // ----- Utility methods -----

    /**
     * Adds earned credits to the student's total.
     */
    public void addCredits(int c) {
        if (c > 0) {
            credits += c;
        } else {
            System.out.println("Error: cannot add a non-positive number of credits.");
        }
    }

    /**
     * Updates the student's GPA (validated by setGpa).
     */
    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    /**
     * Returns true if the student is an honors student (GPA >= 3.5).
     */
    public boolean isHonors() {
        return gpa >= 3.5;
    }

    @Override
    public String toString() {
        return "Student[name=" + name
                + ", id=" + id
                + ", major=" + major
                + ", gpa=" + String.format(java.util.Locale.US, "%.2f", gpa)
                + ", credits=" + credits
                + ", honors=" + (isHonors() ? "yes" : "no") + "]";
    }
}
