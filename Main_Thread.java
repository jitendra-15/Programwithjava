class Thread1 extends Thread{  
    public void run(){  
        System.out.println("HELLO");  
    }  
}
class Thread2 extends Thread{  
    public void run(){  
        System.out.println("HI");  
    }  
}
class Main_Thread{
    public static void main(String args[]){  
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();
        t1.start(); 
        t2.start();  
    }  
}  