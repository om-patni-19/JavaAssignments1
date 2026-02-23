class Student {
    private String name;
    private int rollNo;
    private int[] marks;
    private double average;
    private char grade;

    public Student(String name, int rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
        calculateAverage();
        calculateGrade();
    }

    private void calculateAverage() {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        average = sum / 5.0;
    }

    private void calculateGrade() {
        if (average >= 90)
            grade = 'A';
        else if (average >= 75)
            grade = 'B';
        else
            grade = 'C';
    }

    public int getMark(int index) {
        return marks[index];
    }

    public void displayDetails() {
        System.out.println("Name    : " + name);
        System.out.println("Roll No : " + rollNo);

        System.out.println("Marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("  Subject " + (i + 1) + ": " + marks[i]);
        }

        System.out.println("Average : " + average);
        System.out.println("Grade   : " + grade);
        System.out.println();
    }
}

public class StudentResult {
    public static void main(String[] args) {

        Student[] students = {
            new Student("Rahul", 1, new int[]{85, 90, 78, 88, 92}),
            new Student("Anita", 2, new int[]{75, 80, 70, 72, 78}),
            new Student("Vikas", 3, new int[]{60, 65, 68, 70, 62}),
            new Student("Sneha", 4, new int[]{95, 98, 92, 94, 96}),
            new Student("Amit", 5, new int[]{55, 58, 60, 62, 65})
        };

        System.out.println("---- STUDENT RESULTS ----\n");
        for (Student s : students) {
            s.displayDetails();
        }

        System.out.println("---- SUBJECT-WISE AVERAGE ----");
        for (int i = 0; i < 5; i++) {
            int sum = 0;
            for (Student s : students) {
                sum += s.getMark(i);
            }
            double subjectAvg = sum / (double) students.length;
            System.out.println("Subject " + (i + 1) + " Average: " + subjectAvg);
        }
    }
}
