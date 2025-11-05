package com.pluralsight;

import java.util.*;

// main app
public class Main {

    public static void main(String[] args) {

        // Create an ArrayList of Person objects
        List<Person> myFamily = new ArrayList<>();

        // Add people
        myFamily.add(new Person("Dana", "Wyatt", 63));
        myFamily.add(new Person("Zachary", "Westly", 31));
        myFamily.add(new Person("Elisha", "Aslan", 14));
        myFamily.add(new Person("Ian", "Auston", 16));
        myFamily.add(new Person("Zephaniah", "Hughes", 9));
        myFamily.add(new Person("Ezra", "Aiden", 17));
        myFamily.add(new Person("Ezra", "Aiden", 15)); // duplicate names (for bonus)

        // ====== Before sorting ======
        System.out.println("Before Sorting:\n----------------");
        for (Person p : myFamily) {
            System.out.println(p);
        }

        // ====== Sort the list ======
        Collections.sort(myFamily);

        // ====== After sorting ======
        System.out.println("\nAfter Sorting:\n---------------");
        for (Person p : myFamily) {
            System.out.println(p);
        }
    }
}
