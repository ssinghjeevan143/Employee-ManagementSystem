package com.jeevan.emp_management_project;
import java.io.Serializable;
import java.util.*;

import jakarta.persistence.metamodel.SingularAttribute;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.AbstractPersistable;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
public class Controller {

    //EmployeeService employeeService = new EmployeeServiceImplement();
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/employees")
    public List<Employee> getAllEmployee(){
        return employeeService.readEmoployees();
    }

//    @GetMapping("/employees/{id}")
//    public List<Employee> getAllEmployeeById(@PathVariable Long id){
//        return employeeService.readEmoployee(id);
//    }

    @PostMapping("/employees")
    public String createEmployee(@RequestBody Employee employee){
        //employees.add(employee);
        return employeeService.createEmoployee(employee);

    }

    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable Long id){
        if(employeeService.deleteEmoployee(id)){
            return "Employee Deleted Successfully";
        }
        return "Employee Deleted Failed";
    }
    @PutMapping("employees/{id}")
    public String updateEmployee(Long id, @RequestBody Employee employee){
        return employeeService.updateEmoployee(id, employee);
    }

}
