package rest.rest1.restapi1.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import rest.rest1.restapi1.model.Employee;
import rest.rest1.restapi1.repository.EmployeeRepo;

import java.util.List;

@RestController


public class EmployeeController {

    @Autowired
    EmployeeRepo employeeRepo;


    @PostMapping("/addEmployee")
    public void addEmployee(@RequestBody Employee employee){
    employeeRepo.save(employee);

    }

    @PostMapping("/getEmployee")
    public Employee getEmployee(@PathVariable Integer id){
       return employeeRepo.findById(id).orElse(null);

    }


    @GetMapping ("/fetchEmployee")
    public List<Employee> fetchEmployee(){
       return employeeRepo.findAll();

    }

    @PutMapping("/updateEmployee")
    public void updateEmployee(@RequestBody Employee employee){

        //fetching existing data or id

        Employee data = employeeRepo.findById(employee.getRno()).orElse(null);
        System.out.println(data);
        // check if null
        if (data!=null){
            data.setName(employee.getName());
            data.setAddress(employee.getAddress());
            employeeRepo.save(data);
        }


}


    @DeleteMapping("/deleteEmployee/{id}")
    public void deleteEmployee(@PathVariable Integer id){
        employeeRepo.deleteById(id);
    }

    @PutMapping("/addEmployeeList")
    public void addEmployeeList(@RequestBody List<Employee> employee){
        employeeRepo.saveAll(employee);
    }


}
