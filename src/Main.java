import java.util.Arrays;
import java.util.Scanner;

 public class Main {
    // task 1
     /*here i wrote anagram method with sorting operator, if our sorted letters same it is anagram
      with toCharArray we turn into our string value to array , because it is imppossible directly sort string value

     */
    public static String checkAnagram(String first, String second){
        char[] a = first.toCharArray();
        char[] b = second.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            return "YES";
        } else {
            return "NO";
        }
    }


    //task 2
     // here i used bubble sort and sorted my array after that just find array[k-1];
     public static void particularMin(int value,int[] arr) {
         for (int i = 0; i < arr.length; i++) {
             for (int j = 0; j < arr.length - i - 1; j++) {
                 if (arr[j] > arr[j + 1]) {
                     int temp = arr[j];
                     arr[j] = arr[j + 1];
                     arr[j + 1] = temp;
                 }
             }
         }

         System.out.println(arr[value - 1]);
     }

     /*task 3
      here i used heap or heapify sort and found median value with meaning it placed in the middle position of sorted
     array
     it sorted with the condition max heap with parent must be higher than children (parent>child)
      */
     public static int median(int[] arr) {
         heapSort(arr, arr.length);
         return arr[arr.length / 2];
     }

     public static void heapSort(int[] arr, int n) {
         for (int i = n / 2 - 1; i >= 0; i--) {
             heapify(arr, n, i);
         }

         for (int i = n - 1; i > 0; i--) {

             int temp = arr[0];
             arr[0] = arr[i];
             arr[i] = temp;

             heapify(arr, i, 0);
         }
     }

     public static void heapify(int[] arr, int n, int i) {
         int largest = i;
         int left = 2 * i + 1;
         int right = 2 * i + 2;

         if (left < n && arr[left] > arr[largest]) {
             largest = left;
         }

         if (right < n && arr[right] > arr[largest]) {
             largest = right;
         }

         if (largest != i) {
             int temp = arr[i];
             arr[i] = arr[largest];
             arr[largest] = temp;

             heapify(arr, n, largest);
         }
     }



     //task 4
     public static boolean canShip(int[] weights, int days, int capacity) {
         int d = 1;
         int sum = 0;

         for (int w : weights) {
             if (sum + w > capacity) {
                 d++;
                 sum = 0;
             }
             sum += w;
         }

         return d <= days;
     }

     public static int ship(int[] weights, int days) {
         int left = 0;
         int right = 0;

         for (int w : weights) {
             left = Math.max(left, w);
             right += w;
         }

         while (left < right) {
             int mid = (left + right) / 2;

             if (canShip(weights, days, mid)) {
                 right = mid;
             } else {
                 left = mid + 1;
             }
         }

         return left;
     }


    public static void main(String[] args){
        /*task 1
        Scanner scanner = new Scanner(System.in);
        String first  = scanner.nextLine();
        String second = scanner.nextLine();
        System.out.println(checkAnagram(first,second));



         task 2
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();}
        int value = scanner.nextInt();
        particularMin(value,array);




        task 3
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(median(arr));



         */
        //task 4
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] weights = new int[n];
        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
        }
        int days = sc.nextInt();
        System.out.println(ship(weights, days));






    }
}