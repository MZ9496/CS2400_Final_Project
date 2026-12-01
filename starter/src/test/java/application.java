import java.util.*;
import java.util.Scanner;

public class application
{
    public static void main(String[] args)
    {
        System.out.println("Welcome! This program allows you to make, manage, update, modify, filter, sort, and delete to-do lists. ");
        Scanner keyboard = new Scanner(System.in);
        ToDoList list = new ToDoList();
        int userChoice = 0;

        do
        {
            System.out.println("Please make one of the following selections");
            System.out.println(" Add Task(1)\n Display All Tasks(2)\n Display Tasks one at a time(3)\n Mark Task as Complete(4)\n Mark Task as In-Progress(5)\n Filter by Completed Tasks(6)\n Filter by Tasks In-Progress(7)\n Exit(Enter any number besides 1-7)");
            userChoice = readInt(keyboard);
           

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
            else if(userChoice == 2)
            {
                 list.displayAllTasks();
            }
            else if(userChoice == 3)
            {
                list.viewTaskOneAtTime(keyboard);
            }
            else if(userChoice == 4)
            {
                list.filterByInProgress();
                int userNum = keyboard.nextInt();

                try
                {
                list.markTaskAsComplete(userNum);
                }
                catch(NullPointerException | IndexOutOfBoundsException e)
                {
                    System.out.println(e.getMessage());
                }
            }
            else if(userChoice == 5)
            {
                list.filterByCompleted();
                int userNum = keyboard.nextInt();
                try
                {
                list.markTaskAsInProgress(userNum);
                }
                catch(NullPointerException | IndexOutOfBoundsException e)
                {
                    System.out.println(e.getMessage());
                }
            }
            else if(userChoice == 6)
            {
                list.filterByCompleted();
            }
            else if(userChoice == 7)
            {
                list.filterByInProgress();            
            }
            else
            {
                System.out.println("Exiting program.");
                keyboard.close();
                System.exit(0);
            }
        }while(userChoice > 0 && userChoice <=7);
    }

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
