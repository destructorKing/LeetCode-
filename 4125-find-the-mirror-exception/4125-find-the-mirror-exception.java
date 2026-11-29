class Solution {
    public int findMirrorException(int[] nums) {
        
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {

            int reversed = 0;
            int temp = num;

            while (temp > 0) {
                reversed = reversed * 10 + temp % 10;
                temp /= 10;
            }

            if (!set.contains(reversed)) {
                return num;
            }
        }

        return -1;
    }
}