package com.skill5.autowire.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 101;
    private String name = "Lakshmi";
    private String gender = "Female";

    @Autowired
    private Certification certification;

    public void show(){
        System.out.println(id+" "+name+" "+gender);
        System.out.println(certification);
    }
}