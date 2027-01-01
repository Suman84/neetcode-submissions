class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        int[] response = new int[k];

        List<Integer>[] freqList = new List[nums.length+1];

        for(int i=0; i<nums.length; i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        for(Integer key : map.keySet()){
            Integer value = map.get(key);
            if(freqList[value] == null){
                freqList[value] = new ArrayList<>();
            }
            freqList[value].add(key);
        }

        int index = 0;
        for(int j=freqList.length - 1; j >= 0; j--){
            if(freqList[j] != null){
                for(Integer val : freqList[j]){
                    response[index] = val;
                    index++;
                    if(index == k) break;
                }
            }
            if(index == k) break;
        }

        return response;
    }
}
