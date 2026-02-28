package leetcode;
import java.util.*;


//intresting number


public class Leetsolver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int x=sc.nextInt(); //451
		int y=sc.nextInt();  //460
		int count=0;
		
		 
		ArrayList<Integer> sums=new ArrayList<>();
		ArrayList<Integer> product=new ArrayList<>();
		while(x<y+1) {
			int sum=0;
			int pro=1;
			int num=x;
			while (num > 0) {
		        int digit = num % 10;
		        sum += digit;
		        pro *= digit;
		        num /= 10;
		    }

		    sums.add(sum);
		    product.add(pro);
		    x++;
		}
		
		for(int i=0;i<sums.size();i++) {
			int p=product.get(i);
			int r=sums.get(i);
			if (p%r==0) { 
                count++;
            }
		}
		System.out.println(count);

	}

}
