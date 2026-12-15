class Solution {
    public int findClosestNumber(int[] nums) {
        int minDistance = Integer.MAX_VALUE;
        int closestNum = 0;

        for (int i = 0; i < nums.length; i++) {
            int distance = Math.abs(nums[i]);

            if (distance < minDistance) {
                minDistance = distance;
                closestNum = nums[i];
            } else if (distance == minDistance && nums[i] > closestNum) {
                // Handle ties by picking the larger number
                closestNum = nums[i];
            }
        }

        return closestNum;
    }
}