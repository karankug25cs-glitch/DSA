class Solution {
    public int[] searchRange(int[] nums, int target) {
       int[] res = new int[2];
      res[0] = firstocc(nums, target);
      res[1] = lastocuurance(nums , target);
      return res;
    }
    public int lastocuurance(int[] nums , int target){
        int low = 0;
        int high = nums.length -1;
        int ans = -1;
        while(low <= high){
            int mid = (low + high) / 2;
            if(nums[mid] == target){
                ans = mid;
                low = mid + 1;
            }
            else if(nums[mid] < target){
                low = mid + 1;
            }
            else{
             high = mid -1;
            }
        }
        return ans;
    }
    public int firstocc(int[] nums, int target){
        int low = 0;
        int high = nums.length -1;
        int ans = -1;
        while(low <= high){
            int mid = (low + high) / 2;
            if(nums[mid] == target){
                ans = mid;
                high = mid - 1;
            }
            else if(nums[mid] > target){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }
}