package com.pluralsight;

// Person class that can be compared to other Person objects
public class Person implements Comparable<Person> {

    // ====== FIELDS ======
    private String firstName;
    private String lastName;
    private int age;

    // ====== CONSTRUCTOR ======
    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    // ====== GETTERS ======
    public String getFirstName() { return firstName; } // get first
    public String getLastName()  { return lastName; }  // get last
    public int getAge()          { return age; }       // get age

    // ====== compareTo ======
    @Override
    public int compareTo(Person other) {
        // Compare by last name first
        int lastCompare = this.lastName.compareToIgnoreCase(other.lastName);
        if (lastCompare != 0)
            return lastCompare; // if different, use this order

        // If last names are same, compare by first name
        int firstCompare = this.firstName.compareToIgnoreCase(other.firstName);
        if (firstCompare != 0)
            return firstCompare;

        // If both names are same, compare by age
        return Integer.compare(this.age, other.age);
    }

    // ====== toString ======
    @Override
    public String toString() {
        return String.format("%s %s, Age %d", firstName, lastName, age);
    }
}
