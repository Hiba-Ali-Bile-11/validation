package Hiba.edu.ValidationJPA.Service;


import Hiba.edu.ValidationJPA.DTO.EmployeeResponse;
import Hiba.edu.ValidationJPA.DTO.createRequestDto;
import Hiba.edu.ValidationJPA.DTO.updateRequestDto;
import Hiba.edu.ValidationJPA.Model.Employee;
import Hiba.edu.ValidationJPA.Repository.EmployeeRepository;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.Collection;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;
    private AtomicLong idGenerator = new AtomicLong();

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }


    //operations
    public void addEmployee(createRequestDto employeeRequest) {


        String empId = "EMP" + idGenerator.incrementAndGet();

//        convert dto to model (entity)
        Employee newEmployee = new Employee(
                empId,
                employeeRequest.getName(),
                employeeRequest.getEmail(),
                employeeRequest.getDepartment(),
                employeeRequest.getSalary(),
                employeeRequest.getNationalId(),
                employeeRequest.getBankAccountNumber(),
                employeeRequest.getPerformanceRating()
        );


        repo.save(newEmployee);
    }

    //get by id

    public EmployeeResponse getEmployee(String employeeId) {
        Employee result = repo.findById(employeeId).orElse(null);
        return EmployeeResponse.from(result);
    }
    //delete

    public void removeEmployee(String employeeId)
    {
        repo.deleteById(employeeId);
    }
    //getall

    public Collection<EmployeeResponse> getAllEmployees() {

        Collection<Employee> result = repo.findAll();
        return EmployeeResponse.from(result);

    }
    //updte

    public void updateEmployee(updateRequestDto employeeRequest) {
        Employee emp = repo.findById(employeeRequest.getEmployeeId()).orElse(null);

        Employee newEmployee = new Employee(
                employeeRequest.getEmployeeId(),
                employeeRequest.getName(),
                employeeRequest.getEmail(),
                employeeRequest.getDepartment(),
                emp.getSalary(),
                emp.getNationalId(),
                emp.getBankAccountNumber(),
                emp.getPerformanceRating()
        );
        repo.save(newEmployee);
    }

}