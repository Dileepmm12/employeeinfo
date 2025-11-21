package com.example.employeeinfo.controller;

import com.example.employeeinfo.entity.Employeeinfo;
import com.example.employeeinfo.service.EmployeeinfoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeinfoController {

    private final EmployeeinfoService service;

    public EmployeeinfoController(EmployeeinfoService service) {
        this.service = service;
    }

    @PostMapping
    public Employeeinfo save(@RequestBody Employeeinfo employee) {
        return service.save(employee);
    }

    @GetMapping
    public List<Employeeinfo> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Employeeinfo getById(@PathVariable String id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Employeeinfo update(@PathVariable String id, @RequestBody Employeeinfo employee) {
        return service.update(id, employee);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.delete(id);
        return "Deleted Successfully";
    }
}
