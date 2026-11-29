class Solution {
    public int search(int[] nums, int target) {
        int i = 0, j = nums.length - 1;
        while (i <= j) {
            int mid = i + (j-i) / 2; // mid point calc to avoid integer overflow
            if (target < nums[mid]) {
                j = mid -1;
            } else if (target > nums[mid]) {
                i = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}

/*
Complexity:
Time: O(log n) because the search range is halved each iteration.
Space: O(1) because only a few variables are used.
*/