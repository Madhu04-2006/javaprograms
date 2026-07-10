import java.util.*;

public class Vowels {
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter String: ");
        String str=sc.nextLine();

        String result=str.replaceAll("[AEIOUaeiou]","");

        System.out.println(result);
    }
}