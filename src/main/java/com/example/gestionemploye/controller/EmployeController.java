package com.example.gestionemploye.controller;


import com.example.gestionemploye.controller.data.Create;
import com.example.gestionemploye.model.EmployeModel;
import com.example.gestionemploye.service.EmployeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/employer")
public class EmployeController {

    private EmployeService employe ;
    EmployeController(EmployeService employe){
        this.employe = employe ;
    }

    @PostMapping
    public EmployeModel register(@Valid @RequestBody Create data){
        return this.employe.register(new EmployeModel(
                data.getFirstname(),
                data.getLastname(),
                data.getEmail(),
                data.getPassword()
        ));
    }

    @GetMapping
    public List<EmployeModel> GetAll(){
        return  this.employe.getAll();
    }

    @PostMapping("/email")
    public EmployeModel findbyemail(String email){
        return this.employe.getEmployeeByEmail(email);
    }



    @DeleteMapping
    public String delete(@PathVariable("id") Integer id){
        return this.employe.delete(id);
    }


}
