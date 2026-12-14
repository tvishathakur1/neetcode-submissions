class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();

        for(Character c:s.toCharArray()){
            if(Character.isLetter(c) || Character.isDigit(c)){
                sb.append(Character.toLowerCase(c));
                // System.out.println("Appending- "+Character.toLowerCase(c));
            }
        }

        System.out.println("Word formed: "+sb);

        // StringBuilder str = sb;
        // StringBuilder rev = sb.reverse();
        // System.out.println("Reverse formed: "+rev);
        // System.out.println("Word again: "+sb);
        // System.out.println(str.toString()+" "+rev.toString());

        return sb.toString().equals(sb.reverse().toString());
    }
}
