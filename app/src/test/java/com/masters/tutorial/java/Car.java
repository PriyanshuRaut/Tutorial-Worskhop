package com.masters.tutorial.java;

public class Car {

    //getter and setter
    //constructor

    String name;
    int model_id;
    int number_plate;

    public Car(String name,int model_id,int number_plate) {
        this.name = name;
        this.model_id = model_id;
        this.number_plate = number_plate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getModel_id() {
        return model_id;
    }

    public void setModel_id(int model_id) {
        this.model_id = model_id;
    }

    public int getNumber_plate() {
        return number_plate;
    }

    public void setNumber_plate(int number_plate) {
        this.number_plate = number_plate;
    }
}
