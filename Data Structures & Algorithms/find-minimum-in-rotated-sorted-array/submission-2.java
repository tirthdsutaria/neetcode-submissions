class Solution {
    public int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) {
                left = mid + 1; // minimum is strictly to the right of mid
            } else {
                right = mid; // mid itself could be the minimum
            }
        }
        return nums[left];
    }
}