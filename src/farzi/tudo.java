package farzi;

class Trial {
    public static void main(String[] args) {
        Trial obj = new Trial();
        System.out.println(obj.champagneTower(100000009, 33, 17));
    }
    public double champagneTower(int poured, int query_row, int query_glass) {
        double[][] matrix = new double[101][101];
        matrix[0][0] = poured;
        for(int r = 0; r <= query_row; r++) {
            for(int c = 0; c <= r; c++) {
                if(matrix[r][c] > 1) {
                    double rem = (matrix[r][c] - 1) / 2;
                    matrix[r + 1][c] += rem;
                    matrix[r + 1][c + 1] += rem;
                }
            }
        }
        return matrix[query_row][query_glass];
    }
}