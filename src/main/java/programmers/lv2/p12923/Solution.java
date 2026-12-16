package programmers.lv2.p12923;

// https://school.programmers.co.kr/learn/courses/30/lessons/12923

import java.util.Arrays;

public class Solution {
    private static final long MAX_BLOCK = 10_000_000L;

    public int[] solution(long begin, long end) {
        int size = (int) (end - begin + 1);
        int[] answer = new int[size];

        for (long i = begin; i <= end; i++) {
            answer[(int) (i - begin)] = getBlockNumber(i);
        }

        return answer;
    }

    private int getBlockNumber(long x) {
        if (x == 1L) {
            return 0;
        }

        long candidate = 1L;
        for (long d = 2L; d * d <= x; d++) {
            if (x % d == 0L) {
                long quotient = x / d;
                if (quotient <= MAX_BLOCK) {
                    return (int) quotient;
                }
                if (d <= MAX_BLOCK) {
                    candidate = Math.max(candidate, d);
                }
            }
        }

        return (int) candidate;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        int begin = 1;
        int end = 10;

        int[] result = solution.solution(begin, end);

        System.out.println(Arrays.toString(result)); // [0, 1, 1, 2, 1, 3, 1, 4, 3, 5]
    }
}