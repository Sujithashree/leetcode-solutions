class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        if (n == 0) return 0;

        int total = 1, up = 1, down = 0, peak = 1;

        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                up++;
                down = 0;
                peak = up;
                total += up;
            } else if (ratings[i] == ratings[i - 1]) {
                up = 1;
                down = 0;
                peak = 1;
                total += 1;
            } else {
                down++;
                up = 1;
                total += down + (down >= peak ? 1 : 0);
            }
        }
        return total;
    }
}