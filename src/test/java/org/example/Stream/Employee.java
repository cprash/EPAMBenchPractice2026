package org.example.Stream;

import java.util.List;

public class Employee {

    private int empid;
    private String empName;
    private List<String> contactNums;

    public Employee(int empid, String empName,List<String> contactNums) {
        this.empid = empid;
        this.contactNums = contactNums;
        this.empName = empName;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empid=" + empid +
                ", empName='" + empName + '\'' +
                ", contactNums=" + contactNums +
                '}';
    }

    public int getEmpid() {
        return empid;
    }

    public String getEmpName() {
        return empName;
    }

    public List<String> getContactNums() {
        return contactNums;
    }
}
