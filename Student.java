import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Student {
    private final String StudentId;
    private String name;
    private String course;
    private List<Double>grades;
    //constructor
    public Student(String StudentId , String name , String course ){
        if (StudentId==null || StudentId.isBlank())
            throw new IllegalArgumentException("Student Id cannot be empty");
        if ( name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be Blank");
        this.StudentId=StudentId.toUpperCase().trim();
        this.name=name.trim(); //trim : remove spaces 
        this.course=course.trim();
        this.grades = new ArrayList<>(); // empty grades list
    }
    //Grade methods
    //-------------------Add GRADES-------------------
    public void addGrade(double grade){
        if(grade<0||grade>100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
        grades.add(grade);
    }
    //-----------------Remove Grades -----------------
    public void removeGrade(int onebased){
        if(onebased<1||onebased>grades.size())
            throw new IndexOutOfBoundsException("Invalid Grade Index "+onebased);
        grades.remove(onebased-1);  // postion to remove is start from 1 not 0 because of -1 so (1,2,3,4,5.....) Index
    }
    //-----------------Average -----------------
    public double getAverage(){
        if(grades.isEmpty()){
            return 0.0;
        }
        double sum  = 0;
        for(double grade : grades){ // for each : take each grade one by one
            sum +=grade;
        }
        return sum/grades.size();
    }
    //-----------------Max Grade -----------------
    public double getHighest(){
        if (grades.isEmpty())
            return 0.0;
        double highest = grades.get(0);
        for (double grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
        }
        return highest;
    }
    //-----------------Min Grade-----------------
    public double getLowest(){
        if(grades.isEmpty())
            return 0.0;
        double lowest = grades.get(0);
        for(double grade:grades){
            if(grade<lowest)
                lowest=grade;
        }
        return lowest;
    }
    //-----------------Letter Grade -----------------
    public String getLetterGrade(){
        double avg =getAverage();
        if(avg>=90)
            return "A(GPA: 4.0)";
        if(avg>=80)
            return "B(GPA: 3.0)";
        if(avg>=70)
             return "C(GPA: 2.0)";
        if(avg>=60)
            return "D(GPA: 1.0)";

        return "F(GPA: 0.0)";
    }
    //-----------------GET Status -----------------
    public String getStatus(){
        double avg=getAverage();
        if(avg>=60)
            return "PASS";
        else
            return "FAIL";
    }
    //-----------------Getters-----------------
    public String getStudentId(){
        return StudentId;
    }
    public String getName(){
        return name;
    }
    public String getCourse(){
        return course;
    }
    public List<Double> getGrades(){
        return Collections.unmodifiableList(grades); // return unmodifiable list to prevent modification from outside
    }
    public int getTotalSubjects(){
        return grades.size();
    }
    // -----------------Setters-----------------
    public void setname(String n){
        this.name=n.trim();
    }
    public void setName(String n){
        this.name = n.trim();
    }
    public void setCourse(String c){
        this.course=c.trim();
    }
}
