import java.util.Scanner;
class Bank{
    float bal = 0.00;
    Bank(float balance){
        this.bal = balance;
    }
    public static void main(String args[]){
        double p, r, t;
        int c;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principal Amount :");
        p = sc.nextDouble();
        System.out.print("Enter Interest rate Amount :");
        r = sc.nextDouble();
        System.out.print("Enter Time :");
        t = sc.nextDouble();
        System.out.println("Press 1: Compound Interest \nPress 2: Simple Interest");
        c = sc.nextInt();
        switch(c){
            case 1:
                double A = p *(Math.pow((1 + r / 100), t));
                double CI = A - p;
                System.out.println("Compound Interest is "+ (A - p));
                break;
            case 2:
                double si = (p * r * t)/100;
                System.out.println("Simple Interest is "+ si);    
        }
    }
}