import java.util.Random;
import java.util.Arrays;
import java.util.Scanner;

// Createde Random Array
// Bubble Sort the Array 
//

public class RecursiveBinarySearch {
    public static void main (String [] DOO){
        
         // create array size 10
        int [] array = new int [10];

        //Calls Random Array
        RandomArray(array);
        
        // Calls Sorted Array Recursively
        BubbleSort(array);
        
        //Prionts the sorted Array
        System.out.println("\nAfter Sorting:");
        for (int num : array) {
            System.out.print("[ "+ num + " ]");
        }

        // Input from USER
        Scanner input = new Scanner(System.in);
        
        System.out.print("\n\nPlease Enter A Target To Search: ");

        int target = input.nextInt();

        System.out.println(BinarySearch(array, target, 0, array.length-1));


        // ANSWER (7)
        int [] array2 = {3, 9, 14, 20, 20, 31};
        System.out.println(BinarySearch2(array2, 20, 0, array.length-1));



    }


    public static int [] RandomArray(int [] array){
    // Create the Array and fill it with random numbers (PRINT ARRAY)
    //----------------------------------------------------------
    
    Random random = new Random();
   
    int i = 0;

    System.out.println("Unsorted Array:");
    // goes through the index of the array size 10 and add randome numbers
    while (i < 10){
        array[i] = random.nextInt(100);
        System.out.print("[ "+ array[i] + " ]");
        i += 1 ;

    }
    return array;
     
    }



    // Bubble Sort the Array Method
    public static void BubbleSort(int [] array){

       int temp;  // The empty box for temporary number
        
       boolean Swap = true;

        while (Swap){ // Swap is if number swap : Switches to false which breaks loop
                     // but if the if statement within the for loop to go trought the array if true then it swithes back true 
                     // and continues

            Swap = false;
            
            for(int x =0; x < array.length-1; x++){

                if(array[x] > array[x+1]){
                    Swap = true;
                    temp = array[x];
                    array[x] = array[x+1];
                    array[x+1] = temp;
                }
                }
          
        }
         
    }
    
    
    public static int BinarySearch (int [] array, int target, int low, int high){
            if(low > high){
            System.out.print("\nTarget Not Found ");
            return -1; // if target not located
        }

        int middlePosition = ((low + high) / 2); // middle of array index;

        int middleNumber = array[middlePosition]; // middle of array number value;
        

        if(target == middleNumber){
            System.out.print("The Value " + target + " Is Present In The Array And The Location Is : " );
            return middlePosition;
        }
        else if (target < middleNumber){
            //move middle index to the left
            return BinarySearch(array, target, low, high = middlePosition-1);
        }
        else{
            // move middle index to the right
             return BinarySearch(array, target, low = middlePosition +1, high);
        }
    }

    // For Binar Searcg 2 Question 7

    public static int BinarySearch2 (int [] array2, int target, int low, int high){
            if(low > high){
            System.out.print("\nTarget Not Found ");
            return -1; // if target not located
        }

        int middlePosition = ((low + high) / 2); // middle of array index;

        int middleNumber = array2[middlePosition]; // middle of array number value;
        

        if(target == middleNumber){
            System.out.println("\nAnswer (7)");
            System.out.print("\nThe Value " + target + " Is Present In The Array And The Location Is : " );
            return middlePosition;
        }
        else if (target < middleNumber){
            //move middle index to the left
            return BinarySearch(array2, target, low, middlePosition-1);
        }
        else{
            // move middle index to the right
             return BinarySearch(array2, target, middlePosition +1, high);
        }
    }
                   
    
}
    


    
