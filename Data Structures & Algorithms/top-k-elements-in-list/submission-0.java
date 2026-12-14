
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int l=nums.length;
        for(int i=0;i<l;i++){

            if(map.containsKey(nums[i])){
                int newcount=map.get(nums[i])+1;
                map.put(nums[i],newcount);
            }
            else{
                map.put(nums[i],1);
            }
        }
        List<Integer>[] buckets = new ArrayList[l + 1];
        for (Map.Entry<Integer, Integer> e : map.entrySet()) {
            int num = e.getKey();
            int freq = e.getValue();
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(num);
        }

        // 3. Collect the top k elements starting from the highest frequency bucket
        int[] result = new int[k];
        int index = 0;
        for (int freq = l; freq >= 1 && index < k; freq--) {
            if (buckets[freq] != null) {
                for (int num : buckets[freq]) {
                    result[index++] = num;
                    if (index == k) {
                        return result;
                    }
                }
            }
        }

        return result;
    }
}
