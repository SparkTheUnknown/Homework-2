/*  
Name: Humberto Tlatelpa

Programming Language: Java

IDE: Visual Studio Code

Bubble Sort Big O questions:
1. The worst case scenerio would be (n^2)
2. The reason being is the nested for loops used to make it. The outer loop can run the inner for the number of entries(i), 
and the inner loop compares whatever index it's on to the next index for n-i of comparisons, finishing the inner loop result in one 
pass through the array. If the array is sorted, then the inner loop runs once, but if unsorted, the worst case is that the outer loop 
runs for number of entries(i) and the inner loop passes through the array once, so for every run of the outer loop leads to one pass. 
Muliplying the total entries n by the number of passes n-i simplifies to n^2.
3. The total approximately 499500 comparisons. This can be found using the formula for adding consecutive numbers, being (n(n-1))/2. 
The difference between O(n^2) and my result is that the Big O only keeps the fastest-growing term, leaving out anything other operations involved.
4. The big O for merge sort is O(n log n).
5. Merge Sort generally performs better when the amount of data becomes larger due to it's smaller big O. Say if there was 1000 elements needed to 
be sorted through. If bubble sort is used, roughly 500000 operations are used, whereas merge sort roughly uses 10000 operations.
6. Bubble Sort = O(n^2) ; Merge Sort = O(n log n)
7. O(n)
8. O(log n)
9. Binary search requires sorted data because it starts with checking whether the middle index of the array is larger, smaller, or equal to the 
key. If larger, then the middle index and right side of it get excluded in the next recursion of the function. If smaller, then the middle index 
and left side get excluded. If unsorted, the key has little chance of being found. If middle index is smaller than the key, but the value being 
searched is on the left side instead of right, then it will never be found.
10. Linear search would be more appropiate for the job since it will go through the entire array, leaving no value unchecked.
11. A binary search should be used as it'll be more efficient, with it's Big O of (log n) compared to binary search's Big O of (n).

Part 12
Bubble Sort  | Sorting  | (n^2)
Merge Sort   | Sorting  | (n log n)
Linear Search| Searching| (n)
Binary Search| Searching| (log n)


*/

public class hw_2 {
    public static void main(String[] args) {
        int[] arrInt = {91, 12, 16, 41, 83, 23, 38, 63, 2, 9, 44, 57, 35, 77};
        int[] arrInt2 = {91, 12, 16, 41, 83, 23, 38, 63, 2, 9, 44, 57, 35, 77};

        System.out.println("Original Array:\n");
        for ( int i = 0 ; i < arrInt.length ; ++i) {
            System.out.print(arrInt[i]);
            if (i < arrInt.length-1) {
                System.out.print(" ");
            }
            else {
                System.out.println();
            }
        }

        bubbleSort(arrInt);

        System.out.println("Bubble Sort Result:");
        for ( int i = 0 ; i < arrInt.length ; ++i) {
            System.out.print(arrInt[i]);
            if (i < arrInt.length-1) {
                System.err.print(" ");
            }
            else {
                System.out.println();
            }
        }

        mergeSort(arrInt2);

        System.out.println("Merge Sort Result:");
        for ( int i = 0 ; i < arrInt.length ; ++i) {
            System.out.print(arrInt[i]);
            if (i < arrInt.length-1) {
                System.err.print(" ");
            }
            else {
                System.out.println();
            }
        }

        System.out.println("Linear Search");
        int[] targets = {41, 35, 1000};
        for (int target : targets) {
            int index = linearSearch(arrInt, target);
            System.out.println("Target: " + target);
            if (index >= 0) {
                System.out.println("Found in index " + index);
            } else {
                System.out.println("Target not found");
            }
        }

        int[] targets1 = {9, 77, 4020};
        System.out.println("Binary Search");
        for (int target : targets1) {
            int index = binarySearch(arrInt, target);
            System.out.println("Target: " + target);
            if (index >= 0) {
                System.out.println("Found in index " + index);
            } else {
                System.out.println("Target not found");
            }
        }


    }
    //Bubble Sort
    private static void bubbleSort(int[] arr) {
        int n = arr.length - 1;
        boolean swapped;

        for (int i = 0 ; i < n ; i++ ) {
            swapped = false;

            for (int j = 0 ; j < n - i ; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped){
                break;
            }
        }
        
    }
    //Merge Sort
    private static void mergeSort(int[] arr) {
        int length = arr.length;
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        int mid = length / 2;

        int[] leftArr = new int[mid];
        int[] rightArr = new int[length - mid];

        int i = 0;
        int j = 0;

        for (; i < length ; i++) {
            if (i < mid) {
                leftArr[i] = arr[i];
            }
            else {
                rightArr[j] = arr[i];
                j++;

        }
        }

        mergeSort(leftArr);
        mergeSort(rightArr);
        merge(leftArr, rightArr, arr);
    }

    private static void merge(int[] leftArr, int[] rightArr, int[] arr) {
        int leftSize = arr.length / 2;
        int rightSize = arr.length - leftSize;
        int i = 0, j = 0, k = 0;

        while (j < leftSize && k < rightSize) {
            if (leftArr[j] < rightArr[k]) {
                arr[i] = leftArr[j];
                i++;
                j++;
            }
            else {
                arr[i] = rightArr[k];
                i++;
                k++;
            }
        }
        while (j < leftSize) {
            arr[i] = leftArr[j];
            i++;
            j++;
        }
        while (k < rightSize) {
            arr[i] = rightArr[k];
            i++;
            k++;
        }

    }
    //Linear Search
    private static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }
    //Binary Search
    private static int binarySearch(int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
