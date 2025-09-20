package programs;

import java.util.Scanner;

public class Practice {

	public static void main(String[] args) {
		
		int num=153;
        int t1=num;
        int length=0;
        
        while(t1!=0){
            t1=t1/10;
            length++;
        }
        
        int t2=num;
        int rem;
        int arm=0;;
        
        while(t2!=0){
            rem=t2%10;
            int mul=1;
            for(int i=0;i<=length;i++){
                mul=mul*rem;
            }
            arm=arm+mul;
            t2=t2/10;
        }
        
        if(arm==num){
            System.out.println("Number is armtrong");
        }else{
           System.out.println("Number is not armtrong"); 
        }

	}

}
