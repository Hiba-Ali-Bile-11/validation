package Hiba.edu.ValidationJPA.Controller;



import Hiba.edu.ValidationJPA.DTO.EmployeeResponse;
import Hiba.edu.ValidationJPA.DTO.createRequestDto;
import Hiba.edu.ValidationJPA.Service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController   //JSON FORMAT
@RequestMapping("/employee")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    //requests -- endpoints
    @GetMapping("/all")
    public Collection<EmployeeResponse> getAllEmployees()
    {
        return employeeService.getAllEmployees();
    }

    @GetMapping("{id}")
    public EmployeeResponse getEmployee(@PathVariable String id){
        return employeeService.getEmployee(id);
    }

    @PostMapping
    public void createEmployee(@Valid
                               @RequestBody createRequestDto employee){
        employeeService.addEmployee(employee);
    }
//    @PutMapping("{employeeId}")
//    public void updateEmployee(@PathVariable String employeeId ,  @RequestBody Employee employee){
//        employeeService.updateEmployee(employee.getEmployeeId(), employee);
//    }
}
