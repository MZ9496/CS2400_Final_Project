import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Scanner;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/**
 * Automated JUnit 5 tests for ToDoList.java.
 *
 * ToDoList prints its results to System.out, so each test captures standard output and
 * asserts on both the printed text and the state of the linked list (toDoList) and the
 * queue (listQueue). Task.idNum is a shared static counter, so it is reset before each test.
 */
class ToDoListJUnitTest
{
    private static final String SAVE_FILE = "toDoList.txt";
    private static final String BACKUP_FILE = "toDoList.txt.junit-backup";

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream captured;
    private ToDoList list;

    @BeforeEach
    void setUp() throws IOException
    {
        Task.idNum = 0;
        list = new ToDoList();
        captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured));

        // saveTxt() writes toDoList.txt in the working directory; protect any real file the user has.
        Path save = Paths.get(SAVE_FILE);
        if (Files.exists(save))
        {
            Files.move(save, Paths.get(BACKUP_FILE), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    @AfterEach
    void tearDown() throws IOException
    {
        System.setOut(originalOut);

        Files.deleteIfExists(Paths.get(SAVE_FILE));
        Path backup = Paths.get(BACKUP_FILE);
        if (Files.exists(backup))
        {
            Files.move(backup, Paths.get(SAVE_FILE), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    // ---------- helpers ----------

    private String output()
    {
        return captured.toString().replace("\r\n", "\n");
    }

    private void clearOutput()
    {
        captured.reset();
    }

    private void addThreeTasks()
    {
        list.addTask("Clean Bathroom", "Clean the toilet and mirrors", "December 3rd");
        list.addTask("Grocery Store", "Buy beef, potatoes, carrots", "December 4th");
        list.addTask("Vacuum", "Kitchen and living room", "December 7th");
    }

    private static int count(String text, String part)
    {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(part, index)) != -1)
        {
            count++;
            index += part.length();
        }
        return count;
    }

    // =====================================================================
    // Construction and addTask
    // =====================================================================

    @Nested
    @DisplayName("Construction and addTask")
    class AddTaskTests
    {
        @Test
        @DisplayName("A new ToDoList starts with an empty linked list and an empty queue")
        void newList_isEmpty()
        {
            assertEquals(0, list.toDoList.size());
            assertTrue(list.listQueue.isEmpty());
        }

        @Test
        @DisplayName("addTask appends tasks to the end, in order, with sequential IDs")
        void addTask_appendsInOrderWithSequentialIds()
        {
            addThreeTasks();

            assertEquals(3, list.toDoList.size());
            assertEquals("Clean Bathroom", list.toDoList.get(0).getTaskTitle());
            assertEquals("Grocery Store", list.toDoList.get(1).getTaskTitle());
            assertEquals("Vacuum", list.toDoList.get(2).getTaskTitle());
            assertEquals(1, list.toDoList.get(0).getTaskID());
            assertEquals(2, list.toDoList.get(1).getTaskID());
            assertEquals(3, list.toDoList.get(2).getTaskID());
        }

        @Test
        @DisplayName("New tasks start as In Progress")
        void addTask_newTaskIsInProgress()
        {
            list.addTask("A", "a", "d");

            assertEquals("In Progress", list.toDoList.get(0).getStatus());
        }

        @Test
        @DisplayName("Duplicate titles are allowed and get different IDs")
        void addTask_duplicateTitlesGetDifferentIds()
        {
            list.addTask("Same", "first", "d1");
            list.addTask("Same", "second", "d2");

            assertEquals(2, list.toDoList.size());
            assertNotEquals(list.toDoList.get(0).getTaskID(), list.toDoList.get(1).getTaskID());
        }

        @Test
        @DisplayName("Empty-string fields are accepted")
        void addTask_emptyStringsAccepted()
        {
            list.addTask("", "", "");

            assertEquals(1, list.toDoList.size());
            assertEquals("", list.toDoList.get(0).getTaskTitle());
        }
    }

    // =====================================================================
    // displayAllTasks
    // =====================================================================

    @Nested
    @DisplayName("displayAllTasks")
    class DisplayAllTests
    {
        @Test
        @DisplayName("Empty list prints the empty-list message")
        void displayAll_emptyList()
        {
            list.displayAllTasks();

            assertEquals("Your to-do list is empty, please add at least one task.\n", output());
        }

        @Test
        @DisplayName("Prints every task, in insertion order")
        void displayAll_printsEveryTaskInOrder()
        {
            addThreeTasks();

            list.displayAllTasks();

            String out = output();
            assertEquals(3, count(out, "Task ID: "));
            assertTrue(out.indexOf("Clean Bathroom") < out.indexOf("Grocery Store"));
            assertTrue(out.indexOf("Grocery Store") < out.indexOf("Vacuum"));
        }

        @Test
        @DisplayName("Single-element list prints exactly one task")
        void displayAll_singleTask()
        {
            list.addTask("Only", "one", "today");

            list.displayAllTasks();

            assertEquals(1, count(output(), "Task ID: "));
        }
    }

    // =====================================================================
    // markTaskAsComplete / markTaskAsInProgress
    // =====================================================================

    @Nested
    @DisplayName("markTaskAsComplete and markTaskAsInProgress")
    class MarkStatusTests
    {
        @Test
        @DisplayName("markTaskAsComplete changes only the requested task")
        void markComplete_changesOnlyThatTask()
        {
            addThreeTasks();

            list.markTaskAsComplete(2);

            assertEquals("In Progress", list.toDoList.get(0).getStatus());
            assertEquals("Complete", list.toDoList.get(1).getStatus());
            assertEquals("In Progress", list.toDoList.get(2).getStatus());
            assertTrue(output().contains("The specified task has been marked as complete"));
        }

        @Test
        @DisplayName("A completed task can be reopened with markTaskAsInProgress")
        void markInProgress_reopensCompletedTask()
        {
            addThreeTasks();
            list.markTaskAsComplete(1);

            list.markTaskAsInProgress(1);

            assertEquals("In Progress", list.toDoList.get(0).getStatus());
            assertTrue(output().contains("The specified task has been marked as in-progress"));
        }

        @Test
        @DisplayName("Marking an already-complete task complete again is harmless")
        void markComplete_twiceIsHarmless()
        {
            addThreeTasks();

            list.markTaskAsComplete(1);
            list.markTaskAsComplete(1);

            assertEquals("Complete", list.toDoList.get(0).getStatus());
        }

        @Test
        @DisplayName("markTaskAsComplete on an empty list throws NullPointerException with a helpful message")
        void markComplete_emptyList_throws()
        {
            NullPointerException e = assertThrows(NullPointerException.class, () -> list.markTaskAsComplete(1));

            assertEquals("Your to-do list is empty, please add at least one task.", e.getMessage());
        }

        @Test
        @DisplayName("markTaskAsInProgress on an empty list throws NullPointerException with a helpful message")
        void markInProgress_emptyList_throws()
        {
            NullPointerException e = assertThrows(NullPointerException.class, () -> list.markTaskAsInProgress(1));

            assertEquals("Your to-do list is empty, please add at least one task.", e.getMessage());
        }

        @Test
        @DisplayName("markTaskAsComplete with an unknown ID throws IndexOutOfBoundsException and changes nothing")
        void markComplete_unknownId_throws()
        {
            addThreeTasks();

            IndexOutOfBoundsException e =
                assertThrows(IndexOutOfBoundsException.class, () -> list.markTaskAsComplete(99));

            assertEquals("Invalid input, the Task ID number you entered does not exist.", e.getMessage());
            for (Task t : list.toDoList)
            {
                assertEquals("In Progress", t.getStatus());
            }
        }

        @Test
        @DisplayName("markTaskAsInProgress with an unknown ID throws IndexOutOfBoundsException")
        void markInProgress_unknownId_throws()
        {
            addThreeTasks();

            assertThrows(IndexOutOfBoundsException.class, () -> list.markTaskAsInProgress(99));
        }

        @Test
        @DisplayName("Zero and negative IDs are rejected like any other unknown ID")
        void mark_zeroAndNegativeIds_throw()
        {
            addThreeTasks();

            assertThrows(IndexOutOfBoundsException.class, () -> list.markTaskAsComplete(0));
            assertThrows(IndexOutOfBoundsException.class, () -> list.markTaskAsComplete(-1));
        }
    }

    // =====================================================================
    // filterByCompleted / filterByInProgress (uses the queue)
    // =====================================================================

    @Nested
    @DisplayName("filterByCompleted and filterByInProgress")
    class FilterTests
    {
        @Test
        @DisplayName("filterByCompleted prints only completed tasks")
        void filterCompleted_printsOnlyCompleted()
        {
            addThreeTasks();
            list.markTaskAsComplete(1);
            list.markTaskAsComplete(3);
            clearOutput();

            list.filterByCompleted();

            String out = output();
            assertTrue(out.contains("Clean Bathroom"));
            assertTrue(out.contains("Vacuum"));
            assertFalse(out.contains("Grocery Store"));
            assertEquals(2, count(out, "Task ID: "));
        }

        @Test
        @DisplayName("filterByInProgress prints only in-progress tasks")
        void filterInProgress_printsOnlyInProgress()
        {
            addThreeTasks();
            list.markTaskAsComplete(1);
            list.markTaskAsComplete(3);
            clearOutput();

            list.filterByInProgress();

            String out = output();
            assertTrue(out.contains("Grocery Store"));
            assertFalse(out.contains("Clean Bathroom"));
            assertFalse(out.contains("Vacuum"));
            assertEquals(1, count(out, "Task ID: "));
        }

        @Test
        @DisplayName("filterByCompleted with no completed tasks prints the explanatory message")
        void filterCompleted_noneCompleted()
        {
            addThreeTasks();

            list.filterByCompleted();

            assertTrue(output().contains("no tasks are marked as complete"));
            assertEquals(0, count(output(), "Task ID: "));
        }

        @Test
        @DisplayName("filterByInProgress when everything is complete prints the explanatory message")
        void filterInProgress_noneInProgress()
        {
            list.addTask("A", "a", "d");
            list.markTaskAsComplete(1);
            clearOutput();

            list.filterByInProgress();

            assertTrue(output().contains("no tasks are marked as in progress"));
            assertEquals(0, count(output(), "Task ID: "));
        }

        @Test
        @DisplayName("Filtering an empty list prints the message and does not crash")
        void filter_emptyList()
        {
            list.filterByCompleted();
            list.filterByInProgress();

            assertTrue(output().contains("Either your to-do list is empty"));
        }

        @Test
        @DisplayName("Filtering never removes tasks from the linked list and always empties the queue")
        void filter_doesNotMutateListAndEmptiesQueue()
        {
            addThreeTasks();
            list.markTaskAsComplete(2);

            list.filterByCompleted();
            list.filterByInProgress();

            assertEquals(3, list.toDoList.size());
            assertTrue(list.listQueue.isEmpty());
        }
    }

    // =====================================================================
    // viewTaskOneAtTime (queue + Scanner input)
    // =====================================================================

    @Nested
    @DisplayName("viewTaskOneAtTime")
    class ViewOneAtATimeTests
    {
        @Test
        @DisplayName("Empty list prints the empty-list message without reading any input")
        void viewOneAtATime_emptyList()
        {
            list.viewTaskOneAtTime(new Scanner(""));

            assertEquals("Your to-do list is empty, please add at least one task.\n", output());
        }

        @Test
        @DisplayName("Entering 1 shows each task in order, then reports there is nothing left")
        void viewOneAtATime_walksThroughAllTasks()
        {
            addThreeTasks();

            list.viewTaskOneAtTime(new Scanner("1\n1\n1\n1\n"));

            String out = output();
            assertEquals(3, count(out, "Task ID: "));
            assertTrue(out.indexOf("Clean Bathroom") < out.indexOf("Grocery Store"));
            assertTrue(out.indexOf("Grocery Store") < out.indexOf("Vacuum"));
            assertTrue(out.contains("No more items left to display. Exiting..."));
            assertTrue(list.listQueue.isEmpty());
        }

        @Test
        @DisplayName("Entering 2 quits early and clears the queue")
        void viewOneAtATime_quitEarly()
        {
            addThreeTasks();

            list.viewTaskOneAtTime(new Scanner("1\n2\n"));

            String out = output();
            assertEquals(1, count(out, "Task ID: "));
            assertTrue(out.contains("Exiting..."));
            assertTrue(list.listQueue.isEmpty());
        }

        @Test
        @DisplayName("An out-of-range number prints the retry message and clears the queue")
        void viewOneAtATime_invalidNumber()
        {
            addThreeTasks();

            list.viewTaskOneAtTime(new Scanner("3\n"));

            assertTrue(output().contains("Please try again. The valid inputs are either 1 or 2."));
            assertEquals(0, count(output(), "Task ID: "));
            assertTrue(list.listQueue.isEmpty());
        }

        @Test
        @DisplayName("Non-integer input is rejected and the prompt continues with the next valid number")
        void viewOneAtATime_nonIntegerInputIsSkipped()
        {
            addThreeTasks();

            list.viewTaskOneAtTime(new Scanner("Dog\nCat\n1\n2\n"));

            String out = output();
            assertEquals(2, count(out, "Invalid input. Please enter an integer value"));
            assertEquals(1, count(out, "Task ID: "));
        }

        @Test
        @DisplayName("A single-task list shows the task and then ends")
        void viewOneAtATime_singleTask()
        {
            list.addTask("Only", "one", "today");

            list.viewTaskOneAtTime(new Scanner("1\n1\n"));

            assertEquals(1, count(output(), "Task ID: "));
            assertTrue(output().contains("No more items left to display"));
        }
    }

    // =====================================================================
    // updateTask
    // =====================================================================

    @Nested
    @DisplayName("updateTask")
    class UpdateTaskTests
    {
        @Test
        @DisplayName("updateTask replaces title, description and due date, and keeps ID and status")
        void updateTask_changesFieldsKeepsIdAndStatus()
        {
            addThreeTasks();
            list.markTaskAsComplete(2);

            list.updateTask(2, "New Title", "New Description", "New Date");

            Task t = list.toDoList.get(1);
            assertEquals("New Title", t.getTaskTitle());
            assertEquals("New Description", t.getTaskDescription());
            assertEquals("New Date", t.getDueDate());
            assertEquals(2, t.getTaskID());
            assertEquals("Complete", t.getStatus());
            assertTrue(output().contains("Task has been updated!"));
        }

        @Test
        @DisplayName("updateTask does not change the other tasks")
        void updateTask_leavesOtherTasksAlone()
        {
            addThreeTasks();

            list.updateTask(2, "X", "Y", "Z");

            assertEquals("Clean Bathroom", list.toDoList.get(0).getTaskTitle());
            assertEquals("Vacuum", list.toDoList.get(2).getTaskTitle());
            assertEquals(3, list.toDoList.size());
        }

        /**
         * KNOWN BUG: updateTask does not check whether findTaskByID returned null, so an unknown
         * ID (or an empty list) throws NullPointerException. In application.java this crashes the
         * program when the user picks "Update a Task" with an ID that does not exist.
         * This test records the current behavior. If updateTask is fixed to print a message
         * instead, change this test to assert that message and that the list is unchanged.
         */
        @Test
        @DisplayName("KNOWN BUG: updateTask with an unknown ID throws NullPointerException")
        void updateTask_unknownId_currentlyThrowsNullPointerException()
        {
            addThreeTasks();

            assertThrows(NullPointerException.class, () -> list.updateTask(99, "X", "Y", "Z"));
            assertEquals("Clean Bathroom", list.toDoList.get(0).getTaskTitle());
        }
    }

    // =====================================================================
    // deleteTask
    // =====================================================================

    @Nested
    @DisplayName("deleteTask")
    class DeleteTaskTests
    {
        @Test
        @DisplayName("Deleting the middle task removes only that task")
        void deleteTask_middle()
        {
            addThreeTasks();

            list.deleteTask(2);

            assertEquals(2, list.toDoList.size());
            assertEquals("Clean Bathroom", list.toDoList.get(0).getTaskTitle());
            assertEquals("Vacuum", list.toDoList.get(1).getTaskTitle());
            assertTrue(output().contains("Task has been deleted!"));
        }

        @Test
        @DisplayName("Deleting the first and last tasks works")
        void deleteTask_firstAndLast()
        {
            addThreeTasks();

            list.deleteTask(1);
            list.deleteTask(3);

            assertEquals(1, list.toDoList.size());
            assertEquals("Grocery Store", list.toDoList.get(0).getTaskTitle());
        }

        @Test
        @DisplayName("Deleting an unknown ID leaves the list unchanged and reports it")
        void deleteTask_unknownId_leavesListUnchanged()
        {
            addThreeTasks();

            list.deleteTask(99);

            assertEquals(3, list.toDoList.size());
            assertTrue(output().contains("No Task to delete!"));
        }

        @Test
        @DisplayName("Deleting from an empty list reports it and does not crash")
        void deleteTask_emptyList()
        {
            list.deleteTask(1);

            assertEquals(0, list.toDoList.size());
            assertTrue(output().contains("No Task to delete!"));
        }

        @Test
        @DisplayName("Deleting the same task twice only succeeds the first time")
        void deleteTask_sameIdTwice()
        {
            addThreeTasks();

            list.deleteTask(2);
            list.deleteTask(2);

            assertEquals(2, list.toDoList.size());
            assertEquals(1, count(output(), "Task has been deleted!"));
            assertEquals(1, count(output(), "No Task to delete!"));
        }

        @Test
        @DisplayName("Deleting every task leaves a usable empty list")
        void deleteTask_allTasks()
        {
            addThreeTasks();

            list.deleteTask(1);
            list.deleteTask(2);
            list.deleteTask(3);

            assertEquals(0, list.toDoList.size());
            clearOutput();
            list.displayAllTasks();
            assertTrue(output().contains("Your to-do list is empty"));
        }

        @Test
        @DisplayName("Task IDs are not reused after a delete")
        void deleteTask_idsAreNotReused()
        {
            addThreeTasks();

            list.deleteTask(3);
            list.addTask("New", "task", "later");

            assertEquals(4, list.toDoList.get(2).getTaskID());
        }
    }

    // =====================================================================
    // searchTask
    // =====================================================================

    @Nested
    @DisplayName("searchTask")
    class SearchTaskTests
    {
        @Test
        @DisplayName("Finds and prints the task with the given ID")
        void searchTask_found()
        {
            addThreeTasks();

            list.searchTask(2);

            String out = output();
            assertTrue(out.contains("Task ID: 2"));
            assertTrue(out.contains("Grocery Store"));
            assertEquals(1, count(out, "Task ID: "));
        }

        @Test
        @DisplayName("Unknown ID prints the not-found message")
        void searchTask_notFound()
        {
            addThreeTasks();

            list.searchTask(99);

            assertTrue(output().contains("The ID number you entered does not exist."));
            assertEquals(0, count(output(), "Task ID: "));
        }

        @Test
        @DisplayName("Searching an empty list prints the not-found message")
        void searchTask_emptyList()
        {
            list.searchTask(1);

            assertTrue(output().contains("does not exist"));
        }

        @Test
        @DisplayName("A deleted task can no longer be found")
        void searchTask_afterDelete()
        {
            addThreeTasks();
            list.deleteTask(2);
            clearOutput();

            list.searchTask(2);

            assertTrue(output().contains("does not exist"));
        }
    }

    // =====================================================================
    // sortByTitle
    // =====================================================================

    @Nested
    @DisplayName("sortByTitle")
    class SortByTitleTests
    {
        @Test
        @DisplayName("Sorts alphabetically, ignoring upper/lower case")
        void sortByTitle_isCaseInsensitive()
        {
            list.addTask("banana", "b", "d");
            list.addTask("Apple", "a", "d");
            list.addTask("cherry", "c", "d");

            list.sortByTitle();

            assertEquals("Apple", list.toDoList.get(0).getTaskTitle());
            assertEquals("banana", list.toDoList.get(1).getTaskTitle());
            assertEquals("cherry", list.toDoList.get(2).getTaskTitle());
        }

        @Test
        @DisplayName("Printed output follows the sorted order")
        void sortByTitle_printsInSortedOrder()
        {
            list.addTask("Zebra", "z", "d");
            list.addTask("Ant", "a", "d");

            list.sortByTitle();

            String out = output();
            assertTrue(out.indexOf("Ant") < out.indexOf("Zebra"));
            assertEquals(2, count(out, "Task ID: "));
        }

        @Test
        @DisplayName("Tasks keep their original IDs after sorting")
        void sortByTitle_keepsIds()
        {
            list.addTask("Zebra", "z", "d");
            list.addTask("Ant", "a", "d");

            list.sortByTitle();

            assertEquals(2, list.toDoList.get(0).getTaskID());
            assertEquals(1, list.toDoList.get(1).getTaskID());
        }

        @Test
        @DisplayName("Tasks with equal titles keep their original relative order (stable tie rule)")
        void sortByTitle_tiesKeepInsertionOrder()
        {
            list.addTask("Same", "first", "d");
            list.addTask("same", "second", "d");
            list.addTask("SAME", "third", "d");

            list.sortByTitle();

            assertEquals("first", list.toDoList.get(0).getTaskDescription());
            assertEquals("second", list.toDoList.get(1).getTaskDescription());
            assertEquals("third", list.toDoList.get(2).getTaskDescription());
        }

        @Test
        @DisplayName("Sorting an empty list prints nothing and does not crash")
        void sortByTitle_emptyList()
        {
            list.sortByTitle();

            assertEquals("", output());
            assertEquals(0, list.toDoList.size());
        }

        @Test
        @DisplayName("Sorting a single-task list changes nothing")
        void sortByTitle_singleTask()
        {
            list.addTask("Only", "one", "d");

            list.sortByTitle();

            assertEquals(1, list.toDoList.size());
            assertEquals("Only", list.toDoList.get(0).getTaskTitle());
        }

        @Test
        @DisplayName("An already-sorted list stays sorted")
        void sortByTitle_alreadySorted()
        {
            list.addTask("A", "a", "d");
            list.addTask("B", "b", "d");
            list.addTask("C", "c", "d");

            list.sortByTitle();

            assertEquals("A", list.toDoList.get(0).getTaskTitle());
            assertEquals("B", list.toDoList.get(1).getTaskTitle());
            assertEquals("C", list.toDoList.get(2).getTaskTitle());
        }
    }

    // =====================================================================
    // saveTxt
    // =====================================================================

    @Nested
    @DisplayName("saveTxt")
    class SaveTxtTests
    {
        @Test
        @DisplayName("Writes one line per task containing its title, description and due date")
        void saveTxt_writesOneLinePerTask() throws IOException
        {
            addThreeTasks();

            list.saveTxt();

            List<String> lines = Files.readAllLines(Paths.get(SAVE_FILE));
            assertEquals(3, lines.size());
            assertTrue(lines.get(0).contains("Clean Bathroom"));
            assertTrue(lines.get(0).contains("Clean the toilet and mirrors"));
            assertTrue(lines.get(0).contains("December 3rd"));
            assertTrue(lines.get(2).contains("Vacuum"));
            assertTrue(output().contains("Tasks successfully saved to text file!"));
        }

        @Test
        @DisplayName("Saving an empty list creates an empty file")
        void saveTxt_emptyList() throws IOException
        {
            list.saveTxt();

            assertTrue(Files.exists(Paths.get(SAVE_FILE)));
            assertEquals(0, Files.readAllLines(Paths.get(SAVE_FILE)).size());
        }

        @Test
        @DisplayName("Saving twice overwrites the file instead of appending")
        void saveTxt_overwritesPreviousFile() throws IOException
        {
            addThreeTasks();
            list.saveTxt();

            list.deleteTask(1);
            list.deleteTask(2);
            list.saveTxt();

            List<String> lines = Files.readAllLines(Paths.get(SAVE_FILE));
            assertEquals(1, lines.size());
            assertTrue(lines.get(0).contains("Vacuum"));
        }

        @Test
        @DisplayName("Saved file reflects the current order after sorting")
        void saveTxt_followsSortedOrder() throws IOException
        {
            list.addTask("Zebra", "z", "d");
            list.addTask("Ant", "a", "d");
            list.sortByTitle();

            list.saveTxt();

            List<String> lines = Files.readAllLines(Paths.get(SAVE_FILE));
            assertTrue(lines.get(0).contains("Ant"));
            assertTrue(lines.get(1).contains("Zebra"));
        }
    }

    // =====================================================================
    // Integration: several operations working together
    // =====================================================================

    @Nested
    @DisplayName("Integration workflows")
    class IntegrationTests
    {
        @Test
        @DisplayName("Add, complete, filter, update, search, delete and save in one session")
        void fullWorkflow() throws IOException
        {
            addThreeTasks();

            list.markTaskAsComplete(1);
            list.updateTask(2, "Buy Groceries", "Milk and eggs", "December 5th");
            list.deleteTask(3);

            clearOutput();
            list.filterByCompleted();
            assertTrue(output().contains("Clean Bathroom"));
            assertFalse(output().contains("Buy Groceries"));

            clearOutput();
            list.searchTask(2);
            assertTrue(output().contains("Buy Groceries"));

            list.saveTxt();
            List<String> lines = Files.readAllLines(Paths.get(SAVE_FILE));
            assertEquals(2, lines.size());
            assertTrue(list.listQueue.isEmpty());
        }

        @Test
        @DisplayName("The queue is empty after every queue-based operation")
        void queueIsAlwaysEmptiedAfterUse()
        {
            addThreeTasks();
            list.markTaskAsComplete(1);

            list.filterByCompleted();
            assertTrue(list.listQueue.isEmpty());

            list.filterByInProgress();
            assertTrue(list.listQueue.isEmpty());

            list.viewTaskOneAtTime(new Scanner("1\n2\n"));
            assertTrue(list.listQueue.isEmpty());

            list.viewTaskOneAtTime(new Scanner("5\n"));
            assertTrue(list.listQueue.isEmpty());
        }
    }
}
