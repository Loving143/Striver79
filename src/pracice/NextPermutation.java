package pracice;
import java.util.Arrays;
// ** Approach ** 
// Isme kya h ki Array ko sabse pehle hmlog right se traverse karte hn .Checking if(arr[i-1]<arr[i]) .If it is then we swap the elements 
// with arr[-1] and next greater element than arr[i-1] in the right .After that we reverse the elements after i.
public class NextPermutation {

    public void nextPermutation(int[] A) {
        if (A == null || A.length <= 1) return;
        int i = A.length - 2;
        
        // Step 1: Find first decreasing element from the end
        while (i >= 0 && A[i] >= A[i + 1]) i--;
        
        // Step 2: If not the last permutation
        if (i >= 0) {
            int j = A.length - 1;
            while (A[j] <= A[i]) j--;
            swap(A, i, j);
        }
        
        // Step 3: Reverse the decreasing sequence
        reverse(A, i + 1, A.length - 1);
    }

    public void swap(int[] A, int i, int j) {
        int tmp = A[i];
        A[i] = A[j];
        A[j] = tmp;
    }

    public void reverse(int[] A, int i, int j) {
        while (i < j) swap(A, i++, j--);
    }

    public static void main(String[] args) {
    	NextPermutation perm = new NextPermutation();
        int[] arr = {1, 2, 3};
        System.out.println("Original array: " + Arrays.toString(arr));

        perm.nextPermutation(arr);
        System.out.println("Next permutation: " + Arrays.toString(arr));

        // Run again to see the next step
        perm.nextPermutation(arr);
        System.out.println("Next permutation again: " + Arrays.toString(arr));
    }
}

