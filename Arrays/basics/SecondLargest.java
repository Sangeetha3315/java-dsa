package Arrays.basics;
import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n < 2){
            System.out.println("Array must have at least two elements.");
            sc.close();
            return;
        }   
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int min = arr[0];
        for(int num : arr){
            if(num < min){
                min = num;
            }
        }
        int largest = min;
        int secondLargest = min;
        boolean foundSecondLargest = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                foundSecondLargest = true;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
                foundSecondLargest = true;
            }
        }

        if (!foundSecondLargest ) {
            System.out.println("There is no second largest element.");
        } else {
            System.out.println("Second largest element: " + secondLargest);
        }
        sc.close();
    }
}

