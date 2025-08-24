package com.example.fun.controller;

import com.example.fun.entity.Emp;
import com.example.fun.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


@RestController
@RequestMapping("/emp")
public class EmpCon {
    public static final Logger log =LogManager.getLogger(EmpCon.class);
    @Autowired
    public  EmpService empService;

    @PostMapping("/addEmp")
    public ResponseEntity<String> addEmp(@RequestBody Emp emp){
      empService.addEmp(emp);
      log.info("afnuafna");
      log.
      return ResponseEntity.ok("Success");
    }
}
