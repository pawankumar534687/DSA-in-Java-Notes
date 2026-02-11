/* Definition: from starting pic a element and insert in left place  

Complexity:
time : O(n²)
space : 

*/

public class insertionSort {

    public static void insertion(int arr[]){
        int n = arr.length;
        for(int i = 1; i < n; i++){   
            int curr = arr[i];      // stors curr value 
            int prev = i - 1;        // stores prev index    
            while(prev >= 0 && arr[prev] > curr){   // only runs when prev is greter then 0 or evual to and curr is lees then 
                arr[prev + 1] = arr[prev];           //  copy prev in prev + 1
                prev--;                               // same think check again and again 
            };
            arr[prev + 1] = curr;                      // inner loop stop prev = -1 that's why we need store curr in prev + 1
                                                       
        };
    };
    public static void main(String[] args){
        int arr[] = {3,2,6,7,1,5,4};
        insertion(arr);

        for (int i : arr) {
            System.out.print(" "+ i);
        }
    };
};
