class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[] row = new int[m];
        int[] col = new int[n];
        Arrays.fill(row, Integer.MAX_VALUE);
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (row[i] > matrix[i][j]) {
                    row[i] = matrix[i][j];
                }
                if (col[j] < matrix[i][j]) {
                    col[j] = matrix[i][j];
                }
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == row[i] && matrix[i][j] == col[j]) {
                    list.add(matrix[i][j]);
                }
            }
        }
        return list;
    }
}