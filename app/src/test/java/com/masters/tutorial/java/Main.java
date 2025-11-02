package com.masters.tutorial.java;

import org.junit.Test;

import kotlin.jvm.internal.Ref;

public class Main {

    @Test
    public void main(){
        //variables
        //if-else
        //switch
        //loops
        //classes

//        int age = 15;// integer
//        boolean isEligible = false;
//        float age_in_float = 15.6f;
//        double money = 100.00;
//        String name = "Priyanshu Rauth";
//        char grade = 'A';
//
//        if(age >= 18){
//            System.out.println("Eligible to vote");
//        }
//        else{
//            System.out.println("Not eligible");
//        }
//
//        switch(age){
//            case 18:
//                System.out.println("Eligible to vote");
//                break;
//            default:
//                System.out.println("Not eligible");
//                break;
//        }
//
//        //loop
//        // for while do while
//        for(int i = 0; i < 10; i++){
//            System.out.println(i);
//        }
//
//        int j = 0;
//        while(j < 10){
//            System.out.println(j);
//            j++;
//
//        }
//
//
//        int k = 0;
//        do {
//            System.out.println(j);
//            k++;
//        }while(k < 10);

        //Car Object
        Car c = new Car("Toyota",202,14100123);
        System.out.println(c.getName());
        c.setName("Tata");
        System.out.println(c.getName());

    }
}
