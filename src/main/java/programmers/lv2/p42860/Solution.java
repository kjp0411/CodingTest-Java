package programmers.lv2.p42860;

// https://school.programmers.co.kr/learn/courses/30/lessons/42860

public class Solution {
    public int solution(String name) {
        int answer = 0;
        int length = name.length();
        int minMove = length - 1;

        for (int i = 0; i < length; i++) {
            char c = name.charAt(i);

            answer += Math.min(c - 'A', 'Z' - c + 1);

            int next = i + 1;

            while (next < length && name.charAt(next) == 'A') {
                next++;
            }

            int rightFirst = i * 2 + length - next;

            int leftFirst = (length - next) * 2 + i;

            minMove = Math.min(minMove, rightFirst);
            minMove = Math.min(minMove, leftFirst);
        }

        return answer + minMove;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        String name1 = "JEROEN";
        String name2 = "JAN";

        int result1 = solution.solution(name1);
        int result2 = solution.solution(name2);

        System.out.println(result1); // 56
        System.out.println(result2); // 23
    }
}