package TCS.Arrays;
import java.security.spec.RSAOtherPrimeInfo;
import java.util.*;

public class ArraySubset {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = s.nextInt();
        }
        int m = s.nextInt();
        int[] b = new int[m];
        for(int i=0;i<m;i++){
            b[i] = s.nextInt();
        }

        Arrays.sort(a);
        Arrays.sort(b);
        int i=0, j=0;
        while(i < n && j < m){
            if(a[i] == b[j]){
                i++;
                j++;
            }else{
                i++;
            }
        }

        if(j == m) System.out.println("true");
        else System.out.println("false");
    }
}
