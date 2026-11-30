class Solution {
    public int missingNumber(int[] nums) {
        /* Approach 1 : Hashset
        Time: O(n) = Iterating nums O(n) + O(n) = O(n)
        Extra space: O(n) = Hashset O(n)
        */
        Set<Integer> hSet = new HashSet<>();
        for (int n : nums) {
            hSet.add(n);
        }

        for (int missingNum = 0; missingNum <= nums.length; missingNum++) {
            if (!hSet.contains(missingNum)) {
                return missingNum;
            }
        }
        return -1;
    }
}
