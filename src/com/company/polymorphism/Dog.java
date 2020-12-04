package com.company.polymorphism;

public class Dog extends Animal{

    public void move(){

        System.out.println("Dog can walk and run");
    }

    public static void main(String[] args) {

        Animal a=new Animal();
        a.move();

        Dog d=new Dog();
        d.move();
        d.jump();

        Cat c=new Cat();
        c.move();
        c.jump();

    }

}
