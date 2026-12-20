class Solution {
    public int[] buildArray(int[] nums)
     {
        int[] ans= new int[nums.length];
        for(int i=0;i<nums.length;i++){
        int value=nums[nums[i]];
        ans[i]=value;
      }
      return ans ;
    }
}
