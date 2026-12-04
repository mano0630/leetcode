
class Solution {
    public int rob(int[] nums) {

        int prev = 0;
        int curr = 0;

        for (int i = 0; i < nums.length; i++) {

            int temp = Math.max(curr, prev + nums[i]);

            prev = curr;
            curr = temp;
        }

        return curr;
    }
}
