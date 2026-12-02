class Solution {
    public boolean wordPattern(String pattern, String s) {
        Map<String, Character> map = new HashMap<>();
        Set<Character> set = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        int pos = 0;
        for(int i=0; i<=s.length(); i++){
            if(i<s.length() && s.charAt(i) != ' '){
                sb.append(s.charAt(i));
            }
            else {
                if(pos >= pattern.length()) return false;
                String str = sb.toString();
                char ch = pattern.charAt(pos);
                if(map.containsKey(str)){
                    if(map.get(str) != ch) return false; 
                } else{
                    if(set.contains(ch)) return false;
                    map.put(str, ch);
                    set.add(ch);
                }
                pos++;
                sb.setLength(0);
            }
        }
        return pos == pattern.length();
    }
}