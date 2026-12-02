
//This class defines what an individual task is. It defines its fields, setter and getter methods, and a method to print out every field related to an individual task.
public class Task 
{
    /*The fields related to a task. idNum is a static variable that indicates the next valid ID number for a task. taskID is the actual ID for a specified task. taskTitle represents
    the title of the task. taskDescription represents the more specific details of each task. dueDate represents when the task is supposed to be completed (according to the user),
    status represents whether a task is in-progress or complete.
    */
    protected static int idNum = 0;
    protected int taskID;
    protected String taskTitle;
    protected String taskDescription;
    protected String dueDate;
    protected String status;
    
    //This default constructor initializes the defualt values of a task. Used for testing purposes only. Not included in final demo: application.java.
    public Task() 
    {
        this.taskTitle = "Default Title";
        this.taskDescription = "Default Description";
        this.dueDate = "1/1/2000";
        this.status = "In Progress";
        idNum = idNum + 1;
        this.taskID = idNum;
    }
    /*  This constructor takes in 3 parameters: the title of the task, the description of the task, and the due date of the task. In our final demo, the user will provide these parameters.
    Additionally, it sets the status to "In-Progress" (can be changed by user in final demo), increments the static variable idNum by 1 and then assigns that value to taskID, the id number of 
    the newly created task object.
    */
    public Task(String taskTitle, String taskDescription, String dueDate)
    {
        this.taskTitle = taskTitle;
        this.taskDescription = taskDescription;
        this.dueDate = dueDate;
        this.status = "In Progress";
        idNum = idNum + 1;
        this.taskID = idNum;
    }
    
    //Returns the static variable idNum, which represents the next valid ID number for a task
    public static int getIDNum()
    {
        return idNum;
    }
    
    //Returns the id number of the specified task
    public int getTaskID()
    {
        return taskID;
    }
    
    //Returns the title of a specified task.
    public String getTaskTitle()
    {
        return taskTitle;
    }
    
    //Allows to change the title of a specified task.
    public void setTaskTitle(String taskTitle)
    {
        this.taskTitle = taskTitle;
    }
    
    //Returns the description of a specified task
    public String getTaskDescription()
    {
        return taskDescription;
    }
    
    //Allows to change the description of a specified task
    public void setTaskDescription(String taskDescription)
    {
        this.taskDescription = taskDescription;
    }
    
    //Returns the due date of a specified task
    public String getDueDate()
    {
        return dueDate;
    }
    
    //Allows to change the due date of a specified task.
    public void setDueDate(String dueDate)
    {
        this.dueDate = dueDate;
    }
    
    //Gets the status of a task (either in-progress or completed)
    public String getStatus()
    {
        return status;
    }
    
    //Changes the task status from in-progress to complete
    public void changeStatusToComplete()
    {
        status = "Complete";
    }
    
    //Changes the task status from complete to in-progress
    public void changeStatusToInProgress()
    {
        status = "In Progress";
    }
    
    //Prints the task ID, task title, task description, due date, and status on a formatted, single-line
    public void printTask()
    {
        System.out.println("Task ID: " + taskID + "\tTask Title: " + taskTitle + "\tTask Description: " + taskDescription + "\tDue Date: " + dueDate + "\tStatus: " + status + "\n");
    }

}
