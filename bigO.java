import java.util.Scanner;

public class bigO {
    public static void main(String[] milk){
        Scanner ns = new Scanner(System.in);
        // O(1) -> Array Index Access
        int[] arr = {1, 2, 3, 4, 5};
        int val = ns.nextInt();
        System.out.println(arr[val]);
        // O(n) -> Looping through Array
        for (int i=0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
        // O(n^2) -> Looping through array twice
        for (int i=0; i < arr.length; i++){
            for (int j=0; j < arr.length; j++){
                System.out.println(arr[i] * arr[j]);
            }
        }
        // O(log n) -> Binary Search Algorithm
        // arr of size 128
        // identify three points: start index, midpoint, end index
        // compare target value to midpoint
        // if target is greater than midpoint, discard all values lesser than midpoint
        // or if target is less than midpoint, discard all values greater than midpoint
        // pass smaller array to recursive call
        // if we run out of elements in array, value doesn't exist
        // if value exists in array, return index
        // at each step, we halve the number of values to search through
        // 128 -> 64 -> 32 -> 16 -> 8 -> 4 -> 2 -> 1
        // O(n log n) -> Merge Sort Algorithm
        // take an array and break it down into two smaller arrays
        // pass both arrays to smaller recursive function call
        // once array is broken down to its simplest parts, compare values recursively
        // whichever value is smaller, set that one to first index, repeat sequentially
        // {4, 9, 11, 32, 21, 7, 3, 1, 14, 93, 66, 18, 5, 12, 20, 41}
        // {{4, 9, 11, 32, 21, 7, 3, 1}, {14, 93, 66, 18, 5, 12, 20, 41}}
        // ...
        // {{4}, {9}}, {11}...
        // {4, 9}, {11, 32}, {7, 21}, {1, 3}, {14, 93}, {18, 66}, {5, 12}, {20, 41}
        // {4, 9, 11, 32}, {1, 3, 7, 21}, {14, 18, 66, 93}, {5, 12, 20, 41}
        // {1, 3, 4, 7, 9, 11, 21, 32}, {5, 12, 14, 18, 20, 41, 66, 93}
        // {1, 3, 4, 5, 7, 9, 11, 12, 14, 18, 20, 21, 32, 41, 66, 93}
    }
}