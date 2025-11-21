package com.example.employeeinfo.repository;

import com.example.employeeinfo.entity.Employeeinfo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeinfoRepository extends MongoRepository<Employeeinfo, String> {
}
