package com.example.gestionemploye.service;


import com.example.gestionemploye.model.EmployeModel;
import com.example.gestionemploye.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EmployeService implements methodeEmployer {


    private EmployeeRepository employeeRepository;
    EmployeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }


    @Override
    public List<EmployeModel> getAll() {
        return this.employeeRepository.findAll();
    }

    @Override
    public EmployeModel getEmployeeByEmail(String email) {
        return this.employeeRepository.findByEmail(email);
    }

    @Override
    public EmployeModel register(EmployeModel employee) {
        return this.employeeRepository.save(employee);
    }

    @Override
    public String delete(Integer id) {
        this.employeeRepository.deleteById(id);
        return "user delete succefully";
    }


}
