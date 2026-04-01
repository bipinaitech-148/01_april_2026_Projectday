//create a program that takes marks of five subject,stores them in a 1D array. 
//calaculate total average,martks assign a grade and 
//dispaly thr result and take the input in form of loop

import java.util.Scanner;
class Result{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5];
        int total = 0;
        //Enter the Subject Marks
        for(int i = 0; i < 5; i++) {
            System.out.println("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }
        //Calculating Average Marks of Subject
        double average = total / 5.0;

        // Assign grade 
        char grade;
        if (average >= 90) {
            grade = 'A';
        } else if (average >= 75) {
            grade = 'B';
        } else if (average >= 60) {
            grade = 'C';
        } else if (average >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        
        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Grade: " + grade);
        
        if(average>40){
            System.out.println("Resilt : "+"PASS");
        }
        else{
            System.out.println("Result : "+"FAIL");
        }



    }
}