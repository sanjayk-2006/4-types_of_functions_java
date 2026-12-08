
//no parameter with return

import java.io.*;

class function{
	public String num(){

		int a=10;

		if(a%2!=0){
			return("This is odd number");
		}
		else{
			return("This is Even Number");
		}

	}
}

class oddeven1{
	public static void main(String []args){
		function s1=new function();
		String result=s1.num();
		System.out.println(result);
	}
}

