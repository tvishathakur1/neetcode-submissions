class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> set = new HashSet<>();
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;

        for(int a = 0; a<n-2; a++){
            int left = a+1, right = n-1;

            while(left < right){
                int sum = nums[a] + nums[left] + nums[right];

                if(sum==0){
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[a]);
                    list.add(nums[left]);
                    list.add(nums[right]);

                    Collections.sort(list);
                    if(!set.contains(list)){
                        ans.add(list);
                        set.add(list);
                    }
                    right--;
                    left++;
                }else if(sum > 0){
                    right--;
                }else{
                    left++;
                }
            }
            
            
        }
        return ans;
    }
}
