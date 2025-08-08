import java.util.*;
public class Anagram {
    public static void main(String[] args){
          String str="listen";
          String str1 ="silents";
          char arr[] = str.toCharArray();
          char arr1[] = str1.toCharArray();
          Arrays.sort(arr);
          Arrays.sort(arr1);
          if(Arrays.equals(arr,arr1))
            System.out.println("yes the given strings are anagram");
          else
             System.out.println("no the given strings are not anagram");
    }
}
