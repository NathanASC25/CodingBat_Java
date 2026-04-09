import java.util.ArrayList;
public class EvenOdd {
    public int[] evenOdd(int[] nums) {
	    ArrayList<Integer> oddNums = new ArrayList<>();
	    ArrayList<Integer> evenNums = new ArrayList<>();
	    int evenNumLength = 0;
	    int oddNumLength = 0;
	    for (int index = 0; index < nums.length; index += 1) {
		if (nums[index] % 2 == 0) {
		    evenNums.add(nums[index]);
		    evenNumLength += 1;
		}
		else if (nums[index] % 2 == 1) {
		    oddNums.add(nums[index]);
		    oddNumLength += 1;
		}
	    }
	    for (int index = 0; index < nums.length; index += 1) {
		if (index < evenNumLength) {
		    nums[index] = evenNums.get(index);
		}
		else if (index >= evenNumLength) {
		    nums[index] = oddNums.get(index - evenNumLength);
		}
	    }
	    return nums;
    }
}
