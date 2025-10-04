import java.util.Scanner;

public class evenodd {

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("enter the number");
      double num = var1.nextDouble();
      if(num % 2 == 0) {
        System.out.println("even");
      }
        else
            System.out.println("odd");
        
      }

    
}
