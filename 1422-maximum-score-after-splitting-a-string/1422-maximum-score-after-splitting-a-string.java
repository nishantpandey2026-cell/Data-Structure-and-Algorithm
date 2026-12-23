class Solution {
    public int maxScore(String s) {
        int sumOne=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                sumOne+=1;
            }
        }
        int left=0;
        int j=0;
        int maxSum=0;
        while(j<s.length()-1){
           if(s.charAt(j)=='0'){
              left+=1;
              int temp=left+sumOne;
              maxSum=Math.max(maxSum,temp);
           }
           else
           {
              sumOne-=1;
              int temp=left+sumOne;
              maxSum=Math.max(maxSum,temp);
           }
           j++;
        }
        return maxSum;
    }
}