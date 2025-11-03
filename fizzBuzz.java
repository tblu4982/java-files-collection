public class fizzBuzz{
    public static void main(String[] wazoo){
        for(int n = 1; n < 100; n++){
            if (n % 3 == 0){
                if (n % 5 == 0){
                    System.out.println("FizzBuzz!");
                } else {
                    System.out.println("Fizz!");
                }
            } else if (n % 5 == 0){
                System.out.println("Buzz!");
            }
        }
        FizzBuzz(1);
    }

    static void FizzBuzz(int n){
        if (n < 100){
            System.out.println(n);
            if (n % 3 == 0){
                if (n % 5 == 0){
                    System.out.println("FizzBuzz!");
                } else {
                    System.out.println("Fizz!");
                }
            } else {
                System.out.println("Buzz!");
            }
            FizzBuzz(++n);
        }
    }
}