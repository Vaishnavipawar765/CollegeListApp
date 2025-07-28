package com.example.collegelistapp;

public class College {
    String name,location;
    public College(String n, String l){
        this.name = n;
        this.location = l;

    }
    public String getName(){

        return this.name;
    }
    public String getLocation(){

        return  this.location;
    }
}
