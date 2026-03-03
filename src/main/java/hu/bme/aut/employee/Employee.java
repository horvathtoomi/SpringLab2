package hu.bme.aut.employee;

import java.time.LocalDateTime;

public class Employee {
    private long id;
    private String name;
    private String job;
    private int salary;
    private LocalDateTime workstart;

    public Employee(long id, String name, String job, int salary, LocalDateTime workstart) {
        this.id = id;
        this.workstart = workstart;
        this.salary = salary;
        this.job = job;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", job='" + job + '\'' +
                ", salary=" + salary +
                ", workstart=" + workstart +
                '}';
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDateTime getWorkstart() {
        return workstart;
    }

    public void setWorkstart(LocalDateTime workstart) {
        this.workstart = workstart;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
