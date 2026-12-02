class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        
        Stack<Integer> stack  = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int current : nums2) {

            while (!stack.isEmpty() && current > stack.peek()) {
                int popped = stack.pop();
                map.put(popped, current);
            }

            stack.push(current);
        }

        while (!stack.isEmpty()) {
            map.put(stack.pop(), -1);
        }

        int[] ans = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            ans[i] = map.get(nums1[i]);
        }

        return ans;
    }
}