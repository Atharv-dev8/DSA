class Solution {
    public int missingNumber(int[] nums) {
        
        int n = nums.length;
        int iExpectedS = n*(n+1)/2;
        int iActualS = 0;
        for(int i=0;i<nums.length;i++)
        {
            iActualS = iActualS + nums[i];
        }
        return iExpectedS-iActualS;
    }
}