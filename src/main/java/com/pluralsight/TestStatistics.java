package com.pluralsight;
import java.util.*;

public class TestStatistics {
    public static void main(String[] args) {
        // Declares scanner and array
        Scanner scanner = new Scanner(System.in);
        int[] testScores = new int[10];

        // Fills array
        System.out.println("Enter 10 test scores: ");
        for (int c = 0;c < 10;c++){
            testScores[c] = scanner.nextInt(); }

        // Declaring and initializing variables
        int sum = 0, max = testScores[0], min = testScores[0];
        // Calculating sum, max, and min
        for (int i = 0;i < 10;i++){
            sum += testScores[i];
            if (testScores[i] > max){
                max = testScores[i]; }
            else if (testScores[i] < min){
                min = testScores[i]; }
        }

        // Calculating average and outputting test details
        double average = sum / 10.0;
        System.out.println("Average: " + average +
                "\nHigh Score: " + max +
                "\nLowest Score: " + min);
    }
}
