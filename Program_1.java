import java.util.Scanner;
class Program_1{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a Radius:");
        int r = s.nextInt();
        System.out.println("Circumference = "+ 2*3.14*r);
        System.out.println("Area = "+ 3.14*r*r);
    }
}