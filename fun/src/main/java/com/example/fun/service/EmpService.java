package com.example.fun.service;

import com.example.fun.entity.Emp;
import com.example.fun.repo.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpService {
    @Autowired
    EmpRepo empRepo;

    public void addEmp(Emp emp){
      try{
        Emp e = new Emp();
        e.setEmpName(emp.getEmpName());
        e.setEmpNumber(emp.getEmpNumber());
        empRepo.save(e);
    } catch (Exception e) {
          System.out.println(e);
          throw new RuntimeException(e);

      }
    }
}
