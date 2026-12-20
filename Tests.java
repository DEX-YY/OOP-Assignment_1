import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
public class Tests {
    private static final String ROOM = "6\n10 20 20 30 50 80\n"; // lockers from Task 1
    private static int number = 0;
    private static int passed = 0;
    public static void main(String[] args) {
        System.out.println("| # | Kind | Input | Expected | Actual | Result |");       System.out.println("|---|------|-------|----------|--------|--------|");
        test("normal", "put Aliya 15", "Aliya -> locker 2 (20 l)");
        test("normal", "put Aliya 15;take Aliya;put Dias 15",
                "Aliya -> locker 2 (20 l)|Aliya took the bag from locker 2|Dias -> locker 2 (20 l)");
        test("normal", "put Dias 25;where Dias", "Dias -> locker 4 (30 l)|Dias: locker 4");
        test("edge", "put Aliya 20;put Dias 20",
        "Aliya -> locker 2 (20 l)|Dias -> locker 3 (20 l)");        
        test("edge", "put Aliya 10", "Aliya -> locker 1 (10 l)");            
        test("edge", "put Aliya 100", "Error: no free locker for Aliya");    
        test("wrong", "put Erlan 120", "Error: a bag must have 1-100 l");
        test("wrong", "put Aliya abc", "Error: a bag size must be a whole number");
        test("wrong", "put Aliya 15;put Aliya 5",
                "Aliya -> locker 2 (20 l)|Error: Aliya already has a locker");
        test("wrong", "take Bob", "Error: Bob has no locker");

        System.out.println();
        System.out.println(passed + " of " + number + " tests passed");
    }
    private static void test(String kind, String commands, String expected) {
        String input = ROOM + commands.replace(";", "\n") + "\n";
        String[] lines = runMain(input);
        StringBuilder actual = new StringBuilder();
        for (int i = 6; i < lines.length; i++) {
            if (actual.length() > 0) actual.append("|");
            actual.append(lines[i]);
        }
        check(kind, commands, expected, actual.toString());
    }
    private static void check(String kind, String input, String expected, String actual) {
        number++;
        boolean ok = expected.equals(actual);
        if (ok) passed++;
        System.out.println("| " + number + " | " + kind + " | `" + input + "` | " + expected.replace("|", " / ")
                + " | " + actual.replace("|", " / ") + " | " + (ok ? "PASS" : "FAIL") + " |");
    }

    private static String[] runMain(String input) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buffer);
        try {
            Main.run(new Scanner(input), out);
        } catch (RuntimeException e) {
            out.println("The program crashed: " + e);
        }
        out.flush();
        String text = buffer.toString().trim();
        return text.isEmpty() ? new String[0] : text.split("\\R");
    }
}
