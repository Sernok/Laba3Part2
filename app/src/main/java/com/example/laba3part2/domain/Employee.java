package com.example.laba3part2.domain;

public class Employee {
    private int empId;
    private String name;
    private String ssn;
    private double salary;

    // Конструктор с параметрами
    public Employee(int empId, String name, String ssn, double salary) {
        this.empId = empId;
        this.name = name;
        this.ssn = ssn;
        this.salary = salary;
    }

    // Геттеры
    public int getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public String getSsn() {
        return ssn;
    }

    public double getSalary() {
        return salary;
    }

    // Сеттер только для name
    public void setName(String name) {
        this.name = name;
    }

    // Метод увеличения зарплаты
    public void raiseSalary(double increase) {
        if (increase > 0) {
            salary += increase;
        }
    }
}