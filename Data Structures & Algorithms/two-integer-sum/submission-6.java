class Solution {
    public int[] twoSum(int[] nums, int target) {
        int end = nums.length-1;
        for(int i = 0; i<nums.length; i++){
            while(end>i+1 && nums[i] + nums[end] != target){
                end--;
            }
            if(nums[i]+nums[end]==target){
                int[] arr = new int[2];
                arr[0] = i;
                arr[1] = end;
                return arr;
            }
            end = nums.length-1;
        }
        return null;
    }
}
