public class ZeroMax {
    public int[] zeroMax(int[] nums) {
        for (int i = 0; i < nums.length - 1; i += 1) {
            if (nums[i] == 0) {
                int oddNum = -1;
                for (int j = i + 1; j < nums.length; j += 1) {
                    if (nums[j] > oddNum && nums[j] % 2 == 1) oddNum = nums[j];
                }
                if (oddNum > -1) nums[i] = oddNum;
            }
        }
        return nums;
    }
}
