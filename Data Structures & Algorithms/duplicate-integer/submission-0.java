class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> inv = new HashMap();
        for(int i = 0; i<nums.length; i++){
            if(inv.containsKey(nums[i])){
                return true;
            }else{
                inv.put(nums[i],1);
            }
        }
        return false;
    }
}