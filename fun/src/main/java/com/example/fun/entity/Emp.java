package com.example.fun.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Table(name= "employees")
@NoArgsConstructor
@AllArgsConstructor

public class Emp {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int sNo;
    private String empName;
    private String empNumber;
    //added department
    private String department;
    //added role
    private String role;
    public String getRole(){
        return role;
    }
    public void setRole(String role){
        this.role=role;
    }
    public String getDepartment(){
        return department;}
    public void setDepartment(String department){
        this.department=department;
    }


    public int getsNo() {
        return sNo;
    }

    public void setsNo(int sNo) {
        this.sNo = sNo;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpNumber() {
        return empNumber;
    }

    public void setEmpNumber(String empNumber) {
        this.empNumber = empNumber;
    }
// this is master branch



}
