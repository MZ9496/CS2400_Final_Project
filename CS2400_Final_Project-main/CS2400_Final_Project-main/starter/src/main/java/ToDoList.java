import java.io.PrintWriter;
import java.io.IOException;
import java.util.*;

//This class implements the data structures(linked-lists and queues) that will be used in our final demo. It also implements various methods that will be used in our final interactive demo.
public class ToDoList 
{   
    /*Defines two fields, toDoList, a linked-list of type Task, and listQueue, a queue of type Task. Both can store multiple tasks at a time, thus allowing the user to
     add multiple tasks and making it easier to retrieve, view, modify, and delete tasks.
    */
    protected LinkedList<Task> toDoList;
    protected Queue<Task> listQueue;
    
    //This default constructor initializes the linked-list and queue, both of type Task. These two data structures are foundational to our final interactive demo and the methods in this class
    public ToDoList()
    {
        toDoList = new LinkedList<Task>();
        listQueue = new LinkedList<Task>();
    }
    
    /*Adds a task to the linked-list toDoList. It takes 3 parameters, taskTItle, taskDescription, and dueDate. In the argument of toDoList.add, it calls the 3-argument
     constructor defined in Task.java. Thus, each node in the linked list represents a single task (its fields and methods)
    */
    public void addTask(String taskTitle, String taskDescription, String dueDate)
    {
        toDoList.add(new Task(taskTitle, taskDescription, dueDate));
    }
    
    /*This method displays all tasks at once, using the printTask method defined in Task.java. It first checks whether the linked-list is empty. If so, then the program will print
     out a message letting the user know their to-do list is empty and then terminate the method.
    */
    public void displayAllTasks()
    {
        if(toDoList.size() == 0)
        {
            System.out.println("Your to-do list is empty, please add at least one task.");
            return;
        }
        else
        {
           for(int i = 0 ; i < toDoList.size() ; i++)
           {
               Task currentTask = toDoList.get(i);
               currentTask.printTask();
           }
        }
    }
    
    /* This method allows thew user to view each task one at a time. It passes a scanner as an argument (which will be used in our final demo). It first checks whether thr linked list
     is empty. If so, it prints out a message letting the user know their to-do list is empty. If not, then it transfers every task in the linked-list into the Queue listQueue. It then
     tells the user to type 1 to view next task or 2 to quit. If they type 1, it first checks whether the queue is empty, signaling the user has viewed all tasks already. If so, it acknowledges
     that the user has viewed all tasks and terminates the method. If not, it removes the task from the front of the queue and prints out the task using the method printTask().
     If the user types 2, then the queue is cleared and the method terminates. Else, if the user types anything else, it tells the user they typed invalid input, clears the queue, and 
    terminates the method. In our final demo, there will be a way for the user to try again, but that will be defined in application.java
    */
    public void viewTaskOneAtTime(Scanner keyboard)
    {
        if(toDoList.size() == 0)
        {
            System.out.println("Your to-do list is empty, please add at least one task.");
            return;
        }
        else
        {
            int userChoice = 1;

            for(int i = 0 ; i < toDoList.size() ; i++)
            {
                Task currentTask = toDoList.get(i);
                listQueue.offer(currentTask);
            }

            while(userChoice == 1 || userChoice == 2)
            {
                System.out.println("Enter either 1 to view next item in your to do list or enter 2 to quit.");
                userChoice = readInt(keyboard);

                if(listQueue.isEmpty())
                {
                    System.out.println("No more items left to display. Exiting...");
                    break;
                }

                if(userChoice == 1)
                {
                    Task currentTask = listQueue.poll();
                    currentTask.printTask();

                }
                else if(userChoice == 2)
                {
                    System.out.println("Exiting...");
                    listQueue.clear();
                    break;
                }
                else
                {
                    System.out.println("Please try again. The valid inputs are either 1 or 2. Please select the option to view each task one at a time to try again.");
                    listQueue.clear();
                }
            }
            
        }
    }
    
    /*This method takes in a ID number for a specified task and marks the tasks as completed. It first checks whether the linked-list is empty and throws an NullPointerException if so.
    Then it calls findTaskByID to ensure the task ID exists and if not, throws an IndexOutOfBoundsException. Finally, it changes it status to complete using changeStatusToComplete() from task.java, and then acknowledges the action to the user.
    */
    public void markTaskAsComplete(int idNum) throws NullPointerException, IndexOutOfBoundsException
    {
         if(toDoList.isEmpty())
        {
            throw new NullPointerException("Your to-do list is empty, please add at least one task.");
        }
        Task currentTask = findTaskByID(idNum);
        if(currentTask == null)
        {
            throw new IndexOutOfBoundsException("Invalid input, the Task ID number you entered does not exist.");
        }
        
        currentTask.changeStatusToComplete();
        System.out.println("The specified task has been marked as complete");
    }
    

    /*This method takes in a ID number for a specified task and marks the tasks as in-progress. It first checks whether the linked-list is empty and throws an NullPointerException if so.
    Then it calls findTaskByID to ensure the task ID exists and if not, throws an IndexOutOfBoundsException. Finally, it changes it status to in-progress using changeStatusToInProgress() from task.java, and then acknowledges the action to the user.
    */
    public void markTaskAsInProgress(int idNum) throws NullPointerException, IndexOutOfBoundsException
    {
        if(toDoList.isEmpty())
        {
            throw new NullPointerException("Your to-do list is empty, please add at least one task.");
        }
        Task currentTask = findTaskByID(idNum);
        if(currentTask == null)
        {
            throw new IndexOutOfBoundsException("Invalid input, the Task ID number you entered does not exist.");
        }
        
        currentTask.changeStatusToInProgress();
        System.out.println("The specified task has been marked as in-progress");
    }
    
    /*This method filters all of the user's defined tasks by in-progress. The queue listQueue is used to store all of the tasks marked in-progress. Then the program verifies whether
    the queue is empty. If so, this means that there are no tasks that are marked in-progress, and then terminates the method. If not, the method uses a while loop and removes the
    task in front of the queue and prints out that task until the queue is empty. To be safe, the program calls the remove method for the queue before finishing to ensure the queue
    is empty.
    */
    public void filterByInProgress()
    {
        Task currentTask;

        for(int i = 0 ; i < toDoList.size() ; i++)
        {
            currentTask = toDoList.get(i);
            if(currentTask.getStatus().equals("In Progress"))
            {
                listQueue.offer(currentTask);
            }
        }
        
        if(listQueue.isEmpty())
        {
            System.out.println("Either your to-do list is empty or no tasks are marked as in progress.");
            System.out.println("Please verify that your list has at least one task and that you have at least one task marked as in progress.");
            return;
        }
        
        while(!listQueue.isEmpty())
        {
            currentTask = listQueue.poll();
            currentTask.printTask();
        }

        listQueue.clear();
    }

    /*This method filters all of the user's defined tasks by completed. The queue listQueue is used to store all of the tasks marked completed. Then the program verifies whether
    the queue is empty. If so, this means that there are no tasks that are marked completed, and then terminates the method. If not, the method uses a while loop and removes the
    task in front of the queue and prints out that task until the queue is empty. To be safe, the program calls the remove method for the queue before finishing to ensure the queue
    is empty.
    */
    public void filterByCompleted()
    {
        Task currentTask;

        for(int i = 0 ; i < toDoList.size() ; i++)
        {
            currentTask = toDoList.get(i);
            if(currentTask.getStatus().equals("Complete"))
            {
                listQueue.offer(currentTask);
            }
        }

        if(listQueue.isEmpty())
        {
            System.out.println("Either your to-do list is empty or no tasks are marked as complete.");
            System.out.println("Please verify that your list has at least one task and that you have at least one task marked as complete.");
            return;
        }

        while(!listQueue.isEmpty())
        {
            currentTask = listQueue.poll();
            currentTask.printTask();
        }

        listQueue.clear();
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
    
    //This method verifies a specified task ID exists in the linked list. If not, it returns null. If so, it returns the task with the specified ID.
    private Task findTaskByID(int idNum)
    {
        for(Task currentTask : toDoList)
        {
            if(currentTask.getTaskID() == idNum)
            {
                return currentTask;
            }

        }
        return null;
    }

    //This method allows the user to update task fields
    public void updateTask(int idNum, String newTitle, String newDescription, String newDate)
    {

        Task currentTask = findTaskByID(idNum);

        currentTask.setTaskTitle(newTitle);
        currentTask.setTaskDescription(newDescription);
        currentTask.setDueDate(newDate);

        System.out.println("Task has been updated!");

    }

    //This method allows the user to delete Tasks
    public void deleteTask(int idNum)
    {

        Task currentTask = findTaskByID(idNum);

        if(currentTask != null){

            toDoList.remove(currentTask);
            System.out.println("Task has been deleted!");

        } else {

            System.out.println("No Task to delete!");

        }

    }

    //This method allows the user to find a specific Task by ID and print it
    public void searchTask(int idNum)
    {

       Task selectedTask = findTaskByID(idNum);
        if(selectedTask != null)
        {
        selectedTask.printTask();
        }
        else
        {
           System.out.println("The ID number you entered does not exist. Please try again.");
        }
        
    }

    //This method sorts the tasks on the list into alphabetical order
    public void sortByTitle()
    {

        toDoList.sort(Comparator.comparing(Task::getTaskTitle, String.CASE_INSENSITIVE_ORDER));

        for(int i = 0 ; i < toDoList.size() ; i++)
           {
               Task currentTask = toDoList.get(i);
               currentTask.printTask();
           }

    }

    //This method saves the to-do list on a text file
    private static final String FILE_NAME = "toDoList.txt";

    public void saveTxt()
    {

        try(PrintWriter writer = new PrintWriter(FILE_NAME))
        {

            for(int i = 0; i < toDoList.size(); i++){

                writer.println("Task ID: " + (i + 1) + "      Task Title: " + toDoList.get(i).getTaskTitle() + "       Task Description: " + toDoList.get(i).getTaskDescription() + "       Due Date: " + toDoList.get(i).getDueDate());

            }

            writer.close();
            
            System.out.println("Tasks successfully saved to text file!");

        } catch (IOException e) {

            System.out.println("oops! Something went wrong saving the text file...");

        }

    }


}

