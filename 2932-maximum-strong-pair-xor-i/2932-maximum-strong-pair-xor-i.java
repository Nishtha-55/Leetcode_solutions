class Solution {
    int myXOR(int x, int y) {
        return (x & (~y)) | ((~x) & y);
    }

    public int maximumStrongPairXor(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (Math.abs(nums[j] - nums[i]) <= Math.min(nums[i], nums[j])) {
                    ans = Math.max(ans, myXOR(nums[i], nums[j]));
                }
            }
        }
        return ans;
    }
}