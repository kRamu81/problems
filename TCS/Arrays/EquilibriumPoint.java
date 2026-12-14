package TCS.Arrays;
import java.sql.SQLOutput;
import java.util.*;

public class EquilibriumPoint {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];
        int total = 0;
        for(int i=0;i<n;i++){
            a[i] = s.nextInt();
            total += a[i];
        }

        int left = 0;
        boolean found = false;
        for(int i=0;i<n;i++){
            int right = total - left - a[i];
            if(left == right){
                System.out.println(i);
                found = true;
                break;
            }
            left = left+a[i];
        }
        if(!found) System.out.println(-1);
    }
}
