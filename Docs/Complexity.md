Task.java:

- public Task() && public Task(String taskTitle, String TaskDescription, String dueDate) ->
Variable Assignment and incrementation for the 2nd constructor -> O(1) time
- getIDNum() -> Retrieving a stored variable -> O(1) time
- getTaskID() -> Retrieving a stored variable -> O(1) time
- getTaskTitle() -> Retrieving a stored variable -> O(1) time
- setTaskTitle() -> Variable assignment -> O(1) time
- getTaskDescription() -> Retrieving a stored variable -> O(1) time
- setTaskDescription() -> Variable assignment -> O(1) time
- getDueDate() -> Retrieving a stored variable -> O(1) time
- setDueDate() -> Variable Assignment -> O(1) time
- getStatus() -> Retrieving a stored variable -> O(1) time
- changeStatusToComplete() -> Variable Assignment -> O(1) time
- changeStatusToInProgress() -> Variable Assignment -> O(1) time
- printTask() -> Prints to standard output, retrieves stored variables -> O(1) time

ToDoList.java:

- public ToDoList() -> Variable assignment to create linked list and queue -> O(1) time
- addTask() -> Adds task to linked list by calling 2nd constructor in task.java -> O(1) time
- displayAllTasks() -> Conditional Statement before loop (O(1)) and For Loop (dependent on size of
linked list) (O(n)), gets each element in linked list in loop (O(n)) -> O(n^2) time
- viewTaskOneAtTime() -> Conditional Statement before loop (O(1)), A For Loop which adds all tasks
to the linked queue (O(n)), While Loop (dependent on both size of queue and amount of tasks user 
views) (O(n)), gets each element in linked list in loop (O(n)) calls readInt() method (O(n)), 
Queue being cleared (O(n)) -> O(n^2) time
- markTaskAsComplete() -> Conditional Statement outside loop X2 (O(1)), Comparison using Relational
Operators in conditional statement (O(1)), Variable Assignment, calling findTaskByID() method O(n),
calling changeStatusToComplete() method (O(1)), Print defined message (O(1)) -> O(n)
time
- markTaskAsInProgress() -> Conditional Statement outside loop X2 (O(1)), Comparison using 
Relational Operators in conditional statement (O(1)), Variable Assignment, calling findTaskByID() 
method O(n), calling changeStatusToInProgress() method (O(1)), Print defined message (O(1)) -> O(n)
time
- filterByInProgress() -> Variable deceleration, For loop dependent on size of linked list (O(n)),
Conditional Statement inside for loop (O(n)), adding tasks to queue within loop (O(n)), 
Conditional Statement outside loop checking if queue is empty (O(1)), While loop that runs 
depending on size of queue (O(n)), dequeuing (O(1)), clearing queue (O(n)) -> O(n^2) time
- filterByCompleted() -> Variable deceleration, For loop dependent on size of linked list (O(n)),
Conditional Statement inside for loop (O(n)), adding tasks to queue within loop (O(n)), 
Conditional Statement outside loop checking if queue is empty (O(1)), While loop that runs 
depending on size of queue (O(n)), dequeuing (O(1)), clearing queue (O(n)) -> O(n^2) time
- readInt() -> While loop that runs depending on the amount of times a user does not enter an
integer value -> O(n) time
- findTaskByID() -> For loop dependent on size of linked list (O(n)), conditional statement in loop
(O(n)), return task (O(1)) -> O(n) time