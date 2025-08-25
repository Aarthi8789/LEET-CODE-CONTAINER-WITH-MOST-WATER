class Solution {
    public int maxArea(int[] height) {
        int left = 0;                  // start pointer
        int right = height.length - 1; // end pointer
        int maxArea = 0;

        while (left < right) {
            // Calculate width
            int width = right - left;

            // Minimum height between left & right
            int h = Math.min(height[left], height[right]);

            // Calculate area
            int area = h * width;

            // Update maxArea
            maxArea = Math.max(maxArea, area);

            // Move the smaller pointer
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }
}
