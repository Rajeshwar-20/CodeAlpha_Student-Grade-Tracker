import java.util.List;
import java.util.Map;

public class ReportPrinter {

    // ─── ANSI Colors ───────────────────────────────────────────────────────────
    static final String RESET  = "\u001B[0m";
    static final String BOLD   = "\u001B[1m";
    static final String CYAN   = "\u001B[36m";
    static final String GREEN  = "\u001B[32m";
    static final String RED    = "\u001B[31m";
    static final String YELLOW = "\u001B[33m";
    static final String BLUE   = "\u001B[34m";
    static final String PURPLE = "\u001B[35m";

    // ─── Banner ────────────────────────────────────────────────────────────────
    public static void printBanner() {
        System.out.println(CYAN + BOLD);
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║       STUDENT GRADE TRACKER  v1.0                    ║");
        System.out.println("║       Developed by: Rajeshwar                        ║");
        System.out.println("║        Java  Project                                 ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println(RESET);
    }

    // ─── Menu ──────────────────────────────────────────────────────────────────
    public static void printMenu() {
        System.out.println(BLUE + BOLD + "\n┌─────────────────── MAIN MENU ───────────────────┐" + RESET);
        System.out.println(BLUE + "│  STUDENT MANAGEMENT                              │" + RESET);
        System.out.println("│   1. Add New Student                             │");
        System.out.println("│   2. Remove Student                              │");
        System.out.println("│   3. Update Student Info                         │");
        System.out.println("│   4. View Student Details                        │");
        System.out.println("│   5. Search Student by Name                      │");
        System.out.println(BLUE + "│  GRADE OPERATIONS                                │" + RESET);
        System.out.println("│   6. Add Grade to Student                        │");
        System.out.println("│   7. Remove a Grade Entry                        │");
        System.out.println(BLUE + "│  REPORTS & ANALYTICS                             │" + RESET);
        System.out.println("│   8. View All Students (Summary Table)           │");
        System.out.println("│   9. Full Class Report                           │");
        System.out.println("│  10. Rank List (Sorted by Average)               │");
        System.out.println("│  11. Grade Distribution                          │");
        System.out.println("│   0. Exit                                        │");
        System.out.println(BLUE + "└─────────────────────────────────────────────────┘" + RESET);
        System.out.print(BOLD + "  Enter your choice: " + RESET);
    }

    // ─── Student Detail Card ───────────────────────────────────────────────────
    public static void printStudentCard(Student s) {
        String statusColor = s.getStatus().equals("PASS") ? GREEN : RED;
        System.out.println(CYAN + "\n┌──── Student Profile ────────────────────────────┐" + RESET);
        System.out.printf("│  %-12s : %s%n", "ID",      s.getStudentId());
        System.out.printf("│  %-12s : %s%n", "Name",    s.getName());
        System.out.printf("│  %-12s : %s%n", "Course",  s.getCourse());
        System.out.printf("│  %-12s : %s%n", "Subjects", s.getTotalSubjects());

        if (!s.getGrades().isEmpty()) {
            System.out.printf("│  %-12s : %s%n", "Grades",   formatGrades(s.getGrades()));
            System.out.printf("│  %-12s : %.2f%n", "Average", s.getAverage());
            System.out.printf("│  %-12s : %.2f%n", "Highest", s.getHighest());
            System.out.printf("│  %-12s : %.2f%n", "Lowest",  s.getLowest());
            System.out.printf("│  %-12s : %s%n", "Grade",    s.getLetterGrade());
            System.out.printf("│  %-12s : %s%s%s%n", "Status",
                    statusColor + BOLD, s.getStatus(), RESET);
        } else {
            System.out.println("│  No grades recorded yet.                        │");
        }
        System.out.println(CYAN + "└─────────────────────────────────────────────────┘" + RESET);
    }

    // ─── Summary Table ─────────────────────────────────────────────────────────
    public static void printSummaryTable(List<Student> students) {
        if (students.isEmpty()) {
            printInfo("No students to display.");
            return;
        }
        System.out.println(YELLOW + BOLD);
        System.out.println("┌────────┬──────────────────────┬────────────────────┬────────┬─────────┬────────┬────────┐");
        System.out.printf( "│ %-6s │ %-20s │ %-18s │ %-6s │ %-7s │ %-6s │ %-6s │%n",
                "ID", "Name", "Course", "Avg", "Grade", "High", "Status");
        System.out.println("├────────┼──────────────────────┼────────────────────┼────────┼─────────┼────────┼────────┤");
        System.out.print(RESET);

        for (Student s : students) {
            String status = s.getTotalSubjects() == 0 ? "N/A"
                    : (s.getStatus().equals("PASS") ? GREEN + "PASS" + RESET : RED + "FAIL" + RESET);
            System.out.printf("│ %-6s │ %-20s │ %-18s │ %-6.1f │ %-7s │ %-6.1f │ %s%-6s%s │%n",
                    s.getStudentId(),
                    truncate(s.getName(), 20),
                    truncate(s.getCourse(), 18),
                    s.getAverage(),
                    letterOnly(s.getLetterGrade()),
                    s.getHighest(),
                    s.getTotalSubjects() == 0 ? "" : (s.getStatus().equals("PASS") ? GREEN : RED),
                    s.getTotalSubjects() == 0 ? "N/A" : s.getStatus(),
                    RESET);
        }
        System.out.println(YELLOW + "└────────┴──────────────────────┴────────────────────┴────────┴─────────┴────────┴────────┘" + RESET);
    }

    // ─── Full Class Report ─────────────────────────────────────────────────────
    public static void printClassReport(GradeManager gm) {
        System.out.println(PURPLE + BOLD + "\n╔══════════ CLASS ANALYTICS REPORT ══════════╗" + RESET);
        System.out.printf("  %-25s : %d%n",  "Total Students",   gm.getTotalCount());
        System.out.printf("  %-25s : %.2f%n","Class Average",    gm.getClassAverage());
        System.out.printf("  %-25s : %d%n",  "Students Passing", gm.getPassCount());
        System.out.printf("  %-25s : %d%n",  "Students Failing", gm.getFailCount());

        System.out.println(PURPLE + "\n  ── Topper(s) ──" + RESET);
        gm.getToppers().forEach(s ->
            System.out.printf("     %-20s  Avg: %.2f  [%s]%n",
                    s.getName(), s.getAverage(), s.getLetterGrade()));

        System.out.println(PURPLE + "\n  ── Low Performer(s) ──" + RESET);
        gm.getLowPerformers().forEach(s ->
            System.out.printf("     %-20s  Avg: %.2f  [%s]%n",
                    s.getName(), s.getAverage(), s.getLetterGrade()));
        System.out.println(PURPLE + "╚════════════════════════════════════════════╝" + RESET);
    }

    // ─── Grade Distribution ────────────────────────────────────────────────────
    public static void printGradeDistribution(GradeManager gm) {
        Map<String, Long> dist = gm.getGradeDistribution();
        System.out.println(CYAN + BOLD + "\n╔══ Grade Distribution ══╗" + RESET);
        dist.forEach((grade, count) -> {
            String bar = "█".repeat((int) Math.min(count * 3, 30));
            System.out.printf("  %-12s | %s%s%s (%d)%n", grade, CYAN, bar, RESET, count);
        });
        System.out.println(CYAN + "╚════════════════════════╝" + RESET);
    }

    // ─── Rank List ─────────────────────────────────────────────────────────────
    public static void printRankList(List<Student> sorted) {
        System.out.println(YELLOW + BOLD + "\n╔══ RANK LIST (Highest to Lowest Average) ══╗" + RESET);
        int rank = 1;
        for (Student s : sorted) {
            String medal = rank == 1 ? "🥇" : rank == 2 ? "🥈" : rank == 3 ? "🥉" : "  ";
            System.out.printf("  %s #%-3d %-20s  Avg: %5.2f  %s%n",
                    medal, rank++, s.getName(), s.getAverage(), s.getLetterGrade());
        }
        System.out.println(YELLOW + "╚═══════════════════════════════════════════╝" + RESET);
    }

    // ─── Helpers ───────────────────────────────────────────────────────────────
    public static void printSuccess(String msg) {
        System.out.println(GREEN + BOLD + "  ✔ " + msg + RESET);
    }

    public static void printError(String msg) {
        System.out.println(RED + BOLD + "  ✖ Error: " + msg + RESET);
    }

    public static void printInfo(String msg) {
        System.out.println(BLUE + "  ℹ " + msg + RESET);
    }

    private static String truncate(String s, int max) {
        return s.length() <= max ? s : s.substring(0, max - 2) + "..";
    }

    private static String letterOnly(String full) {
        return full.substring(0, 1);
    }

    private static String formatGrades(List<Double> grades) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < grades.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(String.format("%.1f", grades.get(i)));
        }
        return sb.append("]").toString();
    }
}
