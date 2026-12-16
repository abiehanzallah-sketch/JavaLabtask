import java.util.Scanner;

public class StudentGradeMan {

 // Method to calculate average
 public static double getAverage(double grade1, double grade2, double grade3) {
 return (grade1 + grade2 + grade3) / 3;
 }

 // Method to get remarks
 public static String getRemark(double average) {
 if (average >= 60) {
 return "Passed";
 } else {
 return "Failed";
 }
 }

 // Method to display student information
 public static void studInfo(String number, String name, String course, String year) {
 System.out.println("----------------------------------------");
 System.out.println("Student Details: " + number + " " + course + " " + year);
 System.out.println("Full Name: " + name);
 System.out.println("----------------------------------------");
 }

 // Method to get equivalent grade
 public static String getEquiv(double average, char choice) {

 switch (choice) {

 case 'L':
 case 'l':

 if (average >= 90) {
 return "A";
 } else if (average >= 83) {
 return "B";
 } else if (average >= 75) {
 return "C";
 } else if (average >= 60) {
 return "D";
 } else {
 return "F";
 }

 case 'N':
 case 'n':

 if (average >= 96) {
 return "4.00";
 } else if (average >= 90) {
 return "3.50";
 } else if (average >= 84) {
 return "3.00";
 } else if (average >= 77) {
 return "2.50";
 } else if (average >= 70) {
 return "2.00";
 } else {
 return "1.00";
 }

 default:
 return "No Match!!!";
 }
 }

 public static void main(String[] args) {

 Scanner input = new Scanner(System.in);

 // Student Information
 System.out.print("Student Number: ");
 String number = input.nextLine();

 System.out.print("Student Name: ");
 String name = input.nextLine();

 System.out.print("Course: ");
 String course = input.nextLine();

 System.out.print("Year Level: ");
 String year = input.nextLine();

 // Enter Grades
 System.out.println("----------------------------------------");
 System.out.println("Enter Grades:");

 System.out.print("Grade 1: ");
 double grade1 = input.nextDouble();

 System.out.print("Grade 2: ");
 double grade2 = input.nextDouble();

 System.out.print("Grade 3: ");
 double grade3 = input.nextDouble();

 // Calculate Average and Remarks
 double average = getAverage(grade1, grade2, grade3);
 String remark = getRemark(average);

 // Choose Grading System
 System.out.print("Display Letter Grade or Numeric Grade[L/N]: ");
 char choice = input.next().charAt(0);

 // Get Equivalent Grade
 String equiv = getEquiv(average, choice);

 // Display Student Information
 studInfo(number, name, course, year);

 // Display Results
 System.out.printf("Average is : %.2f%n", average);

 if (choice == 'L' || choice == 'l') {
 System.out.println("Letter Grade is : " + equiv);
 } else if (choice == 'N' || choice == 'n') {
 System.out.println("Numeric Grade is : " + equiv);
 } else {
 System.out.println("Equivalent Grade : " + equiv);
 }

 System.out.println("Remarks : " + remark);
 System.out.println("----------------------------------------");

 input.close();
 }
}