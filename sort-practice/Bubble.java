import java.util.Arrays;

public class Bubble {
    public static void main(String[] args) {
        int[] arr = {2,5,6,9,7,2,1};
        int n = arr.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                if (arr[j] > arr[j + 1]) {
    int temp = arr[j];
    arr[j] = arr[j + 1];
    arr[j + 1] = temp;
}
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
