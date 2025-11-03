class GfG {

    // Merges two subarrays of arr[].
    // First subarray is arr[l..m]
    // Second subarray is arr[m+1..r]
    static void merge(int arr[], int l, int m, int r){
        
        // Find sizes of two subarrays to be merged
        int n1 = m - l + 1;
        int n2 = r - m;

        // Create temp arrays
        int L[] = new int[n1];
        int R[] = new int[n2];

        // Copy data to temp arrays
        for (int i = 0; i < n1; ++i)
            L[i] = arr[l + i];
        for (int j = 0; j < n2; ++j)
            R[j] = arr[m + 1 + j];

        System.out.print("Left Hand Side: ");
        for (int i = 0; i < n1; i++){
            if (i == n1 - 1){
                System.out.println(L[i]);
            } else {
                System.out.print(L[i] + " ");
            }
        }

        System.out.print("Right Hand Side: ");
        for (int i = 0; i < n1; i++){
            if (i == n2 - 1){
                System.out.println(R[i]);
            } else {
                System.out.print(R[i] + " ");
            }
        }

        // Merge the temp arrays

        // Initial indices of first and second subarrays
        int i = 0, j = 0;

        // Initial index of merged subarray array
        int k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            }
            else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements of L[] if any
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        // Copy remaining elements of R[] if any
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }

        System.out.print("Sorting Array, step: ");
        for (int b = 0; b < arr.length; b++){
            if (b == arr.length - 1){
                System.out.println(arr[b]);
            } else {
                System.out.print(arr[b] + " ");
            }
        }
    }

    // Main function that sorts arr[l..r] using
    // merge()
    static void mergeSort(int arr[], int l, int r){
        
        if (l < r) {

            // Find the middle point
            int m = l + (r - l) / 2;

            // Sort first and second halves
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);

            // Merge the sorted halves
            merge(arr, l, m, r);
        }
    }

    // Driver code
    public static void main(String args[]){
        
        int arr[] = {38, 27, 43, 10, 16, 88, 1, 14};

        System.out.print("Unsorted Array: ");
        for (int i = 0; i < arr.length; i++){
            if (i == arr.length - 1){
                System.out.println(arr[i]);
            } else {
                System.out.print(arr[i] + " ");
            }
        }
        
        mergeSort(arr, 0, arr.length - 1);
        
        int n = arr.length;
        for (int i = 0; i < n; ++i)
            System.out.print(arr[i] + " ");
        System.out.println();
    }
}