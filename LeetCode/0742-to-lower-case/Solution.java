class Solution {
    public String toLowerCase(String s) {
        String q = "";
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) q += Character.toLowerCase(c);
            else q += c;
        }
        return q;
    }
}