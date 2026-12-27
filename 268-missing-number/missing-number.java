class Solution {
    public int missingNumber(int[] nums) {
        int res[] = new int[nums.length+1];
        Arrays.fill(res,-1);
        for(int i=0;i<nums.length;i++){
            res[nums[i]]=nums[i];
        }
        for(int i=0;i<res.length;i++){
            if(res[i]==-1){
                return i;
            }
        }
        return -1;
    }
}