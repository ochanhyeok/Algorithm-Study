import java.util.*;

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        double max = 0;

        for(int i = 0; i < k; i++){
            sum += nums[i];
        }
        max = (double)sum / k;

        for(int i = k; i < nums.length; i++){
            sum += nums[i];
            sum -= nums[i - k];
            max = Math.max(((double)sum / k), max);    
        }

        return max;
    }
}