
class NumArray {

    private int[] prefix;

    public NumArray(int[] nums) {

        if (nums == null || nums.length == 0) {
            return;
        }

        int n = nums.length;

        prefix = new int[n];

        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {

            prefix[i] = nums[i] + prefix[i - 1];
        }
    }

    public int sumRange(int left, int right) {

        int total = prefix[right];

        int before = (left > 0) ? prefix[left - 1] : 0;

        return total - before;
    }
}
