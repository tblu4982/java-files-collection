package classassignment3;

class Person{
    String firstName;
    String lastName;

    // default constructor
    Person(){}

    // overloaded constructor
    Person(String first, String last){
        this.firstName = first;
        this.lastName = last;
    }

    String getFirstName(){
        return this.firstName;
    }

    String getLastName(){
        return this.lastName;
    }

    void setFirstName(String name){
        this.firstName = name;
    }

    void setLastName(String name){
        this.lastName = name;
    }

    void describe(){
        System.out.print("My name is " + this.firstName 
        + " " + this.lastName + ", and I am a Person!");
    }
}