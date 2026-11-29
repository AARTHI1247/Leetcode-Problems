class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++) set.add(nums[i]);
        for(int i=0;i<nums.length;i++){
            int val=nums[i];
            int rev=0;
            while(nums[i]!=0){
                int d = nums[i]%10;
                rev=rev*10+d;
                nums[i]/=10;
            }
            if(!set.contains(rev)) return val;
        }
        return -1;
    }
}©leetcode
