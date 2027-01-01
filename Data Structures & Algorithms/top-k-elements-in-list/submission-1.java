class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();

        int[] response = new int[k];

        for(int i=0; i< nums.length; i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        List<Integer>[] buckets = new List[nums.length + 1];

        for (int key : map.keySet()) {
            Integer freq = map.get(key);
            if(buckets[freq] == null){
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(key);
        }

        int index = 0;
        for(int i=buckets.length-1; i>=0; i--){
            if(buckets[i] != null){
                for(Integer num : buckets[i]){
                    response[index] = num;
                    index++;
                    if(index == k){
                        break;
                    }
                }
            }
            if(index == k){
                break;
            }
        }
        return response;
    }
}
