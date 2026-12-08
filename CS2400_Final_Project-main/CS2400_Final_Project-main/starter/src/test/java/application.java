import java.util.*;
import java.util.Scanner;

//This is our final, interactive demo, which implements the fields and methods defined in Task.java and ToDoList.java
public class application
{
    public static void main(String[] args)
    {   
        //Initializes an instance of a scanner object and ToDoList (the class that contains the data structures and the methods related to it)
        System.out.println("Welcome! This program allows you to make, manage, update, modify, filter, sort, and delete to-do lists. ");
        Scanner keyboard = new Scanner(System.in);
        ToDoList list = new ToDoList();
        int userChoice = 0;
        
        //this do-while loop runs as long as the user inputs a number within the boundaries (1-7)
        //Liam, when you add a new action, define it as action 8 (and so on), and change the loops condition to userChoice<=8 (and so on)
        do
        {   
            //Prompts the user to make a selection to perform a specifc action related to the to-do lists. Uses readInt(scanner keyboard) to validate user's input.
            System.out.println("Please make one of the following selections");
            System.out.println(" Add Task(1)\n Display All Tasks(2)\n Display Tasks one at a time(3)\n Mark Task as Complete(4)\n Mark Task as In-Progress(5)\n Filter by Completed Tasks(6)\n Filter by Tasks In-Progress(7)\n Update a Task(8)\n Delete a Task(9)\n Search for a Task(10)\n Sort tasks Alphabetically(11)\n Save Task List as txt(12)\n Exit(Enter any number besides 1-12)");
            userChoice = readInt(keyboard);
           
            //Prompts user to define the title, description, and due date of their new task. Calls the addTask method with the user-defined inputs as its arguments
            if(userChoice == 1)
            {
                keyboard.nextLine();
                 System.out.println("Please enter the title of your task.");
                 String userTitle = keyboard.nextLine();
                 System.out.println("Please enter the description of your task.");
                 String userDescription = keyboard.nextLine();
                 System.out.println("Please enter due date of your task");
                 String userDate = keyboard.nextLine();
                 list.addTask(userTitle, userDescription, userDate);
            }
            //Displays all the user's created tasks at once
            else if(userChoice == 2)
            {
                 list.displayAllTasks();
            }
            //Passes the scanner object defined at the start of the program, allowing the user to view tasks one at a time.
            else if(userChoice == 3)
            {
                list.viewTaskOneAtTime(keyboard);
            }
            /*First displays all tasks marked as in-progress then prompts the user to input the ID number of the task they wish to mark as complete. Uses try/catch statement
            to verify that the input is valid. If not, it print out the error message defined in todolist.java
            */
            else if(userChoice == 4)
            {  
                list.filterByInProgress();
                System.out.println("Please enter the ID number of the task you wish to be marked as complete.");
                int userNum = readInt(keyboard);

                try
                {
                list.markTaskAsComplete(userNum);
                }
                catch(NullPointerException | IndexOutOfBoundsException e)
                {
                    System.out.println(e.getMessage());
                }
            }
            /*First displays all tasks marked as completed then prompts the user to input the ID number of the task they wish to mark as in-progress. Uses try/catch statement
            to verify that the input is valid. If not, it print out the error message defined in todolist.java
            */
            else if(userChoice == 5)
            {
                list.filterByCompleted();
                System.out.println("Please enter the ID number of the task you wish to be marked as in-progress.");
                int userNum = readInt(keyboard);
                try
                {
                list.markTaskAsInProgress(userNum);
                }
                catch(NullPointerException | IndexOutOfBoundsException e)
                {
                    System.out.println(e.getMessage());
                }
            }
            //Filters user's created tasks by completed
            else if(userChoice == 6)
            {
                list.filterByCompleted();
            }
            //Filters user's created tasks by in-progress
            else if(userChoice == 7)
            {
                list.filterByInProgress();            
            }
            //Allows user to update task fields
            else if(userChoice == 8)
            {

                System.out.println("Please enter the ID number of the task you wish to update.");
                int userNum = readInt(keyboard);
                
                keyboard.nextLine();
                System.out.println("Enter new Title: "); 
                String newTitle = keyboard.nextLine();

                System.out.println("Enter new Description: "); 
                String newDescription = keyboard.nextLine();

                System.out.println("Enter new Due Date: "); 
                String newDate = keyboard.nextLine();

                list.updateTask(userNum, newTitle, newDescription, newDate);
             

            }
            //Allows user to delete a task by ID
            else if(userChoice == 9)
            {

                System.out.println("Enter the ID number of the task you want to delete: ");
                int userNum = readInt(keyboard);

                list.deleteTask(userNum);
           
            }
            //Allows user to search for a task by ID
            else if(userChoice == 10)
            {
                
                System.out.println("Enter the ID number of the task you want to print: ");
                int userNum = readInt(keyboard);

                list.searchTask(userNum);
                             
            }
            //Allows user to sort and then view tasks alphabetically by title
            else if(userChoice == 11)
            {
                list.sortByTitle();
               
            }
            //Allows user to save all the tasks to a text file
            else if(userChoice == 12)
            {
                list.saveTxt();
              
            }
            //If user types any number outside the boundaries (1-12), then the program will terminate.
            else
            {
                System.out.println("Exiting program.");
                keyboard.close();
                System.exit(0);
            }
        }while(userChoice > 0 && userChoice <=12);
    }
    
    //This method verifies that the user input is valid. Thus, if a string is typed, it will prompt the user to try their selection again until they inputted a valid value
    private static int readInt(Scanner keyboard)
    {
        while(!keyboard.hasNextInt())
        {
            System.out.println("Invalid input. Please enter an integer value");
            keyboard.next();
        }
        return keyboard.nextInt();
    }
}
