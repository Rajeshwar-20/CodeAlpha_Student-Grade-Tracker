import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner      scanner = new Scanner(System.in);
    private static final GradeManager gm      = new GradeManager();

    // ──────────────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        ReportPrinter.printBanner();
        loadSampleData();   // Pre-load demo students (remove in production)

        boolean running = true;
        while (running) {
            ReportPrinter.printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1"  -> addStudent();
                case "2"  -> removeStudent();
                case "3"  -> updateStudent();
                case "4"  -> viewStudent();
                case "5"  -> searchStudent();
                case "6"  -> addGrade();
                case "7"  -> removeGrade();
                case "8"  -> ReportPrinter.printSummaryTable(gm.getAllStudents());
                case "9"  -> { ReportPrinter.printSummaryTable(gm.getAllStudents());
                               ReportPrinter.printClassReport(gm); }
                case "10" -> ReportPrinter.printRankList(gm.sortedByAverage());
                case "11" -> ReportPrinter.printGradeDistribution(gm);
                case "0"  -> { running = false;
                               System.out.println(ReportPrinter.CYAN + ReportPrinter.BOLD +
                                   "\n  Goodbye! Thank you for using Student Grade Tracker.\n" +
                                   ReportPrinter.RESET); }
                default   -> ReportPrinter.printError("Invalid option. Please enter 0–11.");
            }
        }
        scanner.close();
    }

    // ─── Option Handlers ───────────────────────────────────────────────────────

    private static void addStudent() {
        System.out.println(ReportPrinter.BOLD + "\n  ── Add New Student ──" + ReportPrinter.RESET);
        String id     = prompt("  Enter Student ID   : ");
        String name   = prompt("  Enter Student Name : ");
        String course = prompt("  Enter Course Name  : ");

        if (gm.addStudent(id, name, course))
            ReportPrinter.printSuccess("Student '" + name + "' added successfully (ID: " + id.toUpperCase() + ").");
        else
            ReportPrinter.printError("Student with ID '" + id.toUpperCase() + "' already exists.");
    }

    private static void removeStudent() {
        System.out.println(ReportPrinter.BOLD + "\n  ── Remove Student ──" + ReportPrinter.RESET);
        String id = prompt("  Enter Student ID to remove: ");
        Student s = gm.findById(id);
        if (s == null) { ReportPrinter.printError("Student not found."); return; }

        System.out.print("  Confirm removal of '" + s.getName() + "' (yes/no): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            gm.removeStudent(id);
            ReportPrinter.printSuccess("Student removed.");
        } else {
            ReportPrinter.printInfo("Removal cancelled.");
        }
    }

    private static void updateStudent() {
        System.out.println(ReportPrinter.BOLD + "\n  ── Update Student Info ──" + ReportPrinter.RESET);
        String id = prompt("  Enter Student ID: ");
        Student s = gm.findById(id);
        if (s == null) { ReportPrinter.printError("Student not found."); return; }

        System.out.println("  Updating: " + s.getName() + " | Leave blank to keep current value.");
        String name = prompt("  New name [" + s.getName() + "]: ");
        if (!name.isBlank()) s.setName(name);
        String course = prompt("  New course [" + s.getCourse() + "]: ");
        if (!course.isBlank()) s.setCourse(course);
        ReportPrinter.printSuccess("Student info updated.");
    }

    private static void viewStudent() {
        System.out.println(ReportPrinter.BOLD + "\n  ── View Student ──" + ReportPrinter.RESET);
        String id = prompt("  Enter Student ID: ");
        Student s = gm.findById(id);
        if (s == null) ReportPrinter.printError("Student not found.");
        else           ReportPrinter.printStudentCard(s);
    }

    private static void searchStudent() {
        System.out.println(ReportPrinter.BOLD + "\n  ── Search Student by Name ──" + ReportPrinter.RESET);
        String keyword = prompt("  Enter name keyword: ");
        List<Student> results = gm.searchByName(keyword);
        if (results.isEmpty())
            ReportPrinter.printInfo("No students found matching '" + keyword + "'.");
        else {
            ReportPrinter.printInfo("Found " + results.size() + " result(s):");
            ReportPrinter.printSummaryTable(results);
        }
    }

    private static void addGrade() {
        System.out.println(ReportPrinter.BOLD + "\n  ── Add Grade ──" + ReportPrinter.RESET);
        String id = prompt("  Enter Student ID: ");
        Student s = gm.findById(id);
        if (s == null) { ReportPrinter.printError("Student not found."); return; }

        System.out.println("  Adding grade for: " + s.getName());
        String subjectCount = prompt("  How many grades to add? ");
        try {
            int count = Integer.parseInt(subjectCount.trim());
            for (int i = 1; i <= count; i++) {
                String raw = prompt("  Grade " + i + " (0–100): ");
                double grade = Double.parseDouble(raw.trim());
                s.addGrade(grade);
                ReportPrinter.printSuccess("Grade " + grade + " added.");
            }
        } catch (NumberFormatException e) {
            ReportPrinter.printError("Invalid number entered.");
        } catch (IllegalArgumentException e) {
            ReportPrinter.printError(e.getMessage());
        }
    }

    private static void removeGrade() {
        System.out.println(ReportPrinter.BOLD + "\n  ── Remove Grade ──" + ReportPrinter.RESET);
        String id = prompt("  Enter Student ID: ");
        Student s = gm.findById(id);
        if (s == null) { ReportPrinter.printError("Student not found."); return; }

        if (s.getGrades().isEmpty()) {
            ReportPrinter.printInfo("This student has no grades to remove.");
            return;
        }

        List<Double> grades = s.getGrades();
        System.out.println("  Current grades:");
        for (int i = 0; i < grades.size(); i++)
            System.out.printf("    [%d] %.1f%n", i + 1, grades.get(i));

        try {
            int idx = Integer.parseInt(prompt("  Enter index to remove: ").trim());
            s.removeGrade(idx);
            ReportPrinter.printSuccess("Grade removed.");
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            ReportPrinter.printError("Invalid index.");
        }
    }

    // ─── Utility ───────────────────────────────────────────────────────────────
    private static String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    /** Pre-loaded demo data so evaluators/reviewers can see the app immediately. */
    private static void loadSampleData() {
        gm.addStudent("S001", "Rajeshwar Singh", "Computer Science");
        gm.addStudent("S002", "Aditya Kumar", "Information Technology");
        gm.addStudent("S003", "Priya Sharma", "Electronics");
        gm.addStudent("S004", "Rohan Mehta", "Mechanical");

        Student s1 = gm.findById("S001");
        for (double g : new double[]{88, 92, 79, 95, 84}) s1.addGrade(g);
        Student s2 = gm.findById("S002");
        for (double g : new double[]{72, 68, 75, 80, 65}) s2.addGrade(g);
        Student s3 = gm.findById("S003");
        for (double g : new double[]{95, 98, 91, 97, 93}) s3.addGrade(g);
        Student s4 = gm.findById("S004");
        for (double g : new double[]{45, 50, 38, 42, 55}) s4.addGrade(g);

        ReportPrinter.printInfo("Sample data loaded. (4 students with grades)");
    }
}