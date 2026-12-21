class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int i=0;
        int j=0;
        int temp=0;
        double ans = -Double.MAX_VALUE;
        while(j<nums.length){
           temp=temp+nums[j];
           if(j-i+1 == k){
              ans=Math.max(ans,(double)temp/k);
              temp-=nums[i];
              i++;
           }
           j++;
        }
        return ans;
    }
}