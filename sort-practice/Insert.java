import java.util.Arrays;

public class Insert {
    public static void main(String[] args) {
        int[] arr = {2,5,6,9,7,2,1};
        int n = arr.length;
        for(int i=1;i<n;i++){
            int key = arr[i];
            int j= i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1] = key;
        }
        System.out.println(Arrays.toString(arr));
    }
}
