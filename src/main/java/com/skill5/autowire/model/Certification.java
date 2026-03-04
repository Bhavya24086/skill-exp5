package com.skill5.autowire.model;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 1;
    private String name = "Java Spring Course";
    private String dateOfCompletion = "2026";

    public String toString(){
        return id+" "+name+" "+dateOfCompletion;
    }
}