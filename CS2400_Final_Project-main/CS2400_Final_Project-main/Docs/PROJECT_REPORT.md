- Project Title: To-Do List

- Team Member Contributions:
  
  1. Matthew Zelaya - Programmed the Task Class (its fields, methods, and constructors), Within
  ToDoList.java, I programmed the 2 helper methods (readInt() and findTaskByID()), created the
  fields and constructors, and added methods to add a task, view all tasks, view tasks one at
  a time, marking tasks as complete/ in-progress, and filtering tasks by complete/ in-progress. In 
  application.java, created the loop logic within our main demo and implemented all of my methods
  from ToDoList.java

  2. Liam - Programmed several methods within ToDoList.java used to update task fields, delete
  tasks from the list, search for specific tasks and output, sort the tasks into alphabetical
  order by title, and provide the user the option to save the list as a text file. In
  applications.java, I also updated the menu to include access to these additional methods.

- Github Repository URL: https://github.com/MZ9496/CS2400_Final_Project

- Selected Difficulty: Easy

- Date: 12/10/26

- Problem: Create a program that allows a user to create tasks, update tasks, mark tasks as 
complete (without removing them) , prioritize tasks, search for a certain task, and
 delete a task. Invalid user input must be handled to avoid the program from crashing.

- Intended Audience: There is a diverse audience for our program. One example are students
who need an application to list out all the schoolwork they need to complete or exams to
study for. Another are individuals who need a place to keep track of the household chores and
errands they need to complete.

- Input/Output Constraints:

   1. On the main menu screen, an integer value is the only data type accepted. If a string value
   is typed, then the program will ask the user to type their response again.
   2. When trying to mark a task as complete or in-progress, if the user enters a task ID that does
   not exist, the program will tell the user that the task ID will not exist
   3. When trying to mark a task as complete or in-progress, if the user enters a string, then the
   program will prompt the user to try again
   4. When viewing tasks one at a time, typing a string will cause the program to prompt the user
   to try again. If an integer besides 1 or 2 are entered, the program acknowledges the user's 
   error and exits the method. From there, the user can select the option to view a task one at na 
   time and try again.
   5. When the user tries to add a task, all input is treated as Strings, including numbers. This
   gives the user a lot of flexibility with how they populate their tasks.
   6. Everytime a task is printed to standard output, printTask() is called. Thus, the output
   remains consistent and there is no way for the user to modify the output.

- Assumptions

   1. All fields in each task, except for the Task ID, are treated as Strings
   2. A Task ID will always be >= to 1 and cannot be decremented, only incremented
   3. A user cannot modify the Task ID
   4. The linked list will remain populated with tasks as long as the user does not explicitly
   delete all of their tasks. Thus, any methods called (except deleting Tasks) will not mutate
   the linked list directly
   5. The queue in our program will be empty unless a method that uses our queue is called. If so,
   the queue is cleared before the method terminates
   6. The user cannot set a custom task status, thus it can only by in-progress or completed.

- Core Searching / Sorting Algorithms:
1. Searching by Task ID has a user inputted integer as the argument. It iterates through the linked list to find the corresponding task ID. If it exists, it prints out the     
contents of the task using the printTask() method. If not, it returns null and prints to the user that the task ID does not exist.
2. When filtering by complete, the program iterates through the linked list and adds any task in the list whose status is marked as complete to the queue. Then, the program 
checks whether the queue is empty. Ifso, it means no tasks are marked as complete and the program and the program acknowledges it to the user and exits the method. If the 
queue is full, it removes the task at the front of the queue and prints it using printTask(), repeating it until the queue is empty.
3. When sorting tasks by title, our algorithm sorts the linked-list alphabetically using the built-in Comparator functionality and ignoring case-sensitivity. It then iterates 
through the sorted linked list and prints out all of the tasks, now sorted alphabetically.

- Demo Video Link: https://www.youtube.com/watch?v=pOAvjpyMaKM  

- Generative AI use: Both Claude Code and Integrated Github Copilot in VS Code were used in this
program for assisiting in debugging our code and ensuring that any potential user input
would not cause the program to throw an unhandled exception and crash the program. AI was used
to develop the readInt() and findTaskByID() methods. Claude Code generated the J-Unit tests for ToDoList.java. Overall, The core program logic and data structures within our 
program were developed by humans and without the use of generative AI.