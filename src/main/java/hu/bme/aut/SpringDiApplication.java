package hu.bme.aut;

import hu.bme.aut.employee.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

@SpringBootApplication
public class SpringDiApplication implements CommandLineRunner {

    @Autowired
    private SalaryService salaryService;

    static void main(String[] args){
        SpringApplication.run(SpringDiApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Employee employee = new Employee(1L, "Kovács Péter", "Junior fejlesztő", 500_000, LocalDateTime.of(2005, 5, 1, 8, 0, 0));
        System.out.println("Fizetés emelés előtt: " + employee);
        salaryService.setNewSalary(employee);
        System.out.println("Fizetés emelés után" + employee);
    }
}