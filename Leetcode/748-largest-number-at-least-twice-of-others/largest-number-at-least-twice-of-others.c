int dominantIndex(int* nums, int numsSize) 
{
    int i = 0;
    int iMax = INT_MIN;
    int iSecond = INT_MIN;
    int iMaxIdx = 0;
    for(i=0;i<numsSize;i++)
    {
        if(nums[i]>iMax)
        {
            iSecond = iMax;
            iMax = nums[i];
            iMaxIdx = i;
        }
        else if(nums[i]>iSecond)
        {
            iSecond = nums[i];
        }
    }   
    if(iMax>= 2*iSecond)
    {
        return iMaxIdx;
    }
    return -1;
}