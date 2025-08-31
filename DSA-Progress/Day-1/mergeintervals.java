//Striver SDE SHEET
//🔗 LeetCode 56 – Merge Intervals


import java.util.*;
class Solution {
    public int[][] merge(int[][] intervals) {
        //if it is empty then the first one is placed into merged list
        if (intervals == null || intervals.length == 0) return new int[0][];
        //we are sorting the array based on the starting index of each interval
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
       
        List<int[]> merged = new ArrayList<>();
        int[] current = intervals[0];   //current array to store the current interval in merged list
        merged.add(current); 

        for (int i = 1; i < intervals.length; i++) {
            int[] next = intervals[i];     //next array to compare with others
            if (next[0] <= current[1]) {  //if the starting index of next interval is less than or equal to the ending index of current interval
                //we merge the two intervals by updating the ending index of current interval to the maximum ending index of both intervals
                current[1] = Math.max(current[1], next[1]);
            } else {
                current = next;  //if they do not overlap, we move to the next interval and add it to the merged list
                merged.add(current);   
            }
        }
        return merged.toArray(new int[merged.size()][]); //convert the list to an array and return it
    }
}