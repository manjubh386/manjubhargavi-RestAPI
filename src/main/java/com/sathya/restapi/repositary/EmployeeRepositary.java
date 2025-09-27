package com.sathya.restapi.repositary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sathya.restapi.models.Employee;
@Repository

public interface EmployeeRepositary extends JpaRepository<Employee, Long> {

}
