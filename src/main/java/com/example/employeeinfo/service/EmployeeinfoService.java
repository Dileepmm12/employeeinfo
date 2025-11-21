package com.example.employeeinfo.service;

import com.example.employeeinfo.entity.Employeeinfo;
import com.example.employeeinfo.repository.EmployeeinfoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeinfoService {

    private final EmployeeinfoRepository repository;

    public EmployeeinfoService(EmployeeinfoRepository repository) {
        this.repository = repository;
    }

    public Employeeinfo save(Employeeinfo employee) {
        return repository.save(employee);
    }

    public List<Employeeinfo> getAll() {
        return repository.findAll();
    }

    public Employeeinfo getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public Employeeinfo update(String id, Employeeinfo updated) {
        return repository.findById(id)
                .map(emp -> {
                    emp.setName(updated.getName());
                    emp.setEmail(updated.getEmail());
                    emp.setSalary(updated.getSalary());
                    return repository.save(emp);
                }).orElse(null);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}
