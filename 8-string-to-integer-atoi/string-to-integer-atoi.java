class Solution {
    public int myAtoi(String s) {
        String t = s.trim();
        long n = 0;
        int z = 0;
        int p = 0;
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (c == '-' && i == 0) {
                z = 1;
                continue;
            } else if (c == '+' && i == 0) {
                continue;
            } else if (Character.isDigit(c)) {
                p++;
                n = n * 10 + c - '0';
                if (z == 1 && n > 2147483648L) {
                    return Integer.MIN_VALUE;
                } else if (z == 0 && n > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }

            } else if (!Character.isDigit(c)) {
                break;
            }
        }
        if (z == 1) {
            n = n * -1;
        }
        return (int) n;

    }
}