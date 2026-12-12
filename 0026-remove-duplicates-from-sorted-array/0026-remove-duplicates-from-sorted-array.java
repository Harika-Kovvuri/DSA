class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> st = new TreeSet<>();
        for (int num : nums) {
            st.add(num);
        }
        int i = 0;
        for (int num : st) {
            nums[i] = num;
            i++;
        }
        return st.size();
    }
}