package com.course.tracker;

import java.util.ArrayList;

public class Student {
    private String firstName ;
    private String lastName ;
    private int studentId ;
    private ArrayList<Course> courses = new ArrayList<>() ;

    public Student (String f, String l, int id ){
        firstName = f;
        lastName = l;
        studentId = id;
    }
    public String getIdent(){
        return firstName + " " + lastName + " " + studentId ;
    }
    public void addcourse (Course course ){
        courses.add(course);
    }
    public void removecourse (Course course ){
        courses.remove(course);
    }
    public double getGradeOfThisCourse(String courseName){
        for(Course course : courses){
            if (course.getCourseName().equalsIgnoreCase(courseName)){
                return course.getGrade();
            }
        }
        return -1;
    }
    public void displaycourse (){
        for (Course element : courses){
            System.out.println("_ " + element.getCourseName());
        }
    }
    public boolean hasCourse(String courseName){
        for (Course course:courses){
            if (course.getCourseName().equalsIgnoreCase(courseName)){
                return true;
            }
        }
        return false;
    }
    public double calculateAverageGrade (){
        if (courses.isEmpty()){
            return 0;
        }
        double average = 0;
        int size = courses.size();
        for (Course element : courses){
            double grade = element.getGrade();
            average += grade;
        }
        return average / size ;
    }
    public int calculateCredits (){
        int total = 0;
        for (Course element : courses){
            if (element.isPassed()) {
                int credit = element.getCredits();
                total += credit;
            }
        }
        return total ;
    }
    public void displayPassedCourses (){
        for (Course element : courses){
            if(element.isPassed())
                System.out.println("_ " + element.getCourseName());

        }
    }
    public void displayFailedCourses (){
        for (Course element : courses){
            if(!element.isPassed())
                System.out.println("_ " + element.getCourseName());

        }
    }
    public String toString (){
        String s = firstName + "\n";
        s+= "StudnetID: " + studentId + "\n";
        s+= "Courses: " + courses.size() + "\n";
        s+= "Grade : " + calculateAverageGrade() + "\n";
        return s ;
    }
}
