package classassignment3;

class American extends Person{
    private String state;

    @Override
    void describe(){
        System.out.print("My name is " + this.firstName 
        + " " + this.lastName + ", I am an American, and I am from " + this.state + "!");
    }

    String getState(){
        return this.state;
    }

    void setState(String state){
        this.state = state;
    }
}