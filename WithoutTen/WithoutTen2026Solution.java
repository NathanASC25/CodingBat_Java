import java.util.ArrayList;
public class WithoutTen2026Solution {
    public int[] withoutTen(int[] nums) {
        int validNumLength = 0;
        ArrayList<Integer> validNums = new ArrayList<>();
        for (int index = 0; index < nums.length; index += 1) {
            if (nums[index] == 10) continue;
            validNums.add(nums[index]);
            validNumLength += 1;
        }
        int[] newArr = new int[nums.length];
        for (int index = 0; index < nums.length; index += 1) {
            if (index < validNumLength) {
                newArr[index] = validNums.get(index);
                continue;
            }
            newArr[index] = 0;
        }
        return newArr;
    }
}
