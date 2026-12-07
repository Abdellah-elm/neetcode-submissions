class Solution {
    public int maxArea(int[] heights) {

        int i = 0;
        int j = heights.length - 1;
        int max = 0;
        int m = 0;

        while (i < j) {

            m = (j - i) * Math.min(heights[i], heights[j]);

            if (heights[i] < heights[j])
                i++;
            else
                j--;

            if (m > max)
                max = m;
        }
        return max;
    }
}