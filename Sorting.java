public class Sorting {

    // Bubble Sort
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        System.out.println("Bubble Sort: ");
        for (int i = 0; i < n - 1; i++) {
            System.out.println("\nPass " + (i + 1) + ":");
            for (int j = 0; j < n - 1 - i; j++) {
                // Print array
                printArray(arr);
                printArrows(j, j + 1, arr.length);
                System.out.print("Comparing " + arr[j] + " & " + arr[j + 1]);
                if (arr[j] > arr[j + 1]) {
                    System.out.println("  (swap)");
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                } else {
                    System.out.println("  (no swap)");
                }
            }
        }
        System.out.println();
    }

    // Selection Sort
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        System.out.println("Selection Sort: ");
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            System.out.println("\nPass " + (i + 1) + ":");
            for (int j = i + 1; j < n; j++) {
                printArray(arr);
                printArrows(minIndex, j, arr.length);
                System.out.print("Comparing " + arr[minIndex] + " & " + arr[j]);
                if (arr[j] < arr[minIndex]) {
                    System.out.println("  (new min)");
                    minIndex = j;
                } else {
                    System.out.println("  (no change)");
                }
            }
            // Swap the found minimum with the first element
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;

            if (arr[i] != arr[minIndex]){
                System.out.println("Swapped " + arr[i] + " with " + arr[minIndex]);
            }
            System.out.print("After Pass " + (i + 1) + ": ");
            printArray(arr);
        }
        System.out.println();
    }

    // Helper: print array in one line
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + "\t");
        }
        System.out.println();
    }

    // Helper: print arrows under the compared elements
    public static void printArrows(int index1, int index2, int length) {
        for (int i = 0; i < length; i++) {
            if (i == index1 || i == index2) {
                System.out.print("^\t");
            } else {
                System.out.print("\t");
            }
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        int[] numbers1 = {64, 25, 12, 22, 11, 32, 9, 41, 50, 18};
        int[] numbers2 = {64, 25, 12, 22, 11, 32, 9, 41, 50, 18};

        bubbleSort(numbers1);
        selectionSort(numbers2);
    }
}
