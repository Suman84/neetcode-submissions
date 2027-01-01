class Solution {
    public boolean hasDuplicate(int[] nums) {
        List<Integer> arrays = new ArrayList<>();
        for(int num : nums){
            if(arrays.contains(num)){
                return true;
            }
            arrays.add(num);
        }
        return false;
    }
}