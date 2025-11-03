public class counting {
    static int countingUp (int n){
        // terminating condition
        if (n > 10){
            return 0;
        }

        System.out.println("value: " + n);

        // increment/decrement
        n++;

        // recursive call
        countingUp(n);
        return 0;
    }

    public static void main(String[] args){
        int var = 0;
        countingUp(var);
    }
}