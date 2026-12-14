class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int n:nums){
            set.add(n);
        }

        int maxlength = 0;
        int i = 0;
        while(i<nums.length){
            if(!set.contains(nums[i]-1)){
                //Start of an interval
                int curr = nums[i];
                int length = 1;
                while(set.contains(curr+1)){
                    length++;
                    curr++;
                }
                maxlength = Math.max(maxlength, length);
            }
            i++;
        }
        return maxlength;
    }
}
