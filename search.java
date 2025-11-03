import java.util.Arrays;

public class search{
    public static void main(String[] wow){
        int[] list = {3, 6, 7, 9, 11, 13, 29, 46, 50, 58};
        int num = 30;

        int val = binarySearch(list, num, 0);
        if (val == -1){
            System.out.println("Value not found");
        } else {
            System.out.println("Value " + num + " found at index " + val);
        }
    }

    static int binarySearch(int[] list, int target, int index){
        int low = 0;
        int high = list.length - 1;
        int mid;
        int result = 0;
        
        // Find Midpoint
        if (list.length % 2 == 0){
            mid = list.length - (list.length / 2) - 1;
        } else if (list.length == 1){
            mid = 0;
        } else {
            mid = list.length - ((list.length + 1) / 2);
        }

        for (int i=0; i < list.length; i++){
            if (list.length <= 1){
                System.out.println("{" + list[i] + "}");
            } else if (i == 0){
                System.out.print("{" + list[i] + ", ");
            } else if (i != list.length - 1){
                System.out.print(list[i] + ", ");
            } else {
                System.out.println(list[i] + "}");
            }
        }

        System.out.println("Low: " + list[low] + "\tMid: " + list[mid] + "\tHigh: " + list[high]);

        index += mid;

        // Base Case
        if (list[mid] == target){
            return index;
        } else if (mid == 0 && list.length == 0){
            return -1;
        }

        if (list[mid] > target){
            System.out.println(target + " < " + list[mid]);
            System.out.println("Slicing from " + list[low] + " to " + list[mid-1]);
            result = binarySearch(Arrays.copyOfRange(list, low, mid), target, index);
        } else if (list[mid] < target){
            System.out.println(target + " > " + list[mid]);
            System.out.println("Slicing from " + list[mid+1] + " to " + list[high]);
            result = binarySearch(Arrays.copyOfRange(list, mid + 1, high + 1), target, index);
        }

        if (result == -1){
            return result;
        } else {
            return index;
        }
    }
}