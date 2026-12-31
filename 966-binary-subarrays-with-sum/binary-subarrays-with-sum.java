class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int presum = 0;
        int c = 0;
        for(int i : nums){
            presum += i;
            int rem = presum - goal;
            if(map.containsKey(rem)){
                c += map.get(rem);
            }
            map.put(presum, map.getOrDefault(presum, 0)+ 1);
        }
        return c;
    }
}