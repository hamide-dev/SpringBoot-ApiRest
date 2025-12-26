package com.example.gestionemploye.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "employe")
@NoArgsConstructor
public class EmployeModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;

    @Column(name = "firstname" ,nullable = false )
    private String firstname ;

    @Column(name = "lastname", nullable = false)
    private String lastname ;

    @Column(name = "email" ,nullable = false ,unique = true)
    private String email ;

    @Column(name = "password" ,nullable = false)
    private  String password ;


    public EmployeModel(String firstname, String lastname, String email, String password) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.password = password;
    }
}
