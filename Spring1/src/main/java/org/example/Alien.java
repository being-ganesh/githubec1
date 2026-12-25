package org.example;

public class Alien {
    public Laptop getLap() {
        return lap;
    }

    public void setLap(Laptop lap) {
        this.lap = lap;
    }

    private Laptop lap;
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        System.out.println("Setter called");
        this.age = age;
    }

    private int age;
    public void code(){
        System.out.println("Coding...");
        lap.compile();
    }

    public Alien(){
        System.out.println("Object created!!");
    }
}
