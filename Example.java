public class Example {
    public static void main (String[] args){
        System.out.println(fib(5));
        System.out.println(foo(7));
    }

    // [1, 1, 2, 3, 5, 8, 13, 21, 34, 55]
    static int fib(int num){
        if(num > 1){
            return fib(num - 1) + fib(num - 2);
        } else if (num == 1){
            return 1;
        } else {
            return 0;
        }
    }

    //[1, 3, 6, 10, 15, 21...]
    static int foo(int num){
        int sum = 0;
        if (num >= 1){
            sum = sum + num;
            sum = sum + foo(num - 1);
        } else {
            return num;
        }
        return sum;
    }
 }