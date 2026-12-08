//with parameter and with return

import java.io.*;

class function{
	public String add(int n){
		
		if(n%2==0){
			return("This is odd number");
		}
		else{
			return("This is Even Number");
		}
	}
}

class oddeven{
	public static void main(String []args){
		function s1=new function();
		String result=s1.add(10);
		System.out.println(result);
	}
}


