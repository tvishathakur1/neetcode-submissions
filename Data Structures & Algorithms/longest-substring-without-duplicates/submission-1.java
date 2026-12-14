class Solution {
    public int lengthOfLongestSubstring(String s) {
        int p1 = 0 , p2 = 0, maxLen = 0, len = 0;
        Set<Character> set = new HashSet<>();
        int n = s.length();

        if(n==0){
            return 0;
        }

        while(p2<n){
            char cp1 = s.charAt(p1);
            char cp2 = s.charAt(p2);
            if(set.contains(cp2)){
                while(s.charAt(p1)!=cp2){
                    set.remove(s.charAt(p1));
                    p1++;
                }
                p1++;
                len = p2-p1 + 1;
            }else{
                set.add(cp2);
                len++;
            }
            maxLen = Math.max(maxLen, len);
            p2++;
        }

        return maxLen;


    }
}
