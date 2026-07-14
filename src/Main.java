    class Student {
        int marks;
        String name;

        public Student(int marks, String name) {
            this.name = name;
            this.marks = marks;
        }

        public String getName() {
            return name;
        }

        public int getMarks() {
            return marks;
        }

        public String calGrade() {
            if (marks >= 90) {
                return "A";
            } else if (marks >= 80) {
                return "B";
            } else {
                return "C";
            }
        }
    }
     class Printer{
    public void print(Student student) {
        System.out.println("Report Card");
        System.out.println("Name: " + student.getName());
        System.out.println("Marks: " + student.getMarks());
        System.out.println("Grade: " + student.calGrade());
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(100, "Aakash");
        Student s2 = new Student(50, "Ballon");
        Printer p1 = new Printer();
        p1.print(s1);
        p1.print(s2);
    }
}