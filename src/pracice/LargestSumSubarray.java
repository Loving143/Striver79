package pracice;

import java.util.Arrays;

public class LargestSumSubarray {

    public int maxSubArray(int[] arr) {
        int sum = 0;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (max < sum) {
                max = sum;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        return max;
    }

    public static void main(String[] args) {
    	LargestSumSubarray sol = new LargestSumSubarray();

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Input array: " + Arrays.toString(arr));

        int maxSum = sol.maxSubArray(arr);
        System.out.println("Maximum Subarray Sum: " + maxSum);
    }
}
