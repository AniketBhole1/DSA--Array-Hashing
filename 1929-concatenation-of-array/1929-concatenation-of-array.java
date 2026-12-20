class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] array = new int[2 * n];
        for (int i = 0; i < n; i++) {
            array[i] = nums[i];

        }
        for (int i = n; i < n*2; i++) {
            array[i] = nums[i-n];

        }
        return array;

    }
}