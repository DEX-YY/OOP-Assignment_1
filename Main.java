import java.io.PrintStream;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        run(new Scanner(System.in), System.out);
    }
    public static void run(Scanner in, PrintStream out) {
        LockerRoom room = readRoom(in, out);
        if (room == null) {
            return;
        }
        printAll(room.getStatusLines(), out);
        while (in.hasNextLine()) {
            String line = in.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equals("exit")) {
                break;
            }
            try {
                execute(room, line.split("\\s+"), out);
            } catch (IllegalArgumentException e) {
                out.println("Error: " + e.getMessage());
            }
        }
    }
    private static LockerRoom readRoom(Scanner in, PrintStream out) {
        try {
            if (!in.hasNextLine()) {
                throw new IllegalArgumentException("there is no input");
            }
            int n = parseNumber(in.nextLine().trim(), "the number of lockers");
            LockerRoom room = new LockerRoom(n);
            if (!in.hasNextLine()) {
                throw new IllegalArgumentException("the locker sizes are missing");
            }
            String[] sizes = in.nextLine().trim().split("\\s+");
            if (sizes.length != n) {
                throw new IllegalArgumentException("expected " + n + " locker sizes");
            }
            for (int i = 0; i < n; i++) {
                room.addLocker(parseNumber(sizes[i], "a locker size"));
            }
            return room;
        } catch (IllegalArgumentException e) {
            out.println("Error: " + e.getMessage());
            return null;
        }
    }
    private static void execute(LockerRoom room, String[] words, PrintStream out) {
        String command = words[0];
        if (command.equals("put")) {
            checkWords(words, 3, "put <name> <bag size>");
            Student student = new Student(words[1], parseNumber(words[2], "a bag size"));
            Locker locker = room.put(student);
            out.println(student.getName() + " -> locker " + locker.getNumber()
                    + " (" + locker.getSize() + " l)");
        } else if (command.equals("take")) {
            checkWords(words, 2, "take <name>");
            Locker locker = room.take(words[1]);
            out.println(words[1] + " took the bag from locker " + locker.getNumber());
        } else if (command.equals("where")) {
            checkWords(words, 2, "where <name>");
            out.println(words[1] + ": locker " + room.locate(words[1]).getNumber());
        } else if (command.equals("status")) {
            printAll(room.getStatusLines(), out);
        } else if (command.equals("report")) {
            printAll(room.getReportLines(), out);
        } else {
            throw new IllegalArgumentException("unknown command '" + command + "'");
        }
    }
    private static void checkWords(String[] words, int expected, String usage) {
        if (words.length != expected) {
            throw new IllegalArgumentException("usage: " + usage);
        }
    }
    private static int parseNumber(String text, String what) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(what + " must be a whole number");
        }
    }
    private static void printAll(String[] lines, PrintStream out) {
        for (String line : lines) {
            out.println(line);
        }
    }
}
