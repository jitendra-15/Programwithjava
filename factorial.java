import java.util.*;
class Factorial{
    public static void main(String Args[]){
        int i=1, fact=1, num;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number to find Factorial:");
        num = s.nextInt();
        for(i=1;i<=num;i++)
            fact = fact * i;
        System.out.println("Factorial = "+ fact);
    }
}


