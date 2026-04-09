public class WithoutTen2026 {
    public int[] withoutTen(int[] nums) {
  for (int index1 = 0; index1 < nums.length - 1; index1 += 1) {
    // if (nums[index1] == 10 && index1 == nums.length - 1) {
    //   nums[index1] = 0;
    // }
    if (nums[index1] == 10) {
      for (int index2 = index1 + 1; index2 < nums.length - 1; index2 += 1) {
        if (nums[index2] == 10) {
          nums[index2] = 0;
          continue;
        }
        nums[index1] = nums[index2];
        nums[index2] = 0;
      }
    }
  }
  return nums;
}
}
