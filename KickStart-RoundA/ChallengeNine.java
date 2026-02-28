package leetcode;
import java.util.*;

public class ChallengeNine {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String digit=sc.next();   
        int sum = 0;

        ArrayList<Integer> store = new ArrayList<>();

        
        for(int i = 0; i < digit.length(); i++){
            int num = digit.charAt(i) - '0';
            store.add(num);
            sum += num;
        }

        
        int addDigit = (9 - (sum % 9)) % 9;

        int pos = store.size();  

     
        for(int i = 0; i < store.size(); i++){
        	if(addDigit < store.get(i)){
        		pos = i;
                break;
            }
        }

     
        store.add(pos, addDigit);

     
        StringBuilder result = new StringBuilder();
        for(int num : store){
        	result.append(num);
        }

        System.out.println(result.toString());
    }
}