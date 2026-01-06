package com.jeevan.emp_management_project;

import java.util.List;

public interface EmployeeService {

    String createEmoployee(Employee employee);
    List<Employee> readEmoployees();
    boolean deleteEmoployee(Long id);
    String updateEmoployee(Long id, Employee employee);

   // Employee readEmoployee(Long id);
}
