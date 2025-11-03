public class demo{
    public static void main (String[] banana){
        class2 obj = new class2(5, "test");
        obj.setStr("new");
        System.out.println(obj.getStr());
        System.out.println(obj.var1);
    }
}

class myClass {
    public int var1;
    private String str;

    myClass(){

    }

    myClass(int num1){
        this.var1 = num1;
    }

    myClass(String str){
        this.str = str;
    }

    myClass(int num1, String str){
        this.var1 = num1;
        this.str = str;
    }

    void setStr(String str){
        this.str = str;
    }

    String getStr(){
        return this.str;
    }
}

class class2 extends myClass{
    @Override
    void setStr(String str){
        this.str = str + " (override method)";
    }
}