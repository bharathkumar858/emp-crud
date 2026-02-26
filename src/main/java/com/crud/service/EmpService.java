package com.crud.service;

import java.util.List;   // ✅ ADD THIS

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.repository.EmpRepository;
import com.crud.entity.Emp;

@Service
public class EmpService {
    
    @Autowired
    private EmpRepository repo;
    
    // adding data into db
    public Emp addEmp(Emp e) {
        return repo.save(e);
    }

    public List<Emp> getAllEmp() {
        return repo.findAll();
    }
}