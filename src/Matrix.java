import java.util.Scanner;

public class Matrix implements IMatrix {
    private final int rows;
    private final int columns;
    private final double[][] matrix;

    private Matrix(int rows, int columns, String[] tokens) {
        this.rows = rows;
        this.columns = columns;
        this.matrix = new double[rows][columns];
        int currentNum = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = Double.parseDouble(tokens[currentNum]);
                currentNum++;
            }
        }
        System.out.println("Matrix created successfully!");
    }

    private Matrix(int rows, int columns, double[][] matrix) {
        this.rows = rows;
        this.columns = columns;
        this.matrix = matrix;
    }

    public static Matrix createMatrix(int rows, int columns) {
        System.out.println("Tell me " + rows * columns + " numbers you want to put into the matrix, use ; between each.");
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        String[] tokens = input.split(";");
        return new Matrix(rows, columns, tokens);
    }

    @Override
    public IMatrix getMatrix() {
        for (int i = 0; i < rows; i++) {
            System.out.print("( ");
            for (int j = 0; j < columns; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(")");
        }
        return this;
    }

    @Override
    public int getRows() {
        return rows;
    }

    @Override
    public int getColumns() {
        return columns;
    }

    @Override
    public double get(int row, int column) {
        return matrix[row][column];
    }

    @Override
    public IMatrix times(IMatrix matrix) { // Logic taken from https://www.youtube.com/watch?v=d3IePaGx088
        double[][] temp;

        if (columns != matrix.getRows()) {
            System.out.println("Can't multiply matrix with different sizes.");
            return null;
        } else {
            temp = new double[rows][matrix.getColumns()];

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < matrix.getColumns(); j++) {
                    temp[i][j] = 0; // Zero to start with the sum
                    for (int k = 0; k < columns; k++) {
                        temp[i][j] += this.matrix[i][k] * matrix.get(k, j);
                    }
                }
            }
        }
        return new Matrix(rows, matrix.getColumns(), temp);
    }

    @Override
    public IMatrix times(int scalar) {
        double[][] temp = new double[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                temp[i][j] = matrix[i][j] * scalar;
            }
        }
        return new Matrix(rows, columns, temp);
    }

    @Override
    public IMatrix add(IMatrix matrix) {
        double[][] temp = new double[rows][columns];

        if (rows != matrix.getRows() || columns != matrix.getColumns()) {
            System.out.println("Can't sum matrix with different sizes.");
            return null;
        } else {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    temp[i][j] = this.matrix[i][j] + matrix.get(i, j);
                }
            }
        }
        return new Matrix(rows, columns, temp);
    }

    @Override
    public IMatrix transpose() {
        double[][] temp = new double[columns][rows]; // Switch up rows and columns

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                temp[j][i] = matrix[i][j];
            }
        }
        return new Matrix(columns, rows, temp); // Switch up rows and columns
    }

    @Override
    public double determinant() { // I understand how to calculate the determinant of a simple 2x2 matrix, so I'll be implementing at least that.
        if (rows == 2 && columns == 2) {
            return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
        }
        System.out.println("Can't calculate the matrix's determinant!");
        return 0;
    }

    @Override
    public boolean isSquare() {
        return rows == columns;
    }

    @Override
    public boolean isDiagonal() {
        if (!isSquare()) return false;

        else {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    if (matrix[i][j] != 0 && i != j) return false;
                }
            }
        }
        return true;
    }

    @Override
    public Number getTrace() {
        if (!isSquare()) return null;

        double num = 0;
        for (int i = 0; i < rows; i++) {
            num += matrix[i][i];
        }
        return num;
    }
}
