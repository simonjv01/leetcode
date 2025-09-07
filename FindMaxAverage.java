

public class FindMaxAverage {

    public double findMaxAverage(int[] nums, int k) {
        int[] sum = new int[nums.length];
        sum[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            sum[i] = sum[i - 1] + nums[i];
        }
        double res = sum[k - 1] * 1.0 / k;
        for (int j = k; j < nums.length; j++) {
            res = Math.max(res, (sum[j] - sum[j - k]) * 1.0 / k);
        }
        return res;
    }

    // slinding window approach
    public double findMaxAverage2(int[] nums, int k) {
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }
        double res = sum * 1.0 / k;
        for (int j = k; j < nums.length; j++) {
            sum = sum - nums[j - k] + nums[j];
            res = Math.max(res, sum * 1.0 / k);
        }
        return res;
    }

    public static void main(String[] args) {
        FindMaxAverage fma = new FindMaxAverage();
        int[] nums = {1, 12, -5, -6, 50, 3};
        int k = 4;
        System.out.println("Cumulative sum approach:");
        System.out.println(fma.findMaxAverage(nums, k));
        System.out.println("Sliding window approach:");
        System.out.println(fma.findMaxAverage2(nums, k));
    }

}
    

