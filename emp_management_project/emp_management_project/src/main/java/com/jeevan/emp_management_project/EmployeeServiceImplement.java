package com.jeevan.emp_management_project;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class EmployeeServiceImplement implements EmployeeService {
    @Autowired
    EmployeeRepository  employeeRepository;
    public EmployeeServiceImplement(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    List<Employee> employees = new ArrayList<>();
    @Override
    public String createEmoployee(Employee employee) {
        EmployeeEntity employeeEntity = new EmployeeEntity();
        BeanUtils.copyProperties(employee, employeeEntity);
        employeeRepository.save(employeeEntity);
        //employees.add(employee);
        return "employee Added Successfully";
    }

    @Override
    public List<Employee> readEmoployees() {
        List<EmployeeEntity> employeeList= employeeRepository.findAll();
        List<Employee> employees = new ArrayList<>();
        for (EmployeeEntity employeeEntity : employeeList) {
            Employee employee = new Employee();
            BeanUtils.copyProperties(employeeEntity, employee);
            employees.add(employee);
        }
        return employees;
    }

    @Override
    public boolean deleteEmoployee(Long id) {
        //employees.remove(id);
        employeeRepository.deleteById(id);
        return true;
    }

    @Override
    public String updateEmoployee(Long id, Employee employee) {
        EmployeeEntity existingEmployee = employeeRepository.findById(id).get();
        BeanUtils.copyProperties(employee, existingEmployee);
        employeeRepository.save(existingEmployee);
        return "employee Update Successfully";
    }

}
