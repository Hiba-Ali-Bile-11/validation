package Hiba.edu.ValidationJPA.Repository;

import Hiba.edu.ValidationJPA.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EmployeeRepository
        extends JpaRepository<Employee, String> {
}