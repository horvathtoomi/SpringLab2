package hu.bme.aut;

import hu.bme.aut.employee.EmployeeService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


//@ComponentScan(
//        basePackageClasses = AppConfig.class
//)
//public class AppConfig {
//    @Bean
//    public SalaryService salaryService(EmployeeService employeeService) {
//        SalaryService salaryService = new SalaryService();
//        salaryService.setEmployeeService(employeeService);
//        return salaryService;
//    }
//}
