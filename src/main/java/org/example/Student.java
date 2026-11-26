package org.example;
import java.util.Arrays;
import java.util.Scanner;
public class Student {
    private static final int STUDENTS_NUM = 5;
    private static final int SUBJECTS_NUM = 3;
    private static  String [] studentsNames = new String[STUDENTS_NUM];
    private static double[][] grades = new double[STUDENTS_NUM][SUBJECTS_NUM];
    private static Scanner input = new Scanner(System.in);
    private static double readDouble() {
        while (true) {
            String line = input.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Enter a number:");
            }
        }
    }
    private static double readStudentGrades() {
        while (true) {
            double g = readDouble();
            if (g >= 0 && g <= 100) {
                return g;
            }
            System.out.println("Invalid grade.");
        }
    }
    public static void readStudentsNamesWithGrades(){
        for (int i = 0; i < STUDENTS_NUM; i++) {
            System.out.println("Enter Student Name " + (i+1) + ":");
            studentsNames[i] = input.nextLine();
            while(studentsNames[i].startsWith(" ") ) {
                System.out.println("Invalid Student Name.");
                studentsNames[i] = input.nextLine();
            }
            for (int j = 0; j < SUBJECTS_NUM; j++) {
                System.out.println("Enter Grade for " + studentsNames[i] + " in Subject " + (j+1) + ":");
                grades[i][j] = readStudentGrades();
            }
        }
    }
    public static void showAllStudentsNames(){
        System.out.println(Arrays.toString(studentsNames));
            }
    public static void searchStudentByName() {
        System.out.println("Enter student name:");
        String studentName = input.nextLine().trim();
        boolean found = false;
        for (int i = 0; i < STUDENTS_NUM; i++) {
            if (studentsNames[i].equalsIgnoreCase(studentName)) {
                System.out.println(studentsNames[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Student Name not found.");
        }
    }
    public static void countPassedStudents() {
        int passed = 0;
        for (int i = 0; i < STUDENTS_NUM; i++) {
            boolean passedAll = true;
            for (int j = 0; j < SUBJECTS_NUM; j++) {
                if (grades[i][j] < 50) {
                    passedAll = false;
                    break;
                }
            }
            if (passedAll) passed++;
        }
        System.out.println("Passed students: " + passed + " out of " + STUDENTS_NUM);
    }
    public static void showAllStudentsGradesInEachSubject(){
        for (int i = 0; i < STUDENTS_NUM; i++) {
            System.out.print(studentsNames[i] + ": ");
            for (int j = 0; j < SUBJECTS_NUM; j++) {
                System.out.print(grades[i][j] + " ");
            }
            System.out.println();

        }
    }
    private static double averageGrade(int studentNum){
        double total = 0;
            for (int j = 0; j < SUBJECTS_NUM; j++) {
                total += grades[studentNum][j];
            }

        return  (total / SUBJECTS_NUM);
    }
    public static void displayLetterGrades(){
        for (int i = 0; i < STUDENTS_NUM; i++) {
            double avg = averageGrade(i);
            if (avg >= 85) {
                System.out.println(studentsNames[i]+ ": " +'A');
            }
            else if (avg >= 75) {
                System.out.println(studentsNames[i]+ ": " +'B');
            }
            else if (avg >= 65) {
                System.out.println(studentsNames[i]+ ": " +'C');
            }
            else if (avg >= 50) {
                System.out.println(studentsNames[i]+ ": " +'D');
            }else
                System.out.println(studentsNames[i]+ ": " +'F');
        }
    }
    public static void displayAverageForEachSubject() {
        for (int i = 0; i < SUBJECTS_NUM; i++) {
            double total = 0;
            for (int j = 0; j < STUDENTS_NUM; j++) {
                total += grades[j][i];
            }
            System.out.println("Subject " + (i+1) + " average: " + (total / STUDENTS_NUM));
        }
    }
    public static void displayHighestGradeInEachSubject (){
        for (int i = 0; i < SUBJECTS_NUM; i++) {
            double highest=grades[0][i];
            for (int j = 1; j < STUDENTS_NUM; j++) {
                if (grades[j][i]>highest){
                    highest=grades[j][i];
                }

            }
            System.out.println("Highest grade in subject  "+(i+1)+" is "+ highest);
        }
    }
}
