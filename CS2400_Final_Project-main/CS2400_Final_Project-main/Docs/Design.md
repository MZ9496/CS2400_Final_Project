Data Structures Used In To-Do List:

1. Linked-List (Built-in Java Linked List)

- Defined as type Task, which includes fields and methods in Task.java (ex: task name, task ID, task description, task status, task due date)
- Utilized Linked Lists because it includes dynamic resizing, therefore not having to worry about caping the amount of tasks the user can add
- Linked Lists having dynamic resizing helps utilize space more efficently, as unlike using traditional arrays, there won't be any unusued slots
- Utilized primarly in the following methods in ToDoList.java: addTask(), displayAllTasks(), markTaskAsComplete(), markTaskAsInProgress()
- Unless the user decides to delete every single task, the linked-list is persistant, meaning that it won't be cleared at the end of each method using the linked-list

2. Linked Queues (Using Built-In Java Queues and Linked List)

- Also defined as Type Task, which includes the fields and methods in Task.java (ex: task name, task ID, task description, task status, task due date)
- Utilizing Linked Queue allows our team not to worry about caping the size of the queue due to dynamic resizing and therefore utilizes space more efficently
- Utilized primarly in the following methods in ToDoList.java: viewTaskOneAtTime(), filterByCompleted(), filterByInProgress()
- Is utilized as a temporary data structure, meaning that it is used to copy certain contents in the linked-list to perform certain actions and is cleared once that action is
completed. Allows for it to be reused as the queue will be empty each time the program starts to use it
- The queue copying the contents of our linked-list is utilized so to prevent any unexpected mutation of our linked-list. For example, when filtering by completed tasks, the
linked list won't remove any tasks marked as in-progress. Rather, the tasks marked as complete are copied from the linked list into the linked queue.

Program Invarients:

1. The first ID number will always be 1. In general, ID numbers will be positive, natural numbers
2. The program will increment the variable idNum by one for each task. So task 1 has an ID number of 1, task 2 has an ID number of 2, etc.
3. Every task will include a task ID (int), task title (string), task description (string), due date (string), and status (string)
4. The user will never be able directly modify the task ID or task status. However, the user can change the task status indirectly via the markTaskAsComplete()
method in ToDoList.java
5. The format to print out tasks will be the same throughout the program as each time task(s) need to be printed, the printTask() method is called.
6. The Linked List will be the data structure used to store all of the user's tasks. It is persistant, meaning that the linked list will never be emptied after calling
the various methods in ToDoList.java (unless the user has not added any tasks or the user deletes all of their tasks) 
7. The Linked Queue is primarly used to copy the some, or even all of the contents in the linked list. For example, our queue is used in filterByCompleted() by adding all of
the tasks whose task status is marked as completed into the queue. From there, the queue is dequeued and its contents are printed using printTask() until the queue is empty.
8. The Linked Queue is always emptied before the end of any method using the linked queue. In our program, the queue is more of a temporary data structure that is only
utilized within methods requiring the used of our linked queue. It is emptied so it can be utilized again and again within our methods.
9. A do-while loop is used in our final demo to ensure that the user can perform as many actions as they wish.
10. Any string typed within the main menu screen (where the user is prompted to select an option), will cause the program to acknowledge the type mismatched input and 
ask the user to type a valid integer value until they do so.
11. In general, edge cases, such as an empty linked-list / queue and invalid user input are properly handled in our program via loops and exception handling