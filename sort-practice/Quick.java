import java.util.Arrays;

public class Quick {
    public static void main(String[] args) {
        int[] arr = {2,5,6,9,7,2,1};
        int n = arr.length;

        quicksort(arr,0,n-1);
        System.out.println(Arrays.toString(arr));
    }
    static void quicksort(int[] arr,int low ,int high){
        if(low<high){
            int pivotIdx = partition(arr,low,high);
            quicksort(arr, low, pivotIdx-1);
            quicksort(arr, pivotIdx+1, high);
        }
    }
    static int partition(int[] arr,int low,int high){
        int pivot = arr[low];
        int i=low;
        int j = high;

        while(i<j){

            //find great elemet
            while (i<high && arr[i]<=pivot) {
                i++;
            }
            //find min element
            while(j>=low && arr[j]>pivot){
                j--;
            }

            if(i<j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;
        return j;
    }
}
