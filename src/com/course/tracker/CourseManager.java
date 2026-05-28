package com.course.tracker;

import java.util.ArrayList;

public class CourseManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public void displayStudents() {
        System.out.println("All Student :");
        for (Student student : students) {
            System.out.println(student.toString());
        }
        System.out.println(" ");
    }

    public void displayStudentsByCourse(String courseName) {
        System.out.println("All Student by " + courseName + " :");
        for (Student student : students) {
            if (student.hasCourse(courseName)) {
                System.out.println(student.toString());
            }
        }
        System.out.println(" ");
    }

    public void findBestStudentByCourse(String courseName) {
        String s = "Best students in " + courseName + "\n";
        ArrayList<Student> beststu = new ArrayList<>();
        double bestgrade = 5.0;
        for (Student student : students) {
            if (student.hasCourse(courseName)) {
                double grade = student.getGradeOfThisCourse(courseName);
                if (grade < bestgrade) {
                    bestgrade = grade;
                    beststu.clear();
                    beststu.add(student);
                } else if (grade == bestgrade) {
                    beststu.add(student);
                }
            }
        }
        if (beststu.size() == 0) {
            s += "There is no student in this course.\n";
        } else {
            for (Student student : beststu) {
                s += "_ " + student.getIdent() + "\n";
            }
        }
        System.out.println(s);
    }
}
