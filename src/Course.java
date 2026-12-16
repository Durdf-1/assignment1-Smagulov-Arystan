public class Course {

    private String courseName;
    private String instructor;
    private Student[] students;   

   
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



  
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

   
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
                + ", averageGPA=" + String.format("%.2f", courseAverageGPA()) + "]";
    }
}
