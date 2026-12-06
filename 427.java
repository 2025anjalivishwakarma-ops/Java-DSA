/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/
class Solution {
    public Node construct(int[][] grid) {
        return solve(grid, 0, 0, grid.length);
    }

    private Node solve(int[][] grid, int r, int c, int size) {

        // Check whether all elements are same
        int value = grid[r][c];
        boolean same = true;

        for (int i = r; i < r + size; i++) {
            for (int j = c; j < c + size; j++) {
                if (grid[i][j] != value) {
                    same = false;
                    break;
                }
            }
        }

        // If all elements are same
        if (same) {
            return new Node(value == 1, true);
        }

        // Divide into four quadrants
        int half = size / 2;

        Node root = new Node(true, false);

        root.topLeft = solve(grid, r, c, half);

        root.topRight = solve(grid, r, c + half, half);

        root.bottomLeft = solve(grid, r + half, c, half);

        root.bottomRight = solve(grid, r + half, c + half, half);

        return root;
    }
}

    