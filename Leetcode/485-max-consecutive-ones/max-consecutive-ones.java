class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
       
       int iMaxL = 0;
       int iLength = 0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i] == 0)
            {
                iLength = 0;
            }
            else
            {
                iLength++;
            }
            iMaxL = Math.max(iLength,iMaxL);
            
            
        }
        return iMaxL;
    }
}