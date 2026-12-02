Project Title: To-Do List

Problem: Create a program that allows a user to create tasks, update tasks, mark tasks as complete (without removing them) , prioritize tasks, search for a certain task, and delete a task. Invalis user input must be handled to avoid the program from crashing.

Features: Given input from the user: Add Task, Display all Tasks, Display Tasks one at a time, Mark Tasks as Complete, Mark Tasks as In-Progress, Filter by Completed Tasks, Filter by In-Progress Tasks.

Requirements: Java 17 (or older) installed, an Integrated Development Environment (IDE) such as VS Code, the project folder downloaded from the github repository: https://github.com/MZ9496/CS2400_Final_Project 

Set-up: All source code is located within src\main\java. This includes Task.java and ToDoList.java. The main demo is located within src\test\java and is called application.java. Click on that java file, compile it, and run the program. It should begin and display the following:

Welcome! This program allows you to make, manage, update, modify, filter, sort, and delete to-do lists. 
Please make one of the following selections
 Add Task(1)
 Display All Tasks(2)
 Display Tasks one at a time(3)
 ...

 From here, just type the integer value corresponding to a particular action. For example, if i want to add a task, I would type 1 on my keyboard and hit enter.

 Test Commands / Sample Output: 
 
 1. Say I type a string, such as "Dog", instead of an integer, when the program asks for me to make a selection. The expected output is...
 Invalid input. Please enter an integer value

 2. Say that I type another string right after, such as "Cat". The expected output should still be...
 Invalid input. Please enter an integer value

 3. Say that I type a integer way outside the range, such as 1000000, the expected output should be... 
 Exiting program.

