public class Example2{
    public static void main (String[] args){
        secondClass obj = new secondClass();
        System.out.println(obj.getPrivate());
    }
}

// Custom class
class myClass {
    private String priv = "private";

    String getPrivate(){
        return this.priv;
    }
    void foo (){
        System.out.println("No arguments passeed");
    }

    void foo (int num){
        System.out.println("One argument passed");
    }

    void foo (int num1, int num2){
        System.out.println("Two arguments passed");
    }
}

class secondClass extends myClass{
    @Override
    void foo(){
        System.out.println("I have been overridden.");
    }
}