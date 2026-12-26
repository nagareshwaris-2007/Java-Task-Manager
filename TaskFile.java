// TaskFile.java: reading and writing the tasks file. Its first line names the columns, and each line after
// it is one task:
//
//     id,title,due_date,priority,status
//     1,Revise Java collections,2026-12-10,HIGH,PENDING
//
// The due date is written year-month-day, the priority is HIGH, MEDIUM or LOW, and the status is PENDING or
// DONE. A title cannot hold a comma, because the commas are what separate the values.

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class TaskFile {
    public static final String HEADER = "id,title,due_date,priority,status";

    // What load found: the tasks it could read, and one message for each line it could not.
    public record Loaded(List<Task> tasks, List<String> problems) {
    }

    private TaskFile() {
    }

    // One line of the file as a Task. Throws InvalidTaskException, with a message that says what is wrong,
    // for a line it cannot read.
    
public static Task parse(String line) throws InvalidTaskException {

    String[] values = line.split(",", -1);

    if (values.length != 5) {
        throw new InvalidTaskException(
            "expected 5 values, found " + values.length);
    }

    for (int i = 0; i < values.length; i++) {
        values[i] = values[i].trim();
    }

    int id;

    try {
        id = Integer.parseInt(values[0]);
    } catch (NumberFormatException e) {
        throw new InvalidTaskException(
            "the id is not a whole number: " + values[0]);
    }

    if (id < 1) {
        throw new InvalidTaskException(
            "the id must be 1 or more: " + values[0]);
    }

    String title = values[1];

    if (title.isEmpty()) {
        throw new InvalidTaskException("the title is empty");
    }

    LocalDate due = date(values[2]);

    Priority priority = priority(values[3]);

    boolean done;

    if (values[4].equalsIgnoreCase("DONE")) {
        done = true;
    } else if (values[4].equalsIgnoreCase("PENDING")) {
        done = false;
    } else {
        throw new InvalidTaskException(
            "unknown status: " + values[4]);
    }

    return new Task(id, title, due, priority, done);
}



    // A date written year-month-day, such as 2026-12-10. (Done.)
    static LocalDate date(String text) throws InvalidTaskException {
        try {
            return LocalDate.parse(text.trim());
        } catch (DateTimeParseException e) {
            throw new InvalidTaskException("not a real date: " + text.trim());
        }
    }

    // HIGH, MEDIUM or LOW, in capitals or small letters. (Done.)
    static Priority priority(String text) throws InvalidTaskException {
        try {
            return Priority.valueOf(text.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new InvalidTaskException("unknown priority: " + text.trim() + " (use HIGH, MEDIUM or LOW)");
        }
    }

    // The line of the file for a task: what parse reads.
    
public static String toLine(Task task) {

    return task.getId() + "," +
           task.getTitle() + "," +
           task.getDue() + "," +
           task.getPriority() + "," +
           (task.isDone() ? "DONE" : "PENDING");
}


    // Every task in the file that can be read, and a message for each line that cannot. A missing file is
    // not a problem of a line: Files.readAllLines throws NoSuchFileException for it, and load lets it go on
    // to its caller, which knows what to do.
    
public static Loaded load(Path file) throws IOException {

    List<String> lines = Files.readAllLines(
        file, StandardCharsets.UTF_8);

    List<Task> tasks = new ArrayList<>();
    List<String> problems = new ArrayList<>();

    Set<Integer> ids = new HashSet<>();

    for (int i = 1; i < lines.size(); i++) {

        String line = lines.get(i);

        if (line.trim().isEmpty()) {
            continue;
        }

        try {
            Task task = parse(line);

            if (!ids.add(task.getId())) {
                throw new InvalidTaskException(
                    "task " + task.getId() + " is in the file twice");
            }

            tasks.add(task);

        } catch (InvalidTaskException e) {

            problems.add("Line " + (i + 1) + ": " + e.getMessage());
        }
    }

    return new Loaded(tasks, problems);
}


    // Writes the column names and every task to file, in place of what was there.
    
public static void save(Path file, List<Task> tasks) throws IOException {

    List<String> lines = new ArrayList<>();

    lines.add(HEADER);

    for (Task task : tasks) {
        lines.add(toLine(task));
    }

    Files.write(file, lines, StandardCharsets.UTF_8);
}

}
