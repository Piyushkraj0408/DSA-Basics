import java.util.Arrays;

public class Merge {
    public static void main(String[] args) {
        int[] arr = {2,5,6,9,7,2,1};
        int n = arr.length;
        mergesort(arr,n-1,0);
        System.out.println(Arrays.toString(arr));
    }
    static void mergesort(int[] arr,int high,int low){
        if(high>low){
            int mid = (high+low)/2;
            mergesort(arr, mid, low);
            mergesort(arr, high, mid+1);
            merge(arr,mid,low,high);
        }
    }
    static void merge(int[] arr,int mid,int low,int high){
        int[] temp = new int[arr.length];
        int i=low;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=high){
            if(arr[i]>arr[j]){
                temp[k++] = arr[j];
                j++;
            }else{
                temp[k++] = arr[i];
                i++;
            }
        }

        while(i<=mid){
            temp[k++] = arr[i];
            i++;
        }
        while(j<=high){
            temp[k++] = arr[j];
            j++;
        }
        k = 0;

for (int p = low; p <= high; p++) {
    arr[p] = temp[k++];
}
    }
}
