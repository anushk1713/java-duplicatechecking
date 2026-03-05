
import java.util.*;

public class Range{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int count = 0;

        // checking duplicates in all digit number ex:45554,12,34,567896,...
        for(int i=n1;i<=n2;i++){
        int num = i;
        while(num>0){
           int digit = num%10;
           num = num/10;
        if(digit == num){
            count++;
        }
        }
        }
        System.out.print(count);
    }
}