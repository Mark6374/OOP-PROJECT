
import java.io.*;
import java.util.*;

public class Student extends User {
    private int year;
    private double gpa;
    private int credits;
    private List<Course> courses;
    private List<Mark> marks;
    private Researcher supervisor;

    public Student(String id, String name, String email, String password, int year) {
        super(id, name, email, password);
        this.year = year;
        this.gpa = 0.0;
        this.credits = 0;
        this.courses = new ArrayList<>();
        this.marks = new ArrayList<>();
    }

    public void registerCourse(Course course) {
        if (credits + course.getCredits() > 21) {
            System.out.println("Cannot register: exceeds 21 credits limit");
            return;
        }
        courses.add(course);
        credits += course.getCredits();
        System.out.println("Registered for " + course.getName());
    }

    public void viewMarks() {
        for (Mark mark : marks) {
            System.out.println(mark);
        }
    }

    public void getTranscript() {
        System.out.println("=== Transcript for " + getName() + " ===");
        System.out.println("GPA: " + gpa);
        System.out.println("Credits: " + credits);
        for (Mark mark : marks) {
            System.out.println(mark);
        }
    }

    public void viewCourses() {
        for (Course course : courses) {
            System.out.println(course);
        }
    }

    public void setSupervisor(Researcher supervisor) {
        if (year != 4) {
            System.out.println("Only 4th year students can have supervisor");
            return;
        }
        if (supervisor.getHIndex() < 3) {
            throw new InvalidSupervisorException("Supervisor h-index must be >= 3");
        }
        this.supervisor = supervisor;
    }

    @Override
    public void displayMenu() {
        System.out.println("=== Student Menu ===");
        System.out.println("1. View Courses");
        System.out.println("2. Register for Course");
        System.out.println("3. View Marks");
        System.out.println("4. Get Transcript");
        System.out.println("5. Logout");
    }

    public int getYear() { return year; }
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public int getCredits() { return credits; }
    public List<Course> getCourses() { return courses; }
    public List<Mark> getMarks() { return marks; }
    public void addMark(Mark mark) { marks.add(mark); }

    @Override
    public String toString() {
        return "Student{id=" + getId() + ", name=" + getName() +
               ", year=" + year + ", gpa=" + gpa + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), year);
    }
}