package rest.rest1.restapi1.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import rest.rest1.restapi1.model.Employee;

public interface EmployeeRepo extends MongoRepository<Employee,Integer> {


}
