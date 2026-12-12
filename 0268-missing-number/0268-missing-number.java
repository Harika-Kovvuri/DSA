class Solution {
    public int missingNumber(int[] nums) {
        int actXor = 0;
        int givenXor = 0;
        for (int num : nums) {
            givenXor ^= num;
        }
        for (int i = 0; i <= nums.length; i++) {
            actXor ^= i;
        }
        return actXor ^ givenXor;
    }
}