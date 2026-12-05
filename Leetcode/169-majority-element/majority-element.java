class Solution 
{
    public int majorityElement(int[] nums) 
    {
        int maxFreq = 0;
        int ans = 0;
        HashMap <Integer,Integer> hobj = new HashMap<Integer,Integer>();
       
        for(int i=0;i<nums.length;i++)
        {
            hobj.put(nums[i],(hobj.getOrDefault(nums[i],0)+1));
        }
        for (int key : hobj.keySet()) 
        {
            if (hobj.get(key) > nums.length / 2) 
            {
                ans = key;
                break;
            }
        }

        return ans;
    }
}