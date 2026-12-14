class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }
        
        for(Character c:s.toCharArray()){
            map.put(c,map.containsKey(c)?map.get(c)+1:1);
        }

        for(Character c:t.toCharArray()){
            if(!map.containsKey(c)){
                return false;
            }else{
                map.replace(c,map.get(c)-1);
                if(map.get(c)==0){
                    map.remove(c);
                }
            }
        }
        return true;
    }
}
