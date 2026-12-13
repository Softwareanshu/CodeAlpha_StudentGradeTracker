public class Student{
    int id ;
    String name;
    double marks;

    public Student(int id, String name, double marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String calculateGrade(){
        if(marks >= 90){
            return "A+";
        } else if(marks >= 80){
            return "A";
        } else if(marks >= 70){
            return "B";
        } else if(marks >= 60){
            return "C";
        } else if (marks >= 40)
        {
            return "D";
        } else {
            return "F";
        }
    }

    public void displayStudentInfo(){
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
        System.out.println("---------------------------");
    }
}