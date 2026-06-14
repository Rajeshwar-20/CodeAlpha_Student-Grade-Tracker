import java.util.*;
import java.util.stream.Collectors;
public class GradeManager {
    private final Map<String,Student>
    students = new LinkedHashMap<>(); // LinkedHashMap : maintain the order of insertion
    //Add Student
    public boolean addStudent(String id,String name,String course){
        if(students.containsKey(id.toUpperCase()))
            return false; // student already exist
        students.put(id.toUpperCase(),new Student(id,name,course));
        return true; // student added successfully
    }
    //Remove Student
    public boolean removeStudent(String id){
        return students.remove(id.toUpperCase())!=null; // return true if student removed successfully
    }
    // find student by id
    public Student findById(String id){
        return students.get(id.toUpperCase());
    }
    public List<Student> searchByName(String name){
        String key = name.toLowerCase();
        return students.values().stream()
        .filter(s->s.getName().toLowerCase().contains(key))
        .collect(Collectors.toList());
    }
    /* Return all all students as ana unmodified list */
    public List<Student>getAllStudents(){
        return Collections.unmodifiableList(new ArrayList<>(students.values()));
    }
    /* Retuen true if the tracker has no Students */
    public boolean isEmpty(){
        return students.isEmpty();
    }
    /*Total No. of Students Enrolled */
    public int getTotalCount(){
        return students.size();
    }
    // Sorting
    // topper first(sort by average score)
    public List<Student> sortedByAverage(){
        return students.values().stream()
        .sorted(Comparator.comparingDouble(Student::getAverage).reversed())
        .collect(Collectors.toList());
    }
     /** Sort students alphabetically by name. */
    public List<Student> sortedByName() {
        return students.values().stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }
    // ─── Analytics ─────────────────────────────────────────────────────────────
 
    /** Class average across all students (students with no grades excluded). */
    public double getClassAverage() {
        return students.values().stream()
                .filter(s -> s.getTotalSubjects() > 0)
                .mapToDouble(Student::getAverage)
                .average()
                .orElse(0.0);
    }
 
    /** Student(s) with the highest average. */
    public List<Student> getToppers() {
        if (students.isEmpty()) return Collections.emptyList();
        double max = students.values().stream()
                .mapToDouble(Student::getAverage).max().orElse(0.0);
        return students.values().stream()
                .filter(s -> s.getAverage() == max)
                .collect(Collectors.toList());
    }
 
    /** Student(s) with the lowest average (ignores students with 0 grades). */
    public List<Student> getLowPerformers() {
        if (students.isEmpty()) return Collections.emptyList();
        double min = students.values().stream()
                .filter(s -> s.getTotalSubjects() > 0)
                .mapToDouble(Student::getAverage).min().orElse(0.0);
        return students.values().stream()
                .filter(s -> s.getTotalSubjects() > 0 && s.getAverage() == min)
                .collect(Collectors.toList());
    }
 
    /** Count of students passing (avg >= 40). */
    public long getPassCount() {
        return students.values().stream()
                .filter(s -> s.getTotalSubjects() > 0 && s.getAverage() >= 60)
                .count();
    }
 
    /** Count of students failing. */
    public long getFailCount() {
        return students.values().stream()
                .filter(s -> s.getTotalSubjects() > 0 && s.getAverage() < 60)
                .count();
    }
 
    /** Grade distribution: count per letter grade bucket. */
    public Map<String, Long> getGradeDistribution() {
        Map<String, Long> dist = new LinkedHashMap<>();
        dist.put("A (90-100)", students.values().stream().filter(s -> s.getAverage() >= 90).count());
        dist.put("B (80-89)",  students.values().stream().filter(s -> s.getAverage() >= 80 && s.getAverage() < 90).count());
        dist.put("C (70-79)",  students.values().stream().filter(s -> s.getAverage() >= 70 && s.getAverage() < 80).count());
        dist.put("D (60-69)",  students.values().stream().filter(s -> s.getAverage() >= 60 && s.getAverage() < 70).count());
        dist.put("F (< 60)",   students.values().stream().filter(s -> s.getTotalSubjects() > 0 && s.getAverage() < 60).count());
        return dist;
    }
}
