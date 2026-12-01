class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] plusOneOutputArr = new int[digits.length+1];
        plusOneOutputArr[0] = 1;
        return plusOneOutputArr;

    }
}

/* 
TC : O(n)
SC: O(n) if plusOneOutputArr comes into the picture
O(1) normal case scenario 
*/