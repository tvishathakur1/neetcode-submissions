class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s: strs){
            sb.append(s.length() + "#" + s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();

        
        int i = 0;
        while(i<str.length()){
            int j=i;
            while(Character.isDigit(str.charAt(i))){
                i++;
            }
            
            int size = Integer.parseInt(str.substring(j,i));
            System.out.println("Substring: "+str.substring(j,i));

            i++;
            StringBuilder word = new StringBuilder();
            for(int in=0; in<size; in++){
                word.append(str.charAt(i));
                i++;
            }
            list.add(word.toString());
        }

        return list;
    }
}
