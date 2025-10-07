package com.example.gradetracker.model;



import org.springframework.data.annotation.Id;

import org.springframework.data.mongodb.core.mapping.Document;



@Document(collection = "students")

public class Student {

    @Id

    private String id;

    private String name;

    private String rollNo;

    private String email;

    private String department;

    private Marks marks;



// derived

    private int total;

    private double average;

    private double percentage;

    private double gpa;

    private String gradeLetter;



    public Student() {}



    public Student(String id, String name, String rollNo, String email, String department, Marks marks) {

        this.id = id; this.name = name; this.rollNo = rollNo; this.email = email; this.department = department; this.marks = marks;

    }



// getters & setters

    public String getId() { return id; }

    public void setId(String id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getRollNo() { return rollNo; }

    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getDepartment() { return department; }

    public void setDepartment(String department) { this.department = department; }

    public Marks getMarks() { return marks; }

    public void setMarks(Marks marks) { this.marks = marks; }



    public int getTotal() { return total; }

    public double getAverage() { return average; }

    public double getPercentage() { return percentage; }

    public double getGpa() { return gpa; }

    public String getGradeLetter() { return gradeLetter; }



// calculation helper

    public void calculateDerivedFields() {
        if (marks == null) return;

        int sum = 0;
        int count = 0;
        if (marks.getOs() != null) { sum += marks.getOs(); count++; }
        if (marks.getDsa() != null) { sum += marks.getDsa(); count++; }
        if (marks.getJavaMarks() != null) { sum += marks.getJavaMarks(); count++; }
        if (marks.getCpp() != null) { sum += marks.getCpp(); count++; }
        if (marks.getPython() != null) { sum += marks.getPython(); count++; }
        if (marks.getCn() != null) { sum += marks.getCn(); count++; }
        if (marks.getMaths() != null) { sum += marks.getMaths(); count++; }
        if (marks.getOose() != null) { sum += marks.getOose(); count++; }
        if (marks.getAptitude() != null) { sum += marks.getAptitude(); count++; }
        if (marks.getSystemDesign() != null) { sum += marks.getSystemDesign(); count++; }

        this.total = sum;
        if (count == 0) {
            this.average = 0.0;
            this.percentage = 0.0;
            this.gpa = 0.0;
        } else {
            this.average = ((double) sum) / ((double) count);
            this.percentage = (sum / (count * 100.0)) * 100.0;
            this.gpa = Math.round((this.average / 100.0 * 10.0) * 100.0) / 100.0;
        }

        if (percentage >= 90) gradeLetter = "A+";
        else if (percentage >= 80) gradeLetter = "A";
        else if (percentage >= 70) gradeLetter = "B";
        else if (percentage >= 60) gradeLetter = "C";
        else if (percentage >= 50) gradeLetter = "D";
        else gradeLetter = "F";
    }

}