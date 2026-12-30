class Solution {
    public int removeDuplicates(int[] nums) {
        ArrayList<Integer>li=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            if(!li.contains(nums[i]))
            {
                li.add(nums[i]);
            }
        }
        for(int i=0;i<li.size();i++)
        {
            nums[i]=li.get(i);
        }
        return li.size();
        
        
    }
}