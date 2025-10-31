package com.example.demo.model;
import java.time.LocalDate;
public class JourTravail {
    private  static long id=0;
    private LocalDate date;
    private Employer employer;
    public JourTravail(LocalDate date,Employer employer){
        id++;
        this.id=id;
        this.date=date;
        this.employer=employer;
    }

}
