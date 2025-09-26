class Prime{
    public static void main(String Args[]){
        int num = 0;  
        for(num = 0;num<=100;num++){
            int i,m=0,flag=0;      
            m=num/2;      
            if(num==0||num==1)
                break;
            else{  
                for(i=2;i<=m;i++){      
                    if(num%i==0){        
                        flag=1;      
                        break;      
                    }      
                }      
                if(flag==0) 
                    System.out.println(num+" ");
            }
        }
    }
}