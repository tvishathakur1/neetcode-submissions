class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        int left = 0, right = n-1;
        int[] ans = new int[2];

        while(left<right){
            int sum = numbers[left] + numbers[right];

            if(target < sum){
                right--;
            }else if(target > sum){
                left++;
            }else{
                ans[0] = left+1;
                ans[1] = right+1;
                break;
            }
        }

        return ans;
    }
}
