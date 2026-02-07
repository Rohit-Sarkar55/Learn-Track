package com.airtribe.leartrack;

import com.airtribe.leartrack.entity.Student;

public class Main {

    public static void main(String[] args) {
        Student s = new Student("Rohit","Sarkar", "rohit@gmail.com");
        Student s1 = new Student("Rahul", "Smith", "rahul@gmail.com");
        System.out.println(s +"\n"+ s1);


    }
}
