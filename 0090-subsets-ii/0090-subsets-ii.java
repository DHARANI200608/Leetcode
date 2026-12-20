import java.util.*;

class Solution {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();

    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

        findSubsets(nums, 0);

        return result;
    }

    public void findSubsets(int[] nums, int index) {

        result.add(new ArrayList<>(temp));

        for (int i = index; i < nums.length; i++) {

            if (i > index && nums[i] == nums[i - 1]) {
                continue;
            }

            temp.add(nums[i]);

            findSubsets(nums, i + 1);

            temp.remove(temp.size() - 1);
        }
    }
}