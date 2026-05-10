package com.example.macquarie;

import java.util.Arrays;
import java.util.Comparator;

public class MergeIntervals {
    //[[1,6], [8,10], [15,18]]

    public static int[][] mergeIntervals(int[][] intervals){

        if(intervals == null || intervals.length == 0 ){
            return intervals;
        }
        //Sort the intervals
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        //initialize result with current

        //check if overlap exists
        //create new interval with last [0], current[1]
        //add to result

        //else
        //add current to result

return intervals;
    }
}
