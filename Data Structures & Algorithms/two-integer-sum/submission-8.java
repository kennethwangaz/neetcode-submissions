class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map= new HashMap<>();
        for (int i = 0; i<nums.length; i++){
            int tar = target-nums[i];
            if (map.containsKey(tar)){
                int val = map.get(tar);
                int[] arr = {val,i};
                return arr;
            }
            if(!map.containsKey(nums[i])){
                map.put(nums[i],i);
            }
        }
        return null;
    }
}
