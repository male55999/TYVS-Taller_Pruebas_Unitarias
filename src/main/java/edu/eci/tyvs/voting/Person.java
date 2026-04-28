package edu.eci.tyvs.voting;

public class Person {

    private String name;
    private int age;
    private String id;
    private String gender;
    private boolean alive;

    public Person(String name, int age, String id, String gender, boolean alive) {
        this.name = name;
        this.age = age;
        this.id = id;
        this.gender = gender;
        this.alive = alive;
    }

    public int getAge() {
        return age;
    }

    public boolean isAlive() {
        return alive;
    }

    public String getId() {
        return id;
    }
}
