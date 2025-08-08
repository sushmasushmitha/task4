import java.util.*;
import java.io.*;


public class BuzzNumber {
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      System.out.println("enter the number");
      int num = sc.nextInt();
      int rem = num%10;
      if(rem == 7 || num%7==0){
          System.out.println("yes the given buzz number");
      }
      else{
        System.out.println("no the given not buzz number");
      }
      sc.close();
    }
}
