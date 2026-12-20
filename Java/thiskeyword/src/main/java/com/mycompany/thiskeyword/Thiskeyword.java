package com.mycompany.thiskeyword;

class Student{
    int rollno;
    String name;
    float fee;
    
    Student(int rollno, String name , float fee){
        this.rollno = rollno;//This points to the current calling object
        this.name = name;
        this.fee = fee;
    }
    void display(){
        System.out.println(rollno+" "+name+" "+fee);
    }
}

public class Thiskeyword {

    public static void main(String[] args) {
        Student s1 = new Student(111,"ankit",5000f);
        Student s2 = new Student(112,"summit",6000f);
        s1.display();
        s2.display();
    }
}
