package kickstart;
import java.util.*;
public class InfinityArea {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int R=sc.nextInt();  
		int A=sc.nextInt();  
		int B=sc.nextInt();  
		
		double sum=0;
		
		ArrayList<Integer> arr=new ArrayList<>();
		
		int leftCircle=R*A;   
		int rightCircle=(int)leftCircle/B; 
		arr.add(leftCircle);  
		arr.add(rightCircle);  
		arr.add(R);
		
		while(rightCircle!=0) {
			 
			leftCircle=rightCircle*A; 
			rightCircle=(int)leftCircle/B; 
			arr.add(leftCircle); 
			arr.add(rightCircle);   
		}
		
		for(int i=0;i<arr.size();i++) {
			double formula=3.14*arr.get(i)*arr.get(i);
			sum=sum+formula;
			
		}
		
		System.out.println(sum);

	}

}
