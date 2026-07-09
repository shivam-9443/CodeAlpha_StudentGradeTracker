package codealpha_studenttracker;
import java.util.ArrayList;
public class StudentGrade {

        private ArrayList<Student> students = new ArrayList<>();

        public void addStudent(Student student) {
            students.add(student);
        }

        public void displayReport() {

            int total = 0;
            int highest = Integer.MIN_VALUE;
            int lowest = Integer.MAX_VALUE;

            for (Student s : students) {
                total += s.getMarks();

                if (s.getMarks() > highest)
                    highest = s.getMarks();

                if (s.getMarks() < lowest)
                    lowest = s.getMarks();
            }

            double average = (double) total / students.size();

            System.out.println("\n-----> Report -----");

            for (Student s : students) {
                System.out.println(s.getName() + " : " + s.getMarks());
            }

            System.out.println("Average Marks: " + average);
            System.out.println("Highest Marks: " + highest);
            System.out.println("Lowest Marks: " + lowest);
        }
    }

