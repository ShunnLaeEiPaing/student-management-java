/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DIT2A04_Assignment2_ChanChanWathan_ShunnLaeEiPaing;

/**
 *
 * @author Chan Chan Wathan, Shunn Lae Ei Paing
 */

//Class: DIT/FT/2A/04
//Admission Number: p2340193
//Name: Chan Chan Wathan

//Class: DIT/FT/2A/04
//Admission Number: p2340528
//Name: Shunn Lae Ei Paing

public class Student {
    //Declare instant variables
    private String studentName;
    private String adminNumber;
    private String className;
    private Module[] studentModules;
    private int moduleCount;
    private double studentGpa;
    private boolean attendance;
    
    //Constructor
    public Student(String studentName, String adminNumber, String className, Module[] studentModules) {
        this.studentName = studentName;
        this.adminNumber = adminNumber;
        this.className = className;
        this.studentModules = studentModules;
        this.moduleCount = studentModules.length;
        this.studentGpa = calculateStudentGpa();
    }
    
    //Getter and Setter for studentName
    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    //Getter and Setter for adminNumber
    public String getAdminNumber() {
        return adminNumber;
    }

    public void setAdminNumber(String adminNumber) {
        this.adminNumber = adminNumber;
    }

    //Getter and Setter for className
    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    //Getter and setter for studentModules
    public Module[] getStudentModules() {
        return studentModules;
    }

    public void setStudentModules(Module[] studentModules) {
        this.studentModules = studentModules;
        this.moduleCount = studentModules.length;
        this.studentGpa = calculateStudentGpa();
    }

    //Getter and calculation of GPA
    public double getStudentGpa() {
        return studentGpa;
    }

    public double calculateStudentGpa() {
        //Declare variables
        double totalWeightedMark = 0.0;
        int totalCreditUnits = 0;
        for (int i = 0; i < moduleCount; i++) {
            //Formula to calculate GPA
            totalWeightedMark += studentModules[i].getCreditUnit() * getMarkValue(studentModules[i].getMark());
            totalCreditUnits += studentModules[i].getCreditUnit();
        }
        //If there is no credit unit, return 0.0   
        double gpa = (totalCreditUnits == 0) ? 0 : totalWeightedMark / totalCreditUnits;
        return Math.round(gpa * 100.0) / 100.0;
    }
    
    public boolean getAttendance() {
        return attendance;
    }

    public void setAttendance(boolean attendance) {
        this.attendance = attendance;
    }

    //Change mark to calculate GPA
    public double getMarkValue(double mark) {
        if (mark >= 80) {
            return 4.0;
        } else if (mark >= 70 && mark < 80) {
            return 3.0;
        } else if (mark >= 60 && mark < 70) {
            return 2.0;
        } else if (mark >= 50 && mark < 60) {
            return 1.0;
        } else {
            return 0.0;
        }
    }

    //Convert mark to grade
    public char markGrade(double mark) {
        if (mark >= 80) {
            return 'A';
        } else if (mark >= 70 && mark < 80) {
            return 'B';
        } else if (mark >= 60 && mark < 70) {
            return 'C';
        } else if (mark >= 50 && mark < 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
