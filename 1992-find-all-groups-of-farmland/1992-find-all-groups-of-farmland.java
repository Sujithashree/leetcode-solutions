import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r1 = 0; r1 < m; r1++) {
            int[] row = land[r1];
            for (int c1 = 0; c1 < n; c1++) {
                if (row[c1] == 1) {
                    int r2 = r1;
                    int c2 = c1;

                    while (r2 + 1 < m && land[r2 + 1][c1] == 1) {
                        r2++;
                    }
                    while (c2 + 1 < n && row[c2 + 1] == 1) {
                        c2++;
                    }

                    // Mark the entire farmland rectangle as visited in-place
                    for (int i = r1; i <= r2; i++) {
                        int[] clearRow = land[i];
                        for (int j = c1; j <= c2; j++) {
                            clearRow[j] = 0;
                        }
                    }

                    result.add(new int[]{r1, c1, r2, c2});
                    c1 = c2; // Skip the remaining columns of this rectangle
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}