package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        @SuppressWarnings("resource")
		ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Student student = context.getBean(Student.class);

        // Take runtime input
        System.out.print("Enter Student ID: ");
        student.setId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        student.setName(sc.nextLine());

        System.out.print("Enter Gender: ");
        student.setGender(sc.nextLine());

        student.display();

        sc.close();
    }
}
