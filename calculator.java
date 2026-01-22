import java.util.*;
public class calculator {
    public static void main(String[] args) {
        int operator , n1,n2;
        System.out.println("1-add\n 2-subtract\n 3-multiply\n 4-division");
        System.out.println("choose operator");
        Scanner sc = new Scanner (System.in);
        operator = sc.nextInt();
       System.out.print("enter first number:");
       n1 = Sc.nextInt();
       System.out.print("enter the number:");
       n2 = sc.nextInt();
       System.out.print("enter the number:");
       int result = 0;
        switch (operator) {
            case '+':
                result = n1 + n2;
                break;
            case '-':
                result = n1 - n2;
                break;
            case '*':
                result  = n1 * n2;
                break;
            case '/':
                result = n1 / n2;
                break;
            default:
                System.out.println("Invalid operator");
        }
        System.out.println("result is:" +result);

        sc.close();
    }
}
