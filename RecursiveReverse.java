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
public class RecursiveReverse {

    public static String reverse(String a, int idx, String rvrs) {
        //Base Case
        if (idx == a.length() - 1) {
            return a.charAt(idx) + rvrs;
        }

        //Recursive case
        rvrs = a.charAt(idx) + rvrs;

        return reverse(a, ++idx, rvrs);

    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in); //Start scanner

        System.out.print("Please enter a string: "); //Prompt user to enter an integer

        String input = userInput.nextLine(); 

        System.out.print("The reverse of your string is: " + reverse(input, 0, "")); //Return the reversed string

        userInput.close(); //Close the input
    }


}