import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // create an array of students
        Student[] students = new Student[3];  // change 3 to however many students you want

        for (int i = 0; i < students.length; i++) {
            students[i] = new Student();

            float grade1, grade2, grade3, avg;
            boolean status;

            System.out.println("Please enter the student name: ");
            students[i].Name = scan.next();

            System.out.println("Please enter the student id: ");
            students[i].ID = scan.nextInt();

            System.out.println("Please enter the student 1st Grade: ");
            grade1 = scan.nextFloat();
            students[i].Grade1 = grade1;

            System.out.println("Please enter the student 2nd Grade: ");
            grade2 = scan.nextFloat();
            students[i].Grade2 = grade2;

            System.out.println("Please enter the student 3rd Grade: ");
            grade3 = scan.nextFloat();
            students[i].Grade3 = grade3;

            avg=students[i].Calculate_AVG(grade1,grade2,grade3);

            status=students[i].Ispassed(avg);

            students[i].Display_Info(avg,status);
        }

        scan.close();
    }
}
