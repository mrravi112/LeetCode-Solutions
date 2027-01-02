class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int se = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                int n = ch - '0';

                if (n > max) {
                    se = max;
                    max = n;
                } 
                else if (n < max && n > se) {
                    se = n;
                }
            }
        }

        return se;
    }
}