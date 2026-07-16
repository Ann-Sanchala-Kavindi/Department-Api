package com.example.employeeService.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeeService.model.Employee;
import com.example.employeeService.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employee")
public class EmployeeController {

    private static final Logger logger=LoggerFactory.getLogger(EmployeeController.class);

    
    private final EmployeeRepository employeeRepository;

    @PostMapping
    public Employee add(@RequestBody Employee employee){

        logger.info("Employee add : {}",employee);

        return employeeRepository.add(employee);

        
    }

    @GetMapping
    public List <Employee> findAll(){

        logger.info("Employee find");
        return employeeRepository.findAll();
    }

    @GetMapping("/{id}")
    public Employee findById(@PathVariable ("id") Long id){

        logger.info("Employee find: id={}",id);
        return employeeRepository.findById(id);
    }

    @GetMapping("/department/{departmentId}")
    public List<Employee> findByDepartment(@PathVariable ("departmentId") Long departmentId){

        logger.info("Employee find: departmentId={}",departmentId);
        return employeeRepository.findByDepatmentId(departmentId);
    }


    
}
