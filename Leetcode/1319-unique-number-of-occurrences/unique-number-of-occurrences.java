class Solution 
{
    public boolean uniqueOccurrences(int[] arr) 
    {
        HashMap<Integer,Integer> hobj = new HashMap<Integer,Integer>();
        HashSet<Integer> hsobj = new HashSet<Integer>();

        for(int i=0;i<arr.length;i++)
        {
            hobj.put(arr[i],(hobj.getOrDefault(arr[i],0)+1));
        }
        for(int freq : hobj.values())
        {
            if(!hsobj.add(freq))
            {
                return false;
            }
           
        }
        return true;
        
    }
}