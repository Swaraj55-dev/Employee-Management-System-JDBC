package com.model;

public class Employee {

    private int id;
    private String name;
    private String email;
    private String department;
    private double salary;
    private String designation;
    private String city;
    private long phone;
    private int age;
    private String joiningDate;

    // Default Constructor
    public Employee() {
    }

    // Parameterized Constructor
    public Employee(int id, String name, String email, String department,
                    double salary, String designation, String city,
                    long phone, int age, String joiningDate) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.designation = designation;
        this.city = city;
        this.phone = phone;
        this.age = age;
        this.joiningDate = joiningDate;
    }

    // Getters and Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public long getPhone() { return phone; }
    public void setPhone(long phone) { this.phone = phone; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getJoiningDate() { return joiningDate; }
    public void setJoiningDate(String joiningDate) { this.joiningDate = joiningDate; }
}

