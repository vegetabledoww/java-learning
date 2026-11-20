import java.util.ArrayList;
import java.util.Scanner;

class StudentBasics_05 {
    public static Student_05 findBestStudent(ArrayList<Student_05> students) {
        Student_05 bestStudent = students.get(0);
        for (Student_05 student : students) {
            if (student.getScore() > bestStudent.getScore()) {
                bestStudent = student;
            }
        }
        return bestStudent;
    }

    public static double calculateAverageScore(ArrayList<Student_05> students) {
        long total = 0;
        for (Student_05 student : students) {
            total += student.getScore();
        }
        return (double) total / students.size();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student_05> students = new ArrayList<>();
        System.out.println("Enter student count (1 to 1000):");
        int count = scanner.nextInt();
        System.out.println("Enter name, age and score for each student:");
        for (int index = 0; index < count; index++) {
            String name = scanner.next();
            int age = scanner.nextInt();
            int score = scanner.nextInt();
            students.add(new Student_05(name, age, score));
        }

        System.out.println("students:");
        for (Student_05 student : students) {
            student.printInfo();
        }

        Student_05 bestStudent = findBestStudent(students);
        System.out.println("average score = " + calculateAverageScore(students));
        System.out.println("best student = " + bestStudent.getName());

        System.out.println("Enter name and new score to update:");
        String updateName = scanner.next();
        int newScore = scanner.nextInt();
        boolean updated = false;
        for (Student_05 student : students) {
            if (student.getName().equals(updateName)) {
                student.updateScore(newScore);
                updated = true;
                break;
            }
        }
        System.out.println("updated = " + updated);
        System.out.println("students after update:");
        for (Student_05 student : students) {
            student.printInfo();
        }
        scanner.close();
    }
}
