//Default construcotr
package com.mycompany.constructor;

public class Constructor {
    String name;
    int age;
    
    Constructor(){
        name = null;
        age = 0;
    }
    public static void main(String[] args) {
        Constructor d = new Constructor();
        System.out.println(d.name);
        System.out.println(d.age);
    }
}
