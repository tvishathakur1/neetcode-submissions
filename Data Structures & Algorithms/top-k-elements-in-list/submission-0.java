class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int n:nums){
            if(map.containsKey(n)){
                int f = map.get(n);
                map.put(n,f+1);

            }else{
                map.put(n,1);
            }
        }

        int[][] arr = new int[map.size()][2];
        int index = 0;

        for(Map.Entry<Integer, Integer> val: map.entrySet()){
            arr[index][0] = val.getKey();
            arr[index][1] = val.getValue();
            index++;
        }

        Arrays.sort(arr, new Comparator<int[]>() {
            @Override
            public int compare(int[] a, int[] b) {
                return Integer.compare(b[1], a[1]); // Sort by the second column
            }
        });

        int[] ans = new int[k];

        for(int i=0; i<k; i++){
            ans[i] = arr[i][0];
        }

        return ans;
    }
}
