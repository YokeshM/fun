package com.example.fun.repo;

import com.example.fun.controller.EmpCon;
import com.example.fun.entity.Emp;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpRepo extends JpaRepository<Emp,Integer> {
    public static final Logger log = LogManager.getLogger(EmpCon.class);
    log.
}
