
package com.mycompany.yochyan;

import java.util.HashSet;

public class Yochyan {

    public static void main(String[] args) {
        HashSet<String> ProgrammingLanguage =new HashSet();
        ProgrammingLanguage.add("Java");
        ProgrammingLanguage.add("Python");
        ProgrammingLanguage.add("C++");
        ProgrammingLanguage.add("Javascript");
        
        ProgrammingLanguage.add("Java");//this instruction will be ignored because hashset only allows unique values
        System.out.println("HashSet Elements: "+ProgrammingLanguage);
        if(ProgrammingLanguage.contains("Python"))
        {
            System.out.println("Python is in the set!");
        }
        else
        {
            System.out.println("Python is not in the set!");
        }
        
        ProgrammingLanguage.remove("C++");
        System.out.println("After removing c++:"+ProgrammingLanguage);
        System.out.println("\nIterating over elements :");
        for(String lang:ProgrammingLanguage)
        {
            System.out.println("-"+lang);
        }
        System.out.println("Total number of elements:"+ProgrammingLanguage.size());
        ProgrammingLanguage.clear();
        System.out.println("Is the set empty after clear() ?"+ProgrammingLanguage.isEmpty());
    }
}