package programmers.lv2.p160585;

// https://school.programmers.co.kr/learn/courses/30/lessons/160585

public class Solution {

    public int solution(String[] board) {
        int oCount = 0;
        int xCount = 0;

        for (String row : board) {
            for (int column = 0; column < 3; column++) {
                char mark = row.charAt(column);

                if (mark == 'O') {
                    oCount++;
                } else if (mark == 'X') {
                    xCount++;
                }
            }
        }

        if (oCount < xCount || oCount > xCount + 1) {
            return 0;
        }

        if (hasWinningLine(board, 'O') && oCount != xCount + 1) {
            return 0;
        }

        if (hasWinningLine(board, 'X') && oCount != xCount) {
            return 0;
        }

        return 1;
    }

    private boolean hasWinningLine(String[] board, char mark) {
        for (int index = 0; index < 3; index++) {
            boolean horizontal = board[index].charAt(0) == mark
                    && board[index].charAt(1) == mark
                    && board[index].charAt(2) == mark;

            boolean vertical = board[0].charAt(index) == mark
                    && board[1].charAt(index) == mark
                    && board[2].charAt(index) == mark;

            if (horizontal || vertical) {
                return true;
            }
        }

        boolean mainDiagonal = board[0].charAt(0) == mark
                && board[1].charAt(1) == mark
                && board[2].charAt(2) == mark;

        boolean otherDiagonal = board[0].charAt(2) == mark
                && board[1].charAt(1) == mark
                && board[2].charAt(0) == mark;

        return mainDiagonal || otherDiagonal;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        String[] board1 = {"O.X", ".O.", "..X"};
        String[] board2 = {"OOO", "...", "XXX"};
        String[] board3 = {"...", ".X.", "..."};
        String[] board4 = {"...", "...", "..."};


        int result1 = solution.solution(board1);
        int result2 = solution.solution(board2);
        int result3 = solution.solution(board3);
        int result4 = solution.solution(board4);

        System.out.println(result1); // 1
        System.out.println(result2); // 0
        System.out.println(result3); // 0
        System.out.println(result4); // 1
    }
}