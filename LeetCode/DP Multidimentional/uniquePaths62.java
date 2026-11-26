import java.util.Scanner;
public class uniquePaths62{
    public int Solution(int m,int n){
        int [][] grid = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0 || j==0){
                    grid[i][j] = 1;
                }
                else{
                    grid[i][j] = grid[i][j-1] + grid[i-1][j];
                }
            }
        }
        return grid[m-1][n-1];
    }
    public static void main(String[] args) {
        uniquePaths62 obj = new uniquePaths62();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Rows");
        int m = sc.nextInt();
        System.out.println("Enter the number of Columns");
        int n = sc.nextInt();
        int ans = obj.Solution(m, n);
        System.out.println("The number of unique paths are : " + ans);
    }
}