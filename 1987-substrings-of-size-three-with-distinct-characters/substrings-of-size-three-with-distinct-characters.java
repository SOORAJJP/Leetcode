class Solution {
    public int countGoodSubstrings(String s) {
        Set<Character> hs=new HashSet<>();
        int k=3;
        int i=0;
        int cn=0;
        while((k<s.length() || i<s.length()) && i+k<=s.length()){
            String c=s.substring(i,i+k);
            boolean isUnique = c.chars().distinct().count() == c.length();
            if(isUnique==true) cn++;

            i++;

        }
        return cn;
    }
}