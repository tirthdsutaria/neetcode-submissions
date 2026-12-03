class Solution {
    public int findMin(int[] nums) {
        int l = 0, r = nums.length - 1, result = nums[0];
        while (l <= r) {
            int mid = l + (r - l) / 2;
            result = Math.min(result,nums[mid]);
            if(nums[l]<=nums[mid] && nums[r]<nums[mid]) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return result;
    }
}
