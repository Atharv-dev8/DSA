class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) 
    {
        ArrayList<Boolean> aobj = new ArrayList<Boolean>();

        for(int i=0;i<candies.length;i++)
        {
            int sum = 0;
            Boolean bFlag = true;

            sum=candies[i]+extraCandies;
            for(int j=0;j<candies.length;j++)
            {
                if(candies[j]>sum)
                {
                    bFlag = false;
                }
              
            }
            aobj.add(bFlag);
        }
        return aobj;
        
    }
}