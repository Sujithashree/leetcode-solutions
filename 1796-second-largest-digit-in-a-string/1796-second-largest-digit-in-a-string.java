class Solution {
    public int secondHighest(String s) {
        int[] arr=new int[10];
        for(char ch:s.toCharArray()){
            if(ch>='0' && ch<='9')
                arr[ch-'0']++;
        }
        int m=0;
        for(int i=9;i>=0;i--){
            if(arr[i]>0){
                if(m==1)
                    return i;
                m++;
            }
        }
        return -1;
    }
}