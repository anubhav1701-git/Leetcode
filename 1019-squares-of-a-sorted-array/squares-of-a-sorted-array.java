
class Solution {
    public int[] sortedSquares(int[] nums) {

        int n = nums.length;
        int[] ans = new int[n];

        int i = 0;
        int j = n - 1;

        for (int k = n - 1; k >= 0; k--) {

            int left = nums[i] * nums[i];
            int right = nums[j] * nums[j];

            if (left > right) {
                ans[k] = left;
                i++;
            } 
            else {
                ans[k] = right;
                j--;
            }
        }

        return ans;
    }
}
