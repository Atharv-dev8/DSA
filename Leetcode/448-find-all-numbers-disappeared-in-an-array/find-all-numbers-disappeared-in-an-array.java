class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet <Integer> hobj = new HashSet <Integer>();
        ArrayList <Integer> aobj = new ArrayList <Integer>();

        for(int i=0;i<nums.length;i++)
        {
            hobj.add(nums[i]);
        }
        for(int i=1 ;i<=nums.length;i++)
        {
            if(!hobj.contains(i))
            {
                aobj.add(i);
            }
        }
        return aobj;

    }
}