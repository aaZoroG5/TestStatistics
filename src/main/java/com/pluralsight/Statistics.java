package com.pluralsight;

public class Statistics {

    public static void main(String[] args) {

        //create an array with 10 elements
        int [] testScores = {65, 75, 75, 70, 85, 85, 95, 80, 80, 80};

        int sum = 0;
        //create a for loop that gets the sum of all elements
        for(int i = 0; i < testScores.length; i++){
            sum += testScores[i]; //remember that this is the same as sum = sum + testScores[i]
        }
        //calculate the average
        int average = sum/testScores.length;
        System.out.println("The average score is " + average);

        int highScore = testScores[0];
        //create a loop for the high score
        for(int scores : testScores){ //this is the specific for loop for an array
            if(scores > highScore){
                highScore = scores;
            }
        }
        System.out.println("The highest score is " + highScore);

        int lowScore = testScores[0];
        //create a loop for the low score
        for(int scores : testScores){ //this is the specific for loop for an array
            if(scores < lowScore){ //why is intelliJ saying this is false?
                lowScore = scores;
            }
        }
        System.out.println("The lowest score is " + lowScore);
    }

}
