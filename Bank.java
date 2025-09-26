import java.util.Scanner;
class Bank{
    float bal = 0;
    public void Deposit(Scanner s){
        System.out.println("Enter Amount to Deposit :");
        float a = s.nextFloat();
        bal = bal + a;
        System.out.println("Your Balance after depositing Money = "+ bal);
    }
    public void Withdraw(Scanner s){
        System.out.println("Enter Amount to Withdraw :");
        float a = s.nextFloat();
        bal = bal - a;
        System.out.println("Your Balance after withdrawing Money = "+ bal);
    }
    public float getBalance(){
        return bal;
    }
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        Bank obj = new Bank();
        int a = 0;
        while(a == 0){
            System.out.println("Press 1: To Deposit Money \nPress 2: To Withdraw Money \n Press 3: To see Balance");
            int c = s.nextInt();
            switch(c){
                case 1: obj.Deposit(s);
                    break;
                case 2: obj.Withdraw(s);
                    break;
                case 3: System.out.println("Your Balance : "+ obj.getBalance());
                    break;
                default: System.out.println("Wrong Choice");
            }
            System.out.println("To Exit press 1 or to continue press 0.....");
            if(s.nextInt() == 1)
                break;
        }
    }
}