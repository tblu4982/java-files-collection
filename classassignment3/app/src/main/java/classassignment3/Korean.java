package classassignment3;

class Korean extends Person{
    @Override
    void describe(){
        System.out.print("My name is " + this.firstName 
        + " " + this.lastName + ", and I am from Korea");
    }
}