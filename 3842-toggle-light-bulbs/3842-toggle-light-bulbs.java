class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        for (int x = 1; x <= 100; x++) {
            int cnt = 0;
            for (int b : bulbs) if (b == x) cnt++;
            if (cnt % 2 == 1) ans.add(x);
        }
        return ans;
    }
}