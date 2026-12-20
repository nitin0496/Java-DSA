package Arrays;


public class Leetcode2104 {

    public long subArrayRanges(int[] nums) {
        long sum = 0;

        for (int i = 0; i < nums.length; i++) {
            int min = nums[i];
            int max = nums[i];

            for (int j = i; j < nums.length; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);

                sum += max - min;
            }
        }

        return sum;
    }

    public static void main(String[] args) {
       Leetcode2104 obj = new Leetcode2104();

        int[] nums = {1, 2, 3};

        System.out.println(obj.subArrayRanges(nums));
    }
}
