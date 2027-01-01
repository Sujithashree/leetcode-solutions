class Solution {
    public int compareVersion(String v1, String v2) {
        int l1 = 0;
        int l2 = 0;
        while(l1 < v1.length() || l2 < v2.length()){
            int r1 = l1, r2 = l2;
            // r1 and r2 need to stop at exactly '.' or end of string
            while(r1 < v1.length() && v1.charAt(r1) != '.') r1++;
            while(r2 < v2.length() && v2.charAt(r2) != '.') r2++;

            int num1 = stringToNum(v1, l1, r1);
            int num2 = stringToNum(v2, l2, r2);

            if(num1 < num2) return -1;
            if(num1 > num2) return 1;

            // r1 and r2 are at '.' or end of string, but it's safe to 
            // increase them no matter what
            l1 = r1+1;
            l2 = r2+1;
        }

        return 0;
    }

    // when i >= end then it will return 0 so it's safe to pass 
    // any index
    private int stringToNum(String s, int i, int end){
        int res = 0;
        boolean isStart = true; // Need to skip leading 0s
        while(i < end){
            if(!isStart || (isStart && s.charAt(i) != '0')){
                isStart = false;
                res = (res * 10) + (s.charAt(i) - '0');
            }
            i++;
        }
        return res;
    }
}