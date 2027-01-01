class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer,Integer> valueIndexMap = new HashMap<>();
        for(int i = 0; i<nums.length ; i++){
            Integer value = valueIndexMap.get(target-nums[i]);
            if(value != null){
                return new int[]{value,i};
            }else{
                valueIndexMap.put(nums[i],i);
            }
        }
        return null;
    }
}
