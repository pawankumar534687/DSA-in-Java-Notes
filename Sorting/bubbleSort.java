/*
Logic: bubble sort comares element in a array then push big element right side after completing 1 times
outer loop 1 big element goes right last same thing continus runing



Complexity:
Worst Case: O(n²) 
Best Case: O(n) (when array is already sorted)
Space Complexity: O(1) (for storing temp)


public class bubbleSort {

    public static void bubble(int arr[]){
        int n = arr.length;
        for(int i = 0; i < n - 1; i++){  
            for(int j = 0; j < n -i- 1; j++){ 
                if(arr[j] > arr[j +1]){
                    int temp = arr[j];
                    arr[j] = arr[j +1];
                    arr[j+ 1] = temp;
                };
            };
        };
    };

    public static void main(String[] args){

       int arr[] = {9, 3, 7, 4, 6, 1, 2, 0, 5, 8};

       bubble(arr);

       for (int i : arr) {
        System.out.print(" "+ i);
       };
 
        

    };
    
};
*/