class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] op : operations) {
            int from = op[0];
            int to = op[1];

            int idx = map.get(from);

            nums[idx] = to;

            map.put(to, idx);
            map.remove(from);
        }

        return nums;
    }
}