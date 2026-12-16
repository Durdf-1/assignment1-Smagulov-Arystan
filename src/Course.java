/**
 * Represents a course that contains an array of Student objects.
 * This is a composition relationship: a Course owns its array of Students.
 */
public class Course {

    private String courseName;
    private String instructor;
    private Student[] students;   // composition: Course "has" Students

    /**
     * Creates a course with a fixed number of student slots.
     */
    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size <= 0) {
            System.out.println("Error: size must be positive. Using size 1.");
            size = 1;
        }
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    /**
     * Inserts a student into the given slot of the array.
     * Checks for invalid index, null student, and an already occupied slot.
     */
    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of range (0-" + (students.length - 1) + ").");
            return;
        }
        if (students[index] != null) {
            System.out.println("Error: slot " + index + " is already occupied.");
            return;
        }
        students[index] = s;
    }

    /**
     * Returns the average GPA of all enrolled students, or 0.0 if there are none.
     */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /**
     * Returns the student with the most credits, or null if the course is empty.
     */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        int enrolled = 0;
        for (Student s : students) {
            if (s != null) {
                enrolled++;
            }
        }
        return "Course[name=" + courseName
                + ", instructor=" + instructor
                + ", capacity=" + students.length
                + ", enrolled=" + enrolled
                + ", averageGPA=" + String.format(java.util.Locale.US, "%.2f", courseAverageGPA()) + "]";
    }
}
