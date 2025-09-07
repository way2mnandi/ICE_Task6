/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask6;

/**
 *
 * @author RC_Student_lab
 */

import java.util.Scanner;
public class ICETask6 {
    public static void main(String[] args) {
        int specialNumber = 6;
        boolean correct = false;
        Scanner read = new Scanner(System.in);
        while(!correct){
        System.out.println("Guess a number from one to 10, goodluck");
        int userGuess = read.nextInt();
        if(userGuess == specialNumber){
            System.out.println("Congratulations, you guessed it!");
            correct = true;
        }
        else{
            System.out.println("WRONG! Try again.");
        }
        }

    }
}
