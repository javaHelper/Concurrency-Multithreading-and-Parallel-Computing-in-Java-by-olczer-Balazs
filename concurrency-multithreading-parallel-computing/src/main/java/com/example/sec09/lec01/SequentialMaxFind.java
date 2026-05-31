package com.example.sec09.lec01;

public class SequentialMaxFind {
    public long sequentialMaxFinding(long[] nums, int highIndex) {
        long max = nums[0];

        for (int i = 0; i < highIndex; ++i) {
            if (nums[i] > max)
                max = nums[i];
        }
        return max;
    }
}
