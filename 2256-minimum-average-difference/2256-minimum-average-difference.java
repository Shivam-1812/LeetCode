class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        for(int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        long leftSum = 0;
        long rightSum = 0;

        int minDifference = Integer.MAX_VALUE;
        int resultIndex = -1;

        for(int i = 0; i < n; i++) {
            leftSum += nums[i];

            rightSum = totalSum - leftSum;

            int leftCount = i + 1;
            int rightCount = n - leftCount;

            long leftAvg = leftSum / leftCount;

            long rightAvg = (rightCount == 0)
                            ? 0
                            : rightSum / rightCount;
            
            int currentDifference = (int)Math.abs(leftAvg - rightAvg);

            if(currentDifference < minDifference) {
                minDifference = currentDifference;
                resultIndex = i;
            }
        }
        return resultIndex;        
    }
}