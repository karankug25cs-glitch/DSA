class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        List<Integer> ls = new ArrayList<>();
        Arrays.sort(nums);
        int thresold = n / 3;
        int c = 1;
        for(int i=1; i<n; i++){
            if(nums[i] == nums[i-1])
            c++;
            else{
                if(c > thresold){
                    ls.add(nums[i-1]);
                }
                c = 1;
            }
        }
        if(c > thresold)
            ls.add(nums[n-1]);
        return ls;
    }
}