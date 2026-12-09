package programmers.lv2.p42890;

// https://school.programmers.co.kr/learn/courses/30/lessons/42890

import java.util.*;

public class Solution {

    public int solution(String[][] relation) {
        int columns = relation[0].length;

        List<Integer> candidateKeys = new ArrayList<>();

        for (int mask = 1; mask < (1 << columns); mask++) {
            if (!isMinimal(mask, candidateKeys)) {
                continue;
            }

            if (isUnique(mask, relation)) {
                candidateKeys.add(mask);
            }
        }

        return candidateKeys.size();
    }

    private boolean isMinimal(int mask, List<Integer> candidateKeys) {
        for (int key : candidateKeys) {
            if ((mask & key) == key) {
                return false;
            }
        }

        return true;
    }

    private boolean isUnique(int mask, String[][] relation) {
        Set<String> uniqueRows = new HashSet<>();

        for (String[] row : relation) {
            StringBuilder combination = new StringBuilder();

            for (int column = 0; column < row.length; column++) {
                if ((mask & (1 << column)) != 0) {
                    combination.append(row[column]).append("|");
                }
            }

            if (!uniqueRows.add(combination.toString())) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        String[][] relation = {
                {"100", "ryan", "music", "2"},
                {"200", "apeach", "math", "2"},
                {"300", "tube", "computer", "3"},
                {"400", "con", "computer", "4"},
                {"500", "muzi", "music", "3"},
                {"600", "apeach", "music", "2"}
        };

        int result = solution.solution(relation);

        System.out.println(result);
    }
}