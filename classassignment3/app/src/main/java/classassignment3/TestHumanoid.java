/*
 * Write two Java programs called "Person.java", "American.java", and "Korean.java" that:

Define class hierarchies and inheritance (Person/American/Korean). Slides pp. 4–14, 36, 42–44.
Apply the substitution principle with method parameters and collections. Slides pp. 6–10.
Use access control (public/private) correctly in subclasses. Slides pp. 16, 34–35, 42–43.
Implement overloaded methods and overloaded constructors. Slides pp. 2, 46–55.
Implement overridden methods and call super. Slides pp. 56–63, 71.
Demonstrate dynamic method lookup/polymorphism. Slides pp. 64–69.
Override toString and equals from Object. Slide p. 72.
 */
package classassignment3;

public class TestHumanoid {
    public static void main(String[] args){
        // substitution method
        Person obj1 = new Korean();

        obj1.setFirstName("Jane");
        obj1.setLastName("Doe");

        // overloaded class
        Person obj2 = new Person("John", "Doe");

        American obj3 = new American();

        obj3.setFirstName("Terrence");
        obj3.setLastName("Blunt");
        obj3.setState("Virginia");

        obj1.describe();
        obj2.describe();
        obj3.describe();

        System.out.println(obj1.toString());
    }
}
