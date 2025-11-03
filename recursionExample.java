public class recursionExample {
    static int recursion (int i){
        int sum = 0;
        // Base Case: i >= 20
        if (i < 20){
            sum += i;
            System.out.println("Recursion (" + i + ")");
            // Expression: sum = recursion(0) + recursion(1) + ... + recursion(20)
            // Decomposition: i++;
            sum += recursion(++i);
        }
        // Output example: Recursion(19) sum: 19, Recursion(18) sum: 37, etc...
        System.out.println("Recursion (" + i + ")\tsum: " + sum);
        return sum;
    }

    static int recursion2(int[] arr, int i){
        int sum = 0;
        // Base Case
        if (i < arr.length){
            // Expression
            sum += arr[i];
            // Decomposition
            sum += recursion2(arr, ++i);
        }
        return sum;
    }
    public static void main(String[] wop){
        int sum = 0;
        // Base case: i >= 20
        // Expression: 0 + 1 + 2 + 3 + ... + 19
        // Decomposition: i++
        System.out.println("-------FOR LOOP---------");
        for (int i = 0; i < 20; i++){ // Base case + Decomposition
            sum += i; // Expression
            System.out.println(i);
        }
        System.out.println(sum);
        System.out.println("---------RECURSION---------");
        sum = recursion(0);
        System.out.println(sum);

        // Base Case: i >= arr.length
        // Expression: 5 + 11 + 19 + 24 + 33 + 66
        // Decomposition: i++
        int[] arr = {5, 11, 19, 24, 33, 66};
        sum = 0;
        for (int i = 0; i < arr.length; i++){
            sum += arr[i];
        }
        System.out.println(sum);
        sum = recursion2(arr, 0);
        System.out.println(sum);
    }
}