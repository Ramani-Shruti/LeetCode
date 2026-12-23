class Solution {
    public int longestSubarray(int[] nums, int limit) {

        Deque<Integer> maxDeque = new ArrayDeque<>();
        Deque<Integer> minDeque = new ArrayDeque<>();

        int low = 0;
        int maxLength = 0;

        for (int right = 0; right < nums.length; right++) {

            // Maintain maximum deque
            while (!maxDeque.isEmpty() &&
                   nums[maxDeque.peekLast()] < nums[right]) {
                maxDeque.pollLast();
            }

            maxDeque.offerLast(right);

            // Maintain minimum deque
            while (!minDeque.isEmpty() &&
                   nums[minDeque.peekLast()] > nums[right]) {
                minDeque.pollLast();
            }

            minDeque.offerLast(right);

            // Validate window
            while (nums[maxDeque.peekFirst()] -
                   nums[minDeque.peekFirst()] > limit) {

                low++;

                // Remove expired indices
                if (maxDeque.peekFirst() < low) {
                    maxDeque.pollFirst();
                }

                if (minDeque.peekFirst() < low) {
                    minDeque.pollFirst();
                }
            }

            maxLength = Math.max(maxLength, right - low + 1);
        }

        return maxLength;
    }
}