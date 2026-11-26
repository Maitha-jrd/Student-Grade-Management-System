package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner input = new Scanner(System.in);
    public static void displayMenu() {
        System.out.println(
    "1. Show All Students names.\n"+
    "2. Show all Students grades in each subject.\n"+
    "3. Search Student by name.\n"+
    "4. Count Passed Students\n"+
    "5. Show average for each subject.\n"+
    "6. Show letter grades.\n"+
    "7. Show highest grade in each subject.\n"+
    "0. Exit"
    );

    }
    public static int readInt() {
        while (true) {
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number:");
            }
        }
    }

    public static void main(String[] args) {
        Student.readStudentsNamesWithGrades();

        int choice;
        do {
            displayMenu();
            choice = readInt();

            switch (choice) {
                case 1:Student.showAllStudentsNames() ; break;
                case 2: Student.showAllStudentsGradesInEachSubject(); break;
                case 3: Student.searchStudentByName(); break;
                case 4: Student.countPassedStudents(); break;
                case 5: Student.displayAverageForEachSubject() ;break;
                case 6: Student.displayLetterGrades(); break;
                case 7: Student.displayHighestGradeInEachSubject(); break;
                case 0:
                    System.out.println(" "); break;
                default: System.out.println("Invalid option.");
            }
        } while (choice != 0);


    }
}