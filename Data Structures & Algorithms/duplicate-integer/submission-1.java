class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        List<Integer> unqNums = new ArrayList<>();
        for(int num : nums){
            if(unqNums.contains(num)){
                return true;
            }
            unqNums.add(num);
        }
        return false;

    }
}