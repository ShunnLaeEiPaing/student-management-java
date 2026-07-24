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

public class Module {
    
    //Declare instant variables
    private String moduleCode;
    private String moduleName;
    private int creditUnit;
    private double mark;
    
    //Constructor
    public Module(String moduleCode, String moduleName, int creditUnit, double mark) {
        this.moduleCode = moduleCode;
        this.moduleName = moduleName;
        this.creditUnit = creditUnit;
        this.mark = mark;
    }
    
    //Getter and setter for moduleCode
    public String getModuleCode() {
        return moduleCode;
    }

    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }

    //Getter and setter for moduleName
    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    //Getter and setter for creditUnit
    public int getCreditUnit() {
        return creditUnit;
    }

    public void setCreditUnit(int creditUnit) {
        this.creditUnit = creditUnit;
    }

    //Getter and setter for mark
    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }
}
