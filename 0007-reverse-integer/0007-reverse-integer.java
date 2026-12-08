class Solution {
    public int reverse(int x) {
        int reverse = 0;
        int sign = 1;
        if (x < 0) {
            sign = -1;
        } else {
            sign = 1;
        }
        int temp = Math.abs(x);
        while (temp > 0) {
            int ld = temp % 10;
            if (reverse > Integer.MAX_VALUE/10 || reverse < Integer.MIN_VALUE/10) {
                return 0;
            }
            reverse = reverse * 10 + ld;
            temp /= 10;
        }
        return reverse * sign;
    }
}