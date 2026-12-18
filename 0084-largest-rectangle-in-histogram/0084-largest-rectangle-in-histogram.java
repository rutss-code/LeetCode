import java.util.*;
class Solution {
    public int largestRectangleArea(int[] heights) {
        int nsl[] = new int[heights.length];
        int nsr[] = new int[heights.length];

        //next smaller left
        Stack<Integer> s = new Stack<>();
        for(int i = 0; i < heights.length; i++){
            while(!s.isEmpty() && heights[s.peek()] >= heights[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i] = -1;
            }else{
                nsl[i] = s.peek();
            }
            s.push(i);
        }
        //next smaller right
        s = new Stack<>();
        for(int i = heights.length-1; i >= 0; i--){
            while(!s.isEmpty() && heights[s.peek()] >= heights[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i] = heights.length;
            }else{
                nsr[i] = s.peek();
            }
            s.push(i);
        }

        //current Area
        int currArea;
        int maxArea = Integer.MIN_VALUE;
        for(int i = 0; i < heights.length; i++){
            currArea = heights[i] * (nsr[i] - nsl[i] - 1);
            maxArea = Math.max(maxArea, currArea);
            
        }
        return maxArea;
    }
}