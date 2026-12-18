class Solution {
    public String toggleCase(String s) {
        // code here
        if (s == null || s.isEmpty()) return s;

                char[] chars = s.toCharArray();

                for (int i = 0; i < chars.length; i++) {
                    if (Character.isLetter(chars[i])) {
                        chars[i] ^= 32; 
                    }
                }

                return new String(chars);
    }
}
