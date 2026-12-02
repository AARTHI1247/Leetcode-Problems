class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int min=Integer.MAX_VALUE;
        int sum=0;
        for(int i=l;i<=r;i++){
            int start=0,end=i;
            while(end<=nums.size()){
                for(int j=start;j<end;j++){
                    sum+=nums.get(j);
                }
                if(sum>0) min=Math.min(min,sum);
                 sum=0;
                start++;
                end++;
            }
        }
        if(min==Integer.MAX_VALUE) return -1;
        return min;
    }
}
