import java.util.*;
//import java.io.*;
public class Finding {
    public static void main(String[] args){
        boolean found=false;
          Scanner sc = new Scanner(System.in);
          System.out.println("enter the string:");
          String str = sc.nextLine();
          System.out.println("enter the character:");
          char ch = sc.next().charAt(0);
        sc.close();
          for(int i=0;i<str.length();i++){
                if(str.charAt(i)==ch){
                    found = true;
                    break;
                }
          }
          if(found)
             System.out.println("yes the character is present");
          else
            System.out.println("no the character is not present");

    }
  
}
