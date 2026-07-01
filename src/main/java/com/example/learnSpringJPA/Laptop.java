package com.example.learnSpringJPA;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Laptop
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String lapName;

    @OneToOne(mappedBy = "laptop")
    @JsonBackReference
    private Employee employee;

    public Laptop() {
    }

    public Laptop(int id, String lapName, Employee employee) {
        this.id = id;
        this.lapName = lapName;
        this.employee = employee;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLapName() {
        return lapName;
    }

    public void setLapName(String lapName) {
        this.lapName = lapName;
    }

    public Employee getEmployee()
    {
        return employee;
    }

    public void setEmployee(Employee employee)
    {
        this.employee = employee;
    }
}
