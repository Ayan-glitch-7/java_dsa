package _01lectures._12recursion._10recursion;

public class Maze_with_obstacles {
    public static void main(String[] args) {
        boolean[][] board = {
                { true, true, true },
                { true, false, true },
                { true, true, true }
        };

        pathObstacle("", board, 0, 0);
    }

    static void pathObstacle(String p, boolean[][] maze, int r, int c) {
        // base case
        if (r == maze.length - 1 && c == maze[0].length - 1) {
            System.out.println(p);
            return;
        }

        if (!maze[r][c]) {
            return;
        }

        if (r < maze.length - 1) {
            pathObstacle(p + 'D', maze, r + 1, c);
        }

        if (c < maze[0].length - 1) {
            pathObstacle(p + 'R', maze, r, c + 1);
        }
    }
}
