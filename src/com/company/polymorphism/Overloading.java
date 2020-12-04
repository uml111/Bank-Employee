package com.company.polymorphism;

public class Overloading {

    public int add(int a, int b) {

        int sum = a + b;
        return sum;

    }

    public int add(int a,int b,int c){

        int sum = a +b +c;
        return sum;
    }

    public String add(String a, String b) {
        String sum = a +" "+ b;
        return sum;

    }

    public static void main(String[] args) {
        Overloading o=new Overloading();
        System.out.println("2 int params: " +o.add(1,2));
        System.out.println("3 int params: "+o.add(1,2,3));
        System.out.println("2 String params: "+o.add("hello", "world"));


    }
}