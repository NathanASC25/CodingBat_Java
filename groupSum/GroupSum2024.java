public class GroupSum2024 {
    public boolean groupSum(int start, int[] nums, int target) {
        if (start >= nums.length) {
            return target == 0;
        }
        if (start < nums.length - 1 && (nums[start] + nums[start + 1]) % target == 0){
            return true;
        }
        return groupSum(start + 1, nums, target);
    }
}
