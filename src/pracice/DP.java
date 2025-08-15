package pracice;

public class DP {
public static void main(String[] args) {
	int arr[]= {5,50,100,-1,-2,5,8,8};
	int n = arr.length;
	int dp[][] = new int[n+1][3];
	dp[1][0]=0;
	dp[1][1]=arr[0];
	dp[2][0]=0;
	dp[2][1]=arr[1];
	for(int i=3;i<=n;i++) {
		dp[i][1]=arr[i-1]+dp[i-1][0];
		dp[i][0]=Math.max(dp[i-1][0],dp[i-1][1]);
	}
	System.out.println(Math.max(dp[n][0],dp[n][1]));
	
}
}
