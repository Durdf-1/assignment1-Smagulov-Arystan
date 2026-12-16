/**
 * Driver program: creates students, modifies them, builds a course,
 * and runs array-processing tasks.
 */
public class Main {

    public static void main(String[] args) {
        java.util.Locale.setDefault(java.util.Locale.US);

        // 1. Create several students
        Student[] students = {
                new Student("Arystan Smagulov", "S001", "Computer Science"),
                new Student("Aruzhan Nurlanova", "S002", "Software Engineering"),
                new Student("Dias Kairov", "S003", "Information Systems"),
                new Student("Madina Serikova", "S004", "Data Science"),
                new Student("Yerzhan Bekov", "S005", "Cybersecurity")
        };

        // 2. Modify GPAs and credits
        students[0].updateGPA(3.8);
        students[0].addCredits(30);

        students[1].updateGPA(3.2);
        students[1].addCredits(45);

        students[2].updateGPA(3.6);
        students[2].addCredits(20);

        students[3].updateGPA(2.9);
        students[3].addCredits(60);

        students[4].updateGPA(3.5);
        students[4].addCredits(15);

        // 3. Print details using toString()
        System.out.println("=== Student details ===");
        for (Student s : students) {
            System.out.println(s);
        }

        // 4. Create a Course and insert students
        System.out.println("\n=== Course ===");
        Course course = new Course("Object-Oriented Programming", "Dr. Example", 10);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        course.addStudent(students[0], 2);   // demonstrates the "occupied slot" error check
        course.addStudent(students[0], 20);  // demonstrates the "index out of range" check
        System.out.println(course);

        // 5. Print highest-credit student and average GPA from the Course
        Student top = course.highestCreditStudent();
        System.out.println("Highest-credit student in course: " + (top != null ? top.getName() : "none"));
        System.out.printf("Average GPA in course: %.2f%n", course.courseAverageGPA());

        // 6. Array processing with static methods
        System.out.println("\n=== Array processing ===");
        Student topGpa = getTopStudent(students);
        System.out.println("Highest GPA student: " + topGpa.getName() + " (GPA " + topGpa.getGpa() + ")");
        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));
    }

    /**
     * Returns the student with the highest GPA, or null if the array is empty.
     */
    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /**
     * Counts how many students in the array are honors students.
     */
    public static int countHonors(Student[] arr) {
        int count = 0;
        if (arr == null) {
            return 0;
        }
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the sum of credits of all students in the array.
     */
    public static int totalCredits(Student[] arr) {
        int total = 0;
        if (arr == null) {
            return 0;
        }
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}
