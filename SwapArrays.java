import java.util.*;

public class SwapArrays {
    public static void main(String[] args){
          Scanner sc = new Scanner(System.in);
          System.out.println("enter array1 size");
          int s1 = sc.nextInt();
          System.out.println("enter the elements");
          int arr1[] = new int[s1];
          for(int i=0;i<s1;i++){
            arr1[i]=sc.nextInt();
          }
          System.out.println("enter array2 size");
          int s2 = sc.nextInt();
          System.out.println("enter the elements");
          int arr2[] = new int[s2];
          for(int i=0;i<s2;i++){
            arr2[i]=sc.nextInt();
          }
          sc.close();
           System.out.println("Before swaping:");
           System.out.println("arr1: " + Arrays.toString(arr1));
           System.out.println("arr2: " + Arrays.toString(arr2));

          for(int i=0;i<arr1.length;i++){
                int temp = arr1[i];
                arr1[i]=arr2[i];
                arr2[i]=temp;
          }
           System.out.println("\nAfter swaping:");
        System.out.println("arr1: " + Arrays.toString(arr1));
        System.out.println("arr2: " + Arrays.toString(arr2));
        System.out.println(arr1[4]);
    }
}
