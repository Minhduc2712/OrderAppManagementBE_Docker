package com.microserviceJavaSpringboot.employee_service.repository;

import com.microserviceJavaSpringboot.employee_service.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Short> {
    Optional<Employee> findByEmail(String email);

    boolean existsByEmail(String email);

}