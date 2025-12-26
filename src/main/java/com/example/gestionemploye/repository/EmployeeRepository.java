package com.example.gestionemploye.repository;


import com.example.gestionemploye.model.EmployeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeModel, Integer> {

    EmployeModel findByEmail(String email);

    void deleteById(Integer id);
}
