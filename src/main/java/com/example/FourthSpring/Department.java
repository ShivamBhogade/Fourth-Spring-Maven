package com.example.FourthSpring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Department {

    int did;
    String dname;
    String location;

    public Department(@Value("${dep.did}")int did,@Value("${dep.name}") String dname,@Value("${dep.location}") String location) {
        super();
        this.did = did;
        this.dname = dname;
        this.location = location;
    }

    @Override
    public String toString() {
        return "Department [did=" + did + ", dname=" + dname + ", location=" + location + "]";
    }




}
