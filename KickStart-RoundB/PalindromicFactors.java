package kickstart;
import java.util.*;

public class PalindromicFactors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int digit=sc.nextInt();
		int count=0;
		
		for(int i=1;i<digit+1;i++) {
			if(digit%i==0) {
				int num =i;
				int original = num;
				int reverse = 0;

				while(num > 0){
				    int s = num % 10;
				    reverse = reverse * 10 + s;
				    num = num / 10;
				}

				if(original == reverse){
				    count++;
				}
			}
		}
		
		System.out.println(count);
		

	}

}
