package com.sathya.restapi.controller;
import com.sathya.restapi.service.EmployeeService;

import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

import javax.net.ssl.SSLEngineResult.Status;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sathya.restapi.SpringBootMvcApplication;
import com.sathya.restapi.models.Employee;

@RestController
@RequestMapping("api/users")
public class EmployeeController {
	@Autowired
	EmployeeService employeeService;

//    private final SpringBootMvcApplication springBootMvcApplication;
//
//    private final EmployeeService employeeService;
//
//    EmployeeController(EmployeeService employeeService, SpringBootMvcApplication springBootMvcApplication) {
//        this.employeeService = employeeService;
//        this.springBootMvcApplication = springBootMvcApplication;
    
	@GetMapping("/greet")
	public String greet() {
		return "welcome to REST Apis.......";
		
		
	}
	@PostMapping("/submit")
    public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid Employee employee) {
         Employee saveEmployeeData = employeeService.saveEmployeeData(employee);
         return ResponseEntity.status(HttpStatus.CREATED)
        		 .header("info"," data created successfully")
        		 .body(saveEmployeeData);
		// return null;
		
    }

	@GetMapping("/getall")
	public ResponseEntity<List<Employee>>getEmployee(){
		List<Employee> employees=employeeService.getEmployeeService();
				return ResponseEntity.status(HttpStatus.OK)
						.header("info", "data retrieved success")
						.body(employees);
	}
	
	@GetMapping("/{id}")
 public ResponseEntity<Employee> getEmployeeById(@PathVariable("id")Long id)
 {
	Employee employee=employeeService.getEmployeeById(id);
	return ResponseEntity.ok(employee);
 }
	
@DeleteMapping("/{id}")
public ResponseEntity<Employee>deleteEmployeeById(@PathVariable("id")Long id){
	employeeService.deleteById(id);
	return ResponseEntity.noContent().build();
   }

@PutMapping("/{id}")
public ResponseEntity<Employee>updateEmployee(@PathVariable("id")Long id,@RequestBody Employee updatedEmpDetails){
	
	Employee employee = employeeService.updateEmpById(id,updatedEmpDetails);
	return ResponseEntity.status(HttpStatus.OK)
			.header("info", "data updated successfully")
			.body(employee);
	
			}
@PatchMapping("/{id}")
public ResponseEntity<Employee> updateSpecificEmployeeData(
        @PathVariable("id") Long id,
        @RequestBody Map<String, Object> updateDetails) {
    
    Employee updatedEmployee = employeeService.updateData(id, updateDetails);
    return ResponseEntity.status(HttpStatus.OK)
    		.header("info","new update done")
        .body(updatedEmployee);
}

	@PostMapping("/bulk")
	public ResponseEntity<List<Employee>> saveAllEmployees(@RequestBody List<Employee> employees){
		List<Employee> saveAllEmployees = employeeService.saveAllEmployees(employees);
		
return ResponseEntity.status(HttpStatus.OK)
		.header("info", "data save success")
		.body(saveAllEmployees);
		
	}
	
	@GetMapping("/count")
	public ResponseEntity<Long> getEmployeecount(){
		Long employeecount = employeeService.getEmployeecount();
		return ResponseEntity.status(HttpStatus.OK)
				.header("info", "data count done")
				.body(employeecount);
	}
	

	
	
		@DeleteMapping("/deleteAll")
		public ResponseEntity<Void> deleteEmployees()
		{
		employeeService.deleteEmployees();
		return ResponseEntity.noContent().build();
		
	}
}
	



	

