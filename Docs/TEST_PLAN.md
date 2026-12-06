- Test Categories:

1. Type Mismatch (Ex: String for an expected Integer Input)

- In main menu, screen, typing a string such as "Pizza"

Full Expected Output:

Welcome! This program allows you to make, manage, update, modify, filter, sort, and delete to-do lists. 
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)
Pizza
Invalid input. Please enter an integer value

- Typing a special character right after, such as '$'

Full Expected Output:

Welcome! This program allows you to make, manage, update, modify, filter, sort, and delete to-do lists. 
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)
Pizza
Invalid input. Please enter an integer value
$
Invalid input. Please enter an integer value

- Typing a String when displaying tasks one at a time, such as "Burger"

Full Expected Output: 

Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)
3
Enter either 1 to view next item in your to do list or enter 2 to quit.
Burger
Invalid input. Please enter an integer value
Burger
Invalid input. Please enter an integer value
2
Exiting...
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)

2. Out of Bounds Testing

- Typing a number outside the final integer value dedicated for a player action, such as 10000

Full Expected Output:

Welcome! This program allows you to make, manage, update, modify, filter, sort, and delete to-do lists. 
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)
10000
Exiting program.

- When displaying tasks one at a time, typing an invalid integer, such as 5

Full Expected Output:

Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)
3
Enter either 1 to view next item in your to do list or enter 2 to quit.
5
Please try again. The valid inputs are either 1 or 2. Please select the option to view each task one at a time to try again.
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)

 - Entering an invalid task ID number when trying to mark a task as complete

 Full Expected Output:

Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)
4
Task ID: 1      Task Title: Clean Bathroom      Task Description: Clean sink, wipe counters, spray mirrors      Due Date: December 9th     Status: In Progress

Task ID: 2      Task Title: Study for Physics   Task Description: Review previous exam problems and conceptional Questions Due Date: December 10th Status: In Progress

Task ID: 3      Task Title: Cook Dinner Task Description: Get the ingredients from the store to make pasta      Due Date: December 12th    Status: In Progress

Please enter the ID number of the task you wish to be marked as complete.
8
Invalid input, please input an ID between 1 and the ID value of the last task you added.
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)

3. Empty Linked List or Queue

- Trying to view all tasks without adding a task

Full Expected Output:

Welcome! This program allows you to make, manage, update, modify, filter, sort, and delete to-do lists. 
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)
2
Your to-do list is empty, please add at least one task.
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)

 - Marking a Task as Complete when there are no tasks

 Full Expected Output:

 Welcome! This program allows you to make, manage, update, modify, filter, sort, and delete to-do lists. 
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)
4
Either your to-do list is empty or no tasks are marked as in progress.
Please verify that your list has at least one task and that you have at least one task marked as in progress.
Please enter the ID number of the task you wish to be marked as complete.

- Filter by Tasks by In-Progress when there are no tasks

Full Expected Output:

Welcome! This program allows you to make, manage, update, modify, filter, sort, and delete to-do lists. 
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)
7
Either your to-do list is empty or no tasks are marked as in progress.
Please verify that your list has at least one task and that you have at least one task marked as in progress.
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)

 - Filter tasks by completed when there are no tasks marked as completed

 Full Expected Output:

 Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)
6
Either your to-do list is empty or no tasks are marked as complete.
Please verify that your list has at least one task and that you have at least one task marked as complete.
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 Mark Task as Complete(4)
 Mark Task as In-Progress(5)
 Filter by Completed Tasks(6)
 Filter by Tasks In-Progress(7)
 Exit(Enter any number besides 1-7)