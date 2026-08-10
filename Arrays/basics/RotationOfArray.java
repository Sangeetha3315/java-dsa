package Arrays.basics;
import java.util.Scanner;

public class RotationOfArray {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the number of rotations: ");
        int d = sc.nextInt();
        rotateArray(arr, d);
        System.out.println("The rotated array is: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
            sc.close();
        }
    }

    public static void rotateArray(int[] arr, int d) {
        int n = arr.length;
        d = d % n; // In case d is greater than n
        reverse(arr, 0, d - 1);
        reverse(arr, d, n - 1);
        reverse(arr, 0, n - 1);
    }

    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    
}
