
import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
import java.util.Set;

/**
 * Problem Understanding – Briefly explain what the question is asking. Brute
 * Force Approach – Explain the intuitive solution, why it works, and its time
 * and space complexity. Most Efficient Approach – Explain the optimal algorithm
 * and the intuition behind it Java Solution – Generate a complete,
 * interview-ready Java implementation of the optimal approach. Algorithm –
 * Write the algorithm in clear step-by-step points. Pattern to Identify and
 * Remember – Mention the DSA pattern and explain how to recognize similar
 * problems quickly. Complexity Analysis – Mention the time and space
 * complexity. Interview Explanation – Explain how to present the solution
 * confidently and professionally during a coding interview.
 *
 */
//----------------------------------------------------------------------------------------------
public class Solution {
    public void rotate(int[] nums, int k){
        int n= nums.length;
        k%=n;
        reverse(nums,0,n-1);
        reverse(nums,0,k-1);
        reverse(nums, k, n - 1);
    }
    public void reverse(int[] nums,int left, int right){
        while(left<right){
            int temp=nums[left];
            nums[left] = nums[right];
            nums[right] =temp;
        }
    }
}
