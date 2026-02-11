package com.task3;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

import com.task3.entity.Department;
import com.task3.entity.Employee;

public class App {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Scanner scanner = new Scanner(System.in);

        // Create Department
        System.out.println("Enter Department Name:");
        String deptName = scanner.nextLine();
        Department dept = new Department(deptName);
        session.persist(dept); // Save Department first

        // Create Employees
        System.out.println("Enter number of employees to add:");
        int numEmployees = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < numEmployees; i++) {
            System.out.println("Enter name for Employee " + (i + 1) + ":");
            String empName = scanner.nextLine();
            Employee emp = new Employee(empName, dept);
            session.persist(emp);
        }

        tx.commit();
        scanner.close();
        session.close();
        factory.close();

        System.out.println("Department and Employees saved successfully!");
    }
}
