import java.util.Scanner;
public class leep {
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        double num1,num2,result;
        char opration;
        System.out.println("enter frist number");
         num1 = input.nextDouble(); 
        System.out.println("enter second number");
         num2 = input.nextDouble();
        System.out.println("enter the opration");
        opration =input.next(). charAt(0);
        switch(opration) {
            case '+': 
            result = num1 + num2;
            System.out.println(num1 + "+" + num2 + "=" + result);
            break;
            case '-':
            result = num1 * num2;
            System.out.println(num1 + "-" + num2 + "=" + result);
            break;
            case '*':
            result = num1 * num2;
            System.out.println(num1 + "*" + num2 + "=" + result);
            break;
            case '/':
            result = num1 + num2;
            System.out.println(num1 + "/" + num2 + "=" + result);
            break;
            default:
            System.out.println("enter the invaid opetion");
                break;
        }
        
    }
}