package com.example.employeeinfo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "employees")
public class Employeeinfo {

    @Id
    private String id;   // MongoDB ObjectId stored as String

    private String name;
    private String email;
    private double salary;
}
