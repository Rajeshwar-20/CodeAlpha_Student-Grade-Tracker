public class TestRunner {
    public static void main(String[] args) {
        GradeManager gm = new GradeManager();

        // Student with no grades
        gm.addStudent("T001", "No Grades", "Undeclared");

        // Student with perfect scores
        gm.addStudent("T002", "Perfect Student", "Mathematics");
        Student p = gm.findById("T002");
        p.addGrade(100);
        p.addGrade(100);
        p.addGrade(100);

        // Student on pass boundary (60)
        gm.addStudent("T003", "Boundary Pass", "Physics");
        Student b = gm.findById("T003");
        b.addGrade(60);
        b.addGrade(60);

        // Student failing just below threshold (59.9)
        gm.addStudent("T004", "Just Fail", "Chemistry");
        Student f = gm.findById("T004");
        f.addGrade(59.9);
        f.addGrade(40);

        // Student with mixed grades
        gm.addStudent("T005", "Mixed Results", "Computer Science");
        Student m = gm.findById("T005");
        m.addGrade(88);
        m.addGrade(72);
        m.addGrade(91);
        m.addGrade(45);

        System.out.println("\n===== SUMMARY TABLE =====");
        ReportPrinter.printSummaryTable(gm.getAllStudents());

        System.out.println("\n===== CLASS REPORT =====");
        ReportPrinter.printClassReport(gm);

        System.out.println("\n===== RANK LIST =====");
        ReportPrinter.printRankList(gm.sortedByAverage());

        System.out.println("\n===== GRADE DISTRIBUTION =====");
        ReportPrinter.printGradeDistribution(gm);
    }
}
