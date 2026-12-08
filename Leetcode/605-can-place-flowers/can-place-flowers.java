class Solution 
{
    public boolean canPlaceFlowers(int[] flowerbed, int n) 
    {
        int iCount = 0;

        for(int i=0;i<flowerbed.length;i++)
        {
            if(flowerbed[i] == 0 && (i==0 || flowerbed[i-1] ==0) &&(i==flowerbed.length-1 || flowerbed[i+1] ==0))
            {
                flowerbed[i] = 1;
                iCount++;
            }
        }
        if(iCount>=n)
        {
            return true;
        }
        return false;
    }
    //
}