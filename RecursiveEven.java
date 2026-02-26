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
public class RecursiveEven {

    public static int sumEven(int A[], int idx, int sum) {
        //Base Case
        if (idx == A.length) {
                return sum;
        }

        //Recursive case
        if(A[idx] % 2 == 0) {
                sum = sum + A[idx];
                return sumEven(A, ++idx, sum);
            }
            else {
                return sumEven(A, ++idx, sum);
            }

    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in); //Start scanner

        System.out.print("Please enter a number of integers: "); //Prompt user to enter a string

        int n = userInput.nextInt(); 

        int A[] = new int[n]; //Create array with n length

        for(int i=0; i<n; ++i) {
            System.out.print("Please enter integer " + (i+1) + ": ");
            A[i] = userInput.nextInt();
        }
        System.out.println("The sum of the even numbers out of the integers you entered is: " + sumEven(A, 0, 0));

        userInput.close(); //Close the input
    }


}