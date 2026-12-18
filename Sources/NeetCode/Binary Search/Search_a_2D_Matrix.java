public class Search_a_2D_Matrix {
    public static void main(String[] args) {
        int[][] matrix = new int[][] { { 1, 3, 5, 7 }, { 10, 11, 16, 20 }, { 23, 30, 34, 60 } };
        int target = 34;

        System.out.println(searchMatrix(matrix, target));
        System.out.println(searchMatrixSimulation(matrix, target));
        System.out.println(searchMatrixBinarySearch(matrix, target));
    }

    // YT Video - https://www.youtube.com/watch?v=NYk3IuJinuc

    // brute force approach - O(m*n)
    // iterate over the matrix and try to find the element.
    public static boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0) {
            return false;
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == target) {
                    return true;
                }
            }
        }

        return false;
    }

    // called the staircase approach
    // as given in problem, try to simulate the solution.
    // Intuition based, if the target is greater than the current element, then we
    // should move in the right direction means move the row pointer up
    // else we should move in the left direction means move the col pointer down
    public static boolean searchMatrixSimulation(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0) {
            return false;
        }

        int row = 0, col = matrix.length - 1;
        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] > target) {
                col--;
            } else if (matrix[row][col] < target) {
                row++;
            } else {
                return true;
            }
        }

        return false;
    }

    // Binary Search on 2D Matrix.
    // V Imp - If you convery any 1D array index to 2D Array index then use this
    // formula :-
    // 1D Index = x, then in 2D it will be - row = x / cols, col = x % cols
    // then from there its simple binary search, as the matrix given in question
    // is proper sorted form if you try to read it like a 1D array.
    public static boolean searchMatrixBinarySearch(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0) {
            return false;
        }

        // imp line as col value is not matrix.lenth - 1
        // its matrix.length * matrix[0].length - 1 becuse we are converting 2D
        // matrix into 1D array conceptually.
        int row = 0, col = matrix.length * matrix[0].length - 1;
        while (row <= col) {
            int mid = row + (col - row) / 2;
            int realRow = mid / matrix[0].length;
            int realCol = mid % matrix[0].length;

            if (matrix[realRow][realCol] > target) {
                col = mid - 1;
            } else if (matrix[realRow][realCol] < target) {
                row = mid + 1;
            } else {
                return true;
            }
        }

        return false;
    }
}
