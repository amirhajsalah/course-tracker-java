package com.course.tracker;

import java.util.Comparator;

public class CourseComparator {

    public static class StudentAverageComparator implements Comparator<Student> {
        public int compare(Student s1, Student s2) {

            return Double.compare(s1.calculateAverageGrade(), s2.calculateAverageGrade());
        }
    }

    public static class StudentNameComparator implements Comparator<Student> {
        public int compare(Student s1, Student s2) {

            return s1.getIdent().compareToIgnoreCase(s2.getIdent());
        }
    }

    public static class CourseGradeComparator implements Comparator<Course> {
        public int compare(Course c1, Course c2) {

            return Double.compare(c1.getGrade(), c2.getGrade()
            );
        }
    }

    public static class CourseCreditsComparator implements Comparator<Course> {
        public int compare(Course c1, Course c2) {

            return Integer.compare(c1.getCredits(), c2.getCredits()
            );
        }
    }
}