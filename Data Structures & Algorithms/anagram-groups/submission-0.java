class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<>();
        Map<Integer, String> map1 = new HashMap<>();
        Map<String, List<Integer>> map2 = new HashMap<>();

        for(int i=0; i<strs.length; i++){
            map1.put(i, strs[i]);
            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);
            String s = new String(arr);
            if(map2.containsKey(s)){
                List<Integer> li = map2.get(s);
                li.add(i);
                map2.put(s,li);
            }else{
                List<Integer> li = new ArrayList<>();
                li.add(i);
                map2.put(s,li);
            }
        }

        for(Map.Entry<String, List<Integer>> e:map2.entrySet()){
            List<Integer> index = e.getValue();
            List<String> ans = new ArrayList<>();
            for(int i:index){
                ans.add(map1.get(i));
            }
            list.add(ans);
        }

        return list;
    }
}
