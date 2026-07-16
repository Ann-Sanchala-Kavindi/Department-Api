package com.kavindi.department_service.controller;


import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kavindi.department_service.client.EmployeeClient;
import com.kavindi.department_service.model.Department;
import com.kavindi.department_service.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/department")
public class DepartmentController {

    private static final Logger logger=LoggerFactory.getLogger(DepartmentController.class);

    private final DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeClient employeeClient;

    @PostMapping
    public Department add(@RequestBody Department department){

        logger.info("Department add: {}",department);

        return departmentRepository.addDepartment(department);
    }

    @GetMapping
    public List<Department> findAll(){

        logger.info("department find");
        return departmentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Department findById(Long id){

        logger.info("Department find: id={}", id);

        return departmentRepository.findById(id);

    }


    
}
