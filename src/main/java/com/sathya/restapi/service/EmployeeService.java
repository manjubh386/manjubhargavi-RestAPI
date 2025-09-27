package com.sathya.restapi.service;

import com.sathya.restapi.Exceptions.EmployeeNotFoundException;
import com.sathya.restapi.Exceptions.IllegalDepartmentArgumentException;
import com.sathya.restapi.models.Employee;
import com.sathya.restapi.repositary.EmployeeRepositary;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
//import com.example.demo.model.Employee;
//import com.example.demo.repository.EmployeeRepository;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepositary employeeRepository;

    public Employee saveEmployeeData(Employee employee) {
    	

    	// Make first letter uppercase
    			String dept = employee.getDept();
    			dept = dept.substring(0, 1).toUpperCase() + dept.substring(1).toLowerCase();

    			// Set 
    			employee.setDept(dept);

    			// Check if valid department
    			if (!dept.equals("Hr") && !dept.equals("Developer") && !dept.equals("Tester")) {
    			    throw new IllegalDepartmentArgumentException("Department is invalid");
    			}
    			
    	        
    			
    		 // Calculate bonus if salary > 30,000 (10%)
    	    double salary = employee.getSalary();
    	    if (salary > 30000) {
    	        double bonus = salary * 0.10;
    	        employee.setBonus(bonus);
    	    } else {
    	        employee.setBonus(0);
    	    }
    		
    	    //  Calculate PF (5% of salary)
    	    double pf = salary * 0.05;
    	    employee.setPf(pf);

    	    //Calculate tax (30% of salary)
    	    double tax = salary * 0.30;
    	    employee.setTax(tax);
    		
    	 // Normalize gender
    	    String gender = employee.getGender();
    	    if ("Male".equalsIgnoreCase(gender)) {
    	        employee.setGender("M");
    	    } else if ("Female".equalsIgnoreCase(gender)) {
    	        employee.setGender("F");
    	    }
    		 
    		

        // Save final employee
        return employeeRepository.save(employee);
    }

	public List<Employee> getEmployeeService() {
		// TODO Auto-generated method stub
		List<Employee> employees=employeeRepository.findAll();
		return employees;
	}

	public  Employee getEmployeeById(Long id) {
	
		Optional<Employee> optionalemp = employeeRepository.findById(id);
		return optionalemp.orElseThrow(()->new EmployeeNotFoundException("the emp with"+id+"not found"));
		
	}

	public void deleteById(Long id) {
		if (employeeRepository.existsById(id)) {
			employeeRepository.deleteById(id);
			
		}
		else {
			throw new RuntimeException("data not available");
		}
	}

		public Employee updateEmpById(Long id, Employee updatedEmpDetails) {
			
			//based on the Id get the existing employee
			
			Optional<Employee> optionalemp = employeeRepository.findById(id);
			Employee existEmployee=optionalemp.orElseThrow(()->new EmployeeNotFoundException("data not found"));
			
			//update the existing emp with new updated employee
			
			existEmployee.setName(updatedEmpDetails.getName());
			existEmployee.setSalary(updatedEmpDetails.getSalary());
			existEmployee.setDept(updatedEmpDetails.getDept());
			existEmployee.setGender(updatedEmpDetails.getGender());
			
			//save the updated employee
			return employeeRepository.save(existEmployee);
			
		
	}

		public Employee updateData(Long id, Map<String, Object> updateDetails) {
			
			//based on the Id get the existing employee
			
			Optional<Employee> optionalEmployee = employeeRepository.findById(id);
			Employee existingemployee=optionalEmployee.orElseThrow(()->new EmployeeNotFoundException
					("Employee not found with id"+id));
			
			//update the existing employee with new update details.
			
			updateDetails.forEach((k,v)->{
				
				switch (k) {
				case "name":existingemployee.setName((String) v); 
					 break;
				case "salary":existingemployee.setSalary((Double) v);
				break;
				case "gender":existingemployee.setGender((String) v);
				break;
				case "dept":existingemployee.setDept((String) v);
				break;
				
				default:
					throw new IllegalArgumentException("Unexpected value: " + k);
				}
			}
			);
		
		return employeeRepository.save(existingemployee);
		}

		public List<Employee> saveAllEmployees(List<Employee> employees) {
			List<Employee> saveAll = employeeRepository.saveAll(employees);
			
			return saveAll;
			
					
		}

		public Long getEmployeecount() {
			long count = employeeRepository.count();
			return count;
			
		}

		public void deleteEmployees() {
			employeeRepository.deleteAll();
			
			
		}
}

	
	
	

