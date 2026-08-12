package Arrays.basics;
import java.util.Scanner;

public class REmoveDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int i=0,j=0;
        while(i<n){
            if(arr[i]!=arr[j]){
                j++;
                arr[j]=arr[i];
            }
            i++;
        }
        for (int k = 0; k <= j; k++) {
            System.out.print(arr[k] + " ");
        }
        sc.close();
    }
 
    
}
