class Solution 
{
    public List<Integer> selfDividingNumbers(int left, int right) 
    {
        ArrayList<Integer> aobj = new ArrayList<Integer>();

        boolean bFlag = true; 
        int iDigit = 0;
        int i = left;
        while(i<=right)
        {
            bFlag = true;
            int temp = i;
            while(temp !=0)
            {
                iDigit = temp%10;
                if(iDigit == 0 || i%iDigit != 0)
                {
                    bFlag = false;
                    break;
                }
                temp = temp/10;
            }
            if(bFlag == true)
            {
                aobj.add(i);
            }
            i++;
        }
        return aobj;
         
    }
}