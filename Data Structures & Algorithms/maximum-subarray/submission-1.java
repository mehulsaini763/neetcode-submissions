class Solution {
    public int max = 0;
    public int maxSubArray(int[] nums) {
        int best = nums[0];
        int endingHere = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            endingHere = Math.max(x, endingHere + x);
            best = Math.max(best, endingHere);
        }
        return best;
    }
}
