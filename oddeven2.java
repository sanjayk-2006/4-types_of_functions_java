

//with parameter and no return

import java.io.*;

class function{
	public void add(int n){
		
		if(n%2==0){
			System.out.println("This is odd number");
		}
		else{
			System.out.println("This is Even Number");
		}
	}
}

class oddeven2{
	public static void main(String []args){
		function s1=new function();
		s1.add(11);
		

	}
}

