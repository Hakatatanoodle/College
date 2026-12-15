

package com.mycompany.copy;

class Copy {
    String name;
    int age;
    Copy(String name,int age){
        this.name = name;
        this.age = age;
    }
    Copy(Copy c){
        name = c.name;
        age = c.age;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
    public static void main(String[] args) {
        Copy c = new Copy("Yochan ",20);
        c.display();
        Copy c1 = new Copy(c);
        c1.display();
        
    }
}
