class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int left = 0; int right = n-1;
        int maxi = 0;

        while(left < right){
            maxi = Math.max(maxi, Math.min(heights[left], heights[right]) * (right-left));
            // (heights[left] > heights[right]) ? right-- : left++;

            if(heights[left] > heights[right]){
                right--;
            }else{
                left++;
            }
        }

        return maxi;
    }
}
