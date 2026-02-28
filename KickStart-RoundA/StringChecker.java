package leetcode;
import java.util.*;
public class StringChecker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 I=Ilovecoding
         P=IIllovecoding
         o/p=2
		 
		 I=KickstartIsFun
         P=kkickstartiisfun
         o/p Impossible
		 */
		Scanner sc=new Scanner(System.in);
		String I=sc.nextLine();
		String P=sc.nextLine();
		int count=0;
		
		
		char[] s=I.toCharArray();
		char[] p=P.toCharArray();
		
		HashMap<Character,Integer> real=new HashMap<>();
		HashMap<Character,Integer> typed=new HashMap<>();
		
		for(int i=0;i<s.length;i++) {
			if(real.containsKey(s[i])==true) {
				int temp=real.get(s[i]);
				real.put(s[i],temp+1);
			}else {
				real.put(s[i],1);
			}
		}
		
		for(int j=0;j<p.length;j++) {
			if(typed.containsKey(p[j])==true) {
				int t=typed.get(p[j]);
				typed.put(p[j],t+1);
			}else {
				typed.put(p[j],1);
			}
		}
		
		
		boolean impossible = false;

		for (char ch : typed.keySet()) {
		    if (!real.containsKey(ch)) {
		        impossible = true;
		        break;
		    }

		    if (typed.get(ch) > real.get(ch)) {
		        count += typed.get(ch) - real.get(ch);
		    }
		}

		if (impossible) {
		    System.out.println("IMPOSSIBLE");
		} else {
		    System.out.println(count);
		}
		
		
		
	}

}
