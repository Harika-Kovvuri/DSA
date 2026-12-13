class Solution {
    public int nCr(int n, int r) {
        int res = 1;
        for (int i = 0; i < r; i++) {
            res *= n - i;
            res /= i + 1;
        }
        return res;
    }

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 1; i <= numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 1; j <= i; j++) {
                row.add(nCr(i - 1, j - 1));
            }
            ans.add(row);
        }
        return ans;
    }
}