package com.course.tracker;

public class Course {
    private String courseName;
    private String professor;
    private int credits;
    private double grade;
    private int semester;


   public Course(String N, String P, int Cre, double gr, int Sm){
       if (Cre <= 0){
           System.out.println("Credits must be positive.");
           return;
       }
       if (gr < 1.0 || gr > 5.0){
           System.out.println("Invalid grade.");
           return;
       }
       courseName = N;
       professor = P;
       credits = Cre;
       grade= gr;
       semester= Sm;
   }
   public String getCourseName(){
       return courseName;
   }
    public String getProfessor(){
        return professor;
    }
    public int getCredits() {
        return credits;
    }
    public double getGrade() {
        return grade;
    }
    public int getSemester() {
        return semester;
    }
    public boolean isPassed() {
        return grade <= 4.0;
    }
    public void setProfessor(String professor){
       this.professor=professor;
    }
    public void setGrade(double grade){
       this.grade=grade;
    }
    public String toString (){
       String s = "CourseName: " + courseName + "\n";
        s += "Professor: " + professor + "\n";
        s += "Credits: " + credits + "\n";
        s += "Semester:" + semester + "\n";
        s += "Grade:" + grade + "\n";
        if (isPassed()) {
            s += "Passed: True "  + "\n";
        }else{
            s += "Passed: False "  + "\n";
        }

        return s;
    }
}

