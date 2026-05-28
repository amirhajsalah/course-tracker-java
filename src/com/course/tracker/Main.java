package com.course.tracker;

import java.io.IO;
import java.util.ArrayList;

public class Main {
    public static void main (String[] args){
        Course AmirProgramming = new Course ("Programmierumg 1", "Dr.Balg", 9, 3.0, 1);
        Course MauriceProgramming = new Course("Programmierung 1", "Dr.Balg", 9, 2.0, 1);
        Course AmirMath = new Course("Mathematische Grundlagen und Lineare Algebra", "Dr.Brown", 9, 1.7, 1);
        Course MauriceMath = new Course("Mathematische Grundlagen und Lineare Algebra", "Dr.Brown", 9, 2.7, 1);
        Course AmirPhysics = new Course("Physics", "Dr.Schmidt", 6, 3.0, 1);
        Course MauriceDataBase = new Course("DatenBanken", "Dr.Schneider", 6, 5.0, 1);

        Student s1 = new Student("Amir","Haj Salah", 9057478);
        Student s2 = new Student("Maurice", "Müller", 9057472);

        s1.addcourse(AmirProgramming);
        s1.addcourse(AmirMath);
        s1.addcourse(AmirPhysics);

        s2.addcourse(MauriceProgramming);
        s2.addcourse(MauriceMath);
        s2.addcourse(MauriceDataBase);

        IO.println("-----Amir Courses-----");
        s1.displaycourse();

        System.out.println();

        IO.println("-----Maurice Courses-----");
        s2.displaycourse();

        System.out.println();

        System.out.println("Amir Average Grade : " + s1.calculateAverageGrade());
        System.out.println("Amir Total Credits : " + s1.calculateCredits());

        System.out.println();

        System.out.println("Maurice Average Grade : " + s2.calculateAverageGrade());
        System.out.println("Mauriuce Total Credits : " + s2.calculateCredits());

        System.out.println();

        System.out.println("Amir Passed Courses :");
        s1.displayPassedCourses();

        System.out.println();

        System.out.println("Maurice Failed Courses :");
        s2.displayFailedCourses();

        System.out.println();

        CourseManager manager = new CourseManager();

        manager.addStudent(s1);
        manager.addStudent(s2);

        System.out.println("===== ALL STUDENTS =====");
        manager.displayStudents();

        System.out.println("===== STUDENTS IN PROGRAMMING =====");
        manager.displayStudentsByCourse("Programmierung 1");

        ArrayList<Student> students = new ArrayList<>();

        students.add(s1);
        students.add(s2);

        students.sort(new CourseComparator.StudentAverageComparator());
        System.out.println("===== SORTED BY AVERAGE =====");
        for (Student student : students) {
            System.out.println(student);
        }

        students.sort(new CourseComparator.StudentNameComparator());
        System.out.println("===== SORTED BY NAME =====");
        for (Student student : students) {
            System.out.println(student);
        }

        ArrayList<Course> ahmedCourses = new ArrayList<>();
        ahmedCourses.add(AmirMath);
        ahmedCourses.add(AmirPhysics);
        ahmedCourses.add(AmirProgramming);
        ahmedCourses.sort(new CourseComparator.CourseGradeComparator());
        System.out.println("===== AHMED COURSES SORTED BY GRADE =====");
        for (Course course : ahmedCourses) {
            System.out.println(course);
            System.out.println();
        }






    }
}
