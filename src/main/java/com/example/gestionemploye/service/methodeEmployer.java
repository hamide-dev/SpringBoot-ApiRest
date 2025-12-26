package com.example.gestionemploye.service;


import com.example.gestionemploye.model.EmployeModel;

import java.util.List;

public interface methodeEmployer {

    List<EmployeModel> getAll();

    EmployeModel getEmployeeByEmail(String email);

    EmployeModel register(EmployeModel employee);
    String delete(Integer id);

}
