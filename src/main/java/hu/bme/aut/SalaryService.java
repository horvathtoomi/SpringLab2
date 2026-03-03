package hu.bme.aut;

import hu.bme.aut.employee.Employee;
import hu.bme.aut.employee.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaryService {

    private EmployeeService employeeService;

    @Autowired
    public void setEmployeeService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void setNewSalary(Employee employee) {
        int payRaise = employeeService.getPayRaisePercent(employee);
        employee.setSalary(employee.getSalary() * (100+payRaise)/100);
    }
}
