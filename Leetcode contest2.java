class Solution {
    public int countValidStrings(int n, int k) {
        int val=26;
        long pd=1;
        long mod = 1000000007;
        for(int i=0;i<n;i++){
            if(i>=k) val=25;
            pd=(pd*val)% mod;
        }
        return (int)pd;
    }
}©leetcode
