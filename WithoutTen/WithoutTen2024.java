public class WithoutTen2024 {
    public int[] withoutTen(int[] nums) {
        int num = 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 10 && i != nums.length - 1){
                int num2 = nums[nums.length - num];
                nums[nums.length - num] = 0;
                if (i >= nums.length - num){
                    continue;
                }
                nums[i] = num2;
                num++;
            }
        }
        return nums;
    }
}
