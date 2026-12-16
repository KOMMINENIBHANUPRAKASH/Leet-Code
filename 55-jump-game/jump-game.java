class Solution {
    public boolean canJump(int[] nums) {
      int s = nums[0];
        for(int i=1;i<nums.length;i++){
            if(i>s){
                return false;
            }
            s = Math.max(s,i+nums[i]);
            if(s>=nums.length-1){
                return true;
            }
        } 
        return true; 
    }
}