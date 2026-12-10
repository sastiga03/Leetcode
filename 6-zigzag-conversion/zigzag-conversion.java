class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        char[][] arr = new char[numRows][s.length()];

        int row = 0;
        int col = 0;
        boolean down = true;

        for (int i = 0; i < s.length(); i++) {

            arr[row][col] = s.charAt(i);

            if (down) {
                row++;
            } else {
                row--;
                col++;
            }

            if (row == numRows - 1) {
                down = false;
            }

            if (row == 0) {
                down = true;
            }
        }

        String ans = "";

        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < s.length(); j++) {
                if (arr[i][j] != '\0') {
                    ans += arr[i][j];
                }
            }
        }

        return ans;
    }
}