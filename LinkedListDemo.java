import java.util.LinkedList;

class Person {
    private int age;
    private String name;
    private String address;

    public Person (int age, String name, String address){
        this.age = age;
        this.name = name;
        this.address = address;
    }

    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return this.age;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setAddress(String address){
        this.address = address;
    }

    public String getAddress(){
        return this.address;
    }

    public void print(){
        System.out.println("Name:\t" + this.name);
        System.out.println("Age:\t" + this.age);
        System.out.println("Address:\t" + this.address);
        System.out.println("------------------------");
    }
}

public class LinkedListDemo {
    public static void main (String[] egg){
        LinkedList<Person> people = new LinkedList<Person>();

        people.add(new Person(28, "John Doe", "123 Main St"));
        people.add(new Person(31, "Mike Jones", "42 Wallaby Way"));
        people.add(new Person(50, "Walter White", "52 Negra Arroyo Ln"));

        for (Person person: people){
            if (person.getName() == "Walter White"){
                person.print();
            }
        }
    }
}