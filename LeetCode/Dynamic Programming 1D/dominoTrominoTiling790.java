
import java.util.Scanner;

public class dominoTrominoTiling790{
    public int Solution(int n){
        if(n == 1) return 1;
        if(n == 2) return 2;
        int MOD = 1000000007;
        long [] dp = new long[n+1];
        dp[0] = 1;
        dp[1] = 1;
        dp[2] = 2; 
        for(int i=3;i<=n;i++){
            dp[i] = (2*dp[i-1] + dp[i-3]) % MOD;
        }
        return (int) dp[n];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n = sc.nextInt();
        dominoTrominoTiling790 obj = new dominoTrominoTiling790();
        int ans = obj.Solution(n);
        System.out.println(ans);
    }
}