/*
Definition: Selection sort is select the smallest element and push in start 
Complexity:
Worst Case: O(n²) 

Space Complexity: O(1) (for storing temp)
*/

public class selectionSort {
    public static void selection(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) { // run n-1 times becose if n = 5 then only need 4 passes for sorting
            int smallest = i; // curr index is smellest element
            for (int j = i + 1; j < n; j++) { // loop run 4 times when n = 5
                if (arr[j] < arr[smallest]) { // check smllest
                    smallest = j; // store small element index in smallest variable
                }
                ;

            }
            ;

            // swap
            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;

        }
        ;

    };

    public static void main(String[] args) {

        int arr[] = { 4, 5, 2, 3, 1 };

        selection(arr);
        for (int i : arr) {
            System.out.print(" " + i);

        };

    };

};
