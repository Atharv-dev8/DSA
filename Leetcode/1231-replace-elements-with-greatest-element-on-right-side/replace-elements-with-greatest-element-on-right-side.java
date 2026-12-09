class Solution 
{
    public int[] replaceElements(int[] arr) 
    {
        int iMax = -1;
        for(int i = arr.length-1;i>=0;i--)
        {
            int iCurr = arr[i];
            arr[i] = iMax;

            if(iCurr > iMax)
            {
                iMax = iCurr;
            }
            
        }  
        return arr;
    }
}