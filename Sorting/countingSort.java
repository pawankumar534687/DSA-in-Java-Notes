/* Definition: counting sort first count fequancy then the sort accoding frequancy

Complexity:
k = maximum element value
time : O(n + k)

space : O(k)
 */

public class countingSort {

    public static void counting(int arr[]) {
        int largest = Integer.MIN_VALUE;            // inselize with min value
        for (int i = 0; i < arr.length; i++) {      // loop runs n times becose we finding largest number
            largest = Math.max(largest, arr[i]);    // we compare with largest varible with array nuber for finding max value
                                                    
        };
        int count[] = new int[largest + 1];        // array size allways largest + 1 hoga that's a rule
        for (int i = 0; i < arr.length; i++) {     // this count frecvany that's why he runs n times
            count[arr[i]]++;                       // count array element frecuancy
        };
        int j = 0;
        for (int i = 0; i < count.length; i++) {    // count.length becose count have acturl length of the array
            while (count[i] > 0) {
                arr[j] = i;                         // element value dal rahe original array me
                j++;                                // next position
                count[i]--;                         // frequency reduce karo

            }
            ;
        }
        ;
    };

    public static void main(String[] args) {
        int arr[] = { 2, 3, 5, 6, 2, 4, 3, 5 };
        counting(arr);
        for (int i : arr) {
            System.out.print(i + " ");
        };
    };
};



