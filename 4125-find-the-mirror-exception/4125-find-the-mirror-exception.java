class Solution {
    int rev(int x)
    {
        int rev=0;
        while(x>0)
        {
            int rem=x%10;
            rev=rev*10+rem;
            x=x/10;
        }
        return rev;
    }
    public int findMirrorException(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int i : nums) {
            seen.add(i);
        }
        for (int i : nums) {
            if(!seen.contains(rev(i)))
            {
                return i;
            }
        }
        return -1;
    }
}