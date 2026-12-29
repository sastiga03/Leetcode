class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int[] temp = new int[nums.length];
        Arrays.fill(temp, -1);
        for (int i = 0; i < nums.length; i++) {
            while (!st.isEmpty() && nums[i] > nums[st.peek()]) {
                temp[st.pop()] = nums[i];
            }
            st.push(i);
        }
        for (int i = 0; i < nums.length; i++) {
            while (!st.isEmpty() && nums[i] > nums[st.peek()]) {
                temp[st.pop()] = nums[i];
            }
        }
        return temp;
    }
}