/***************************************************************************************************************************************
 * Assignment 3 Question 3 for CSCI-271-001 Spring 2026
 * 
 * Author:      John Sazhneu
 * OS:          MacOS
 * Compiler:    javac
 * Date:        February 23, 2026
 * 
 * Purpose: This program prompts user to enter a string and then recursively calculates the length of that string.
 * 
 * 
 * ************************************************************************************************************************************/

/***************************************************************************************************************************************
 * I declare and confirm the following:
 * - I have not discussed this program code with anyone other than my
 *   instructor or the teaching assistants assigned to this course.
 * - I have not used programming code obtained from someone else,
 *   or any unauthorised sources, including the Internet, either
 *   modified or unmodified.
 * - If any source code or documentation used in my program was
 *   obtained from other sources, like a text book or course notes,
 *   I have clearly indicated that with a proper citation in the
 *   comments of my program.
 * - I have not designed this program in such a way as to defeat or
 *   interfere with the normal operation of the supplied grading code.
 * 
 * <John Sazhneu>
 * 
 * ************************************************************************************************************************************/


import java.util.Scanner; //Import Scanner class to read user input.


//Recursive length class
public class RecursiveCounter {

    public static int counter(long N, int D) {
        //Base Case
        if (N == 0) {
            return 0;
        }

        //Recursive case
        if(N % 10 == D) {
            return 1 + counter(N / 10, D);
        } else {
            return counter(N / 10, D);
        } 

    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in); //Start scanner

        System.out.print("Please enter an integer: "); //Prompt user to enter an integer

        long N = userInput.nextLong(); 

        System.out.print("Please enter a single digit integer: "); //Prompt user to enter a string

        int D = userInput.nextInt(); 

        
        System.out.println("The amount of times " + D + " occurs in " + N + "is: " + counter(N, D));

        userInput.close(); //Close the input
    }


}