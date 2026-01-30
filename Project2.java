import java.util.Scanner;
import java.io.*;

//Project 2
//Project2.java
//Written by: Marcus Lane
//Date: 10/28/25

public class Project2
{
   public static void main(String[] args) throws IOException
    {
       Scanner keyboard = new Scanner(System.in);
         
         String name;                                     //Student First and Lane name
         int studentID;                                   //Student ID
         double trainingsAverage = 0;                     //Training category average
         double labsAverage = 0;                          //Labs category average
         double projectsAverage = 0;                      //Projects category average
         double Tests = 0;                                //Tests average
         char category;
         char moreStudents; 
         
         FileWriter file = new FileWriter("Project2Grades.txt", true);                  // Declare a FileWriter and PrintWriter object
         PrintWriter outputFile = new PrintWriter(file);
                                                   
         System.out.println("Greetings Faculty!");
         
         do {
            outputFile.println();
            outputFile.println("-------------------------------------------------------");
             
            System.out.print("Enter student's first and last name: ");
            name = keyboard.nextLine();
            outputFile.println("Student name: " + name);
         
            System.out.print("Enter student's ID: ");
            studentID = keyboard.nextInt();
            outputFile.println("Student ID: " + studentID);   
       
            System.out.print("Do you wish to enter a grade category? (y/n) ");
            category = keyboard.next().charAt(0);
               while (category != 'y' && category != 'Y' && category != 'n' && category != 'N') {
                  System.out.print("Invalid input. Please enter 'y' or 'n': ");
                  category = keyboard.next().charAt(0);  // Loop for invalid response
               }
               
               keyboard.nextLine();                                                                  
               
               while (category == 'y' || category == 'Y') {  //loop for menu
               System.out.println("Type 1 for Training");
               System.out.println("Type 2 for Labs");
               System.out.println("Type 3 for Projects");
               System.out.println("Type 4 for Tests");
               System.out.print("Enter the grade category you wish to input: ");

               int categoryType = keyboard.nextInt();

               switch (categoryType) {         //switch for category 
                  case 1:
                     System.out.print("Enter grade for Trainings Average: ");
                     trainingsAverage = keyboard.nextDouble();
                     outputFile.println("Training category average: " + trainingsAverage);
                     break;
                  case 2:
                     System.out.print("Enter grade for Labs Average: ");
                     labsAverage = keyboard.nextDouble();
                     outputFile.println("Labs category average: " + labsAverage);
                     break;
                  case 3:
                     System.out.print("Enter grade for Projects Average: ");
                     projectsAverage = keyboard.nextDouble();
                     outputFile.println("Projects category averae: " + projectsAverage);
                     break;
                  case 4:
                     System.out.print("Enter grade for Tests Average: ");
                     Tests = keyboard.nextDouble();
                     outputFile.println("Tests average: " + Tests);
                     break;
                  default:
                     System.out.println("Invalid selection. Try again.");
               }

               System.out.print("Do you want to enter another grade category? (y/n): ");
               category = keyboard.next().charAt(0);

         } while (category == 'y' || category == 'Y');
           
                                                                         
            final double WEIGHTED_AVERAGE = (trainingsAverage * 0.10) +    // Calculate weighted average
                                 (labsAverage * 0.20) +
                                 (projectsAverage * 0.40) +
                                 (Tests * 0.30); 
                     
            outputFile.println("Student " + name + " (ID: " + studentID + ") has a weighted average of " + WEIGHTED_AVERAGE);
         
               if (WEIGHTED_AVERAGE < 60)                           //determine letter grade on a 10 point scale
                  outputFile.println(name + "'s grade is F.");
               else if (WEIGHTED_AVERAGE < 70)
                  outputFile.println(name + "'s grade is D.");
               else if (WEIGHTED_AVERAGE < 80)
                  outputFile.println(name + "'s grade is C.");
               else if (WEIGHTED_AVERAGE < 90)
                  outputFile.println(name + "'s grade is B.");
               else
                  outputFile.println(name + "'s grade is A.");
               
               if (WEIGHTED_AVERAGE >= 60)
                  outputFile.println("Congradulations " + name + " passed the class!");
               else
                  outputFile.println(name + " failed the class");
               
               outputFile.println("-------------------------------------------------------");
               
               keyboard.nextLine();                    // consume leftover newline
               System.out.print("Do you want to enter another student? (y/n): ");
               moreStudents = keyboard.nextLine().charAt(0);

         } while (moreStudents == 'y' || moreStudents == 'Y');
               
         
            System.out.println("Thank you Faculty for using my program!!");
         
            outputFile.close();               // Close File
      }
   }
            
      
      
      
