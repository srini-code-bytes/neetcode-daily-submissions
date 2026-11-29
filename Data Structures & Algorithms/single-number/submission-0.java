class Solution {
    public int singleNumber(int[] nums) {
        int xorSingleNumber = 0; // just one extra space 

        for (int num : nums) {
            xorSingleNumber ^= num; // XOR of ANY number with 0 will be that number; XOR of same 2
                                    // numbers is 0 and XOR of 2 different numbers is 1
        }
        return xorSingleNumber;
    }
}

/*
Time Complexity: O(n)
The for loop visits every element in nums exactly once

Space Complexity: O(1)
The solution uses only one additional variable xorSingleNumber
*/

