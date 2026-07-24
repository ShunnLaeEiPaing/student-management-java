/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DIT2A04_Assignment2_ChanChanWathan_ShunnLaeEiPaing;

import static DIT2A04_Assignment2_ChanChanWathan_ShunnLaeEiPaing.AdminManagement.students;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Chan Chan Wathan, Shunn Lae Ei Paing
 */

//Class: DIT/FT/2A/04
//Admission Number: p2340193
//Name: Chan Chan Wathan
//loadStudentsFromFile

//Class: DIT/FT/2A/04
//Admission Number: p2340528
//Name: Shunn Lae Ei Paing
//readStudents, writeStudentsToFile

public class FileHandler {

    public static List<Student> loadStudentsFromFile(String filename) {
        List<Student> studentList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line = br.readLine();

            //First line of the file is total number of students
            int totalStudents = Integer.parseInt(line.trim());

            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    String[] dataArr = line.split(";");
                    String className = dataArr[0];
                    String adminNum = dataArr[1];
                    String name = dataArr[2];
                    int numberOfModules = Integer.parseInt(dataArr[3]);

                    //Create a list for modules
                    List<Module> modules = new ArrayList<>();

                    //Process each module information
                    for (int i = 0; i < numberOfModules; i++) {
                        line = br.readLine();
                        if (line != null) {
                            String[] moduleArr = line.split(";");
                            String moduleCode = moduleArr[0];
                            String moduleName = moduleArr[1];
                            int creditUnit = Integer.parseInt(moduleArr[2]);
                            double mark = Double.parseDouble(moduleArr[3]);
                            modules.add(new Module(moduleCode, moduleName, creditUnit, mark));
                        }
                    }
                    //Create Student Object and add to the list
                    studentList.add(new Student(name, adminNum, className, modules.toArray(new Module[0])));
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return studentList;
    }

    public static ArrayList<Student> readStudents() {
        // ArrayList<Student> students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line = br.readLine(); // Read the count of students
            int studentCount = Integer.parseInt(line.trim());

            for (int i = 0; i < studentCount; i++) {
                ArrayList<Module> studentModules = new ArrayList<>(); // Initialize inside the loop

                line = br.readLine(); // Read student information
                if (line == null || line.isEmpty()) {
                    throw new IOException("Invalid student information line");
                }
                String[] studentInfo = line.split(";");
                if (studentInfo.length < 4) {
                    throw new IOException("Invalid student information format");
                }

                String className = studentInfo[0];
                String adminNumber = studentInfo[1];
                String studentName = studentInfo[2];
                int moduleCount = Integer.parseInt(studentInfo[3]);

                for (int j = 0; j < moduleCount; j++) {
                    line = br.readLine(); // Read module information
                    if (line == null || line.isEmpty()) {
                        throw new IOException("Invalid module information line");
                    }
                    String[] moduleInfo = line.split(";");
                    if (moduleInfo.length < 4) {
                        throw new IOException("Invalid module information format");
                    }

                    String moduleCode = moduleInfo[0];
                    String moduleName = moduleInfo[1];
                    int creditUnit = Integer.parseInt(moduleInfo[2]);
                    double mark = Double.parseDouble(moduleInfo[3]);

                    Module module = new Module(moduleCode, moduleName, creditUnit, mark);
                    studentModules.add(module);
                }

                Module[] studentModuleArr = studentModules.toArray(new Module[0]);
                Student student = new Student(studentName, adminNumber, className, studentModuleArr);
                students.add(student);

                br.readLine(); // Read the blank line between students
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return students;
    }

    public static void writeStudentsToFile(ArrayList<Student> students) {
        try {
            FileWriter fw = new FileWriter("students.txt", false); // Set append to false
            PrintWriter pw = new PrintWriter(fw);
            pw.print("");
            pw.close();

            fw = new FileWriter("students.txt", true);
            pw = new PrintWriter(fw);

            pw.print(students.size() + "\n"); // Write the total number of students

            for (Student stud : students) {
                pw.println(stud.getClassName() + ";" + stud.getAdminNumber() + ";" + stud.getStudentName() + ";" + stud.getStudentModules().length);
                // pw.println("Modules");
                for (Module module : stud.getStudentModules()) {
                    pw.println(module.getModuleCode() + ";" + module.getModuleName() + ";" + module.getCreditUnit() + ";" + module.getMark() + ";");
                }
                pw.println();
            }

            pw.close();
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
