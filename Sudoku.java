
public class Sudoku {

    private static final int tamano = 9;

    private int[][] tablero = {
        {5, 3, 0, 0, 7, 0, 0, 0, 0},
        {6, 0, 0, 1, 9, 5, 0, 0, 0},
        {0, 9, 8, 0, 0, 0, 0, 6, 0},
        {8, 0, 0, 0, 6, 0, 0, 0, 3},
        {4, 0, 0, 8, 0, 3, 0, 0, 1},
        {7, 0, 0, 0, 2, 0, 0, 0, 6},
        {0, 6, 0, 0, 0, 0, 2, 8, 0},
        {0, 0, 0, 4, 1, 9, 0, 0, 5},
        {0, 0, 0, 0, 8, 0, 0, 7, 9}
    };

    public Sudoku() {

    }

    public boolean resolverSudoku() {
        return resolver(0, 0);
    }

    private boolean resolver(int fila, int columna) {
        boolean resultado;
        if (fila == tamano) {
            resultado = true;
        } else {
            int siguienteFila = (columna == tamano - 1) ? fila + 1 : fila;
            int siguienteColumna = (columna == tamano - 1) ? 0 : columna + 1;

            if (tablero[fila][columna] != 0) {
                resultado = resolver(siguienteFila, siguienteColumna);
            } else {
                resultado = probarNumeros(fila, columna, 1, siguienteFila, siguienteColumna);
            }
        }
        return resultado;
    }

    private boolean probarNumeros(int fila, int columna, int num, int sigFila, int sigColumna) {
        boolean resultado;

        if (num > 9) {
            resultado = false;
        } else {
            if (esValido(fila, columna, num)) {
                tablero[fila][columna] = num;
                boolean solucionEncontrada = resolver(sigFila, sigColumna);

                if (solucionEncontrada) {
                    resultado = true;
                } else {
                    tablero[fila][columna] = 0; // Backtracking
                    resultado = probarNumeros(fila, columna, num + 1, sigFila, sigColumna);
                }
            } else {
                resultado = probarNumeros(fila, columna, num + 1, sigFila, sigColumna);
            }
        }

        return resultado;
    }

    private boolean esValido(int fila, int columna, int num) {
        boolean resultado;

        if (validarFila(fila, num, 0)) {
            if (validarColumna(columna, num, 0)) {
                resultado = validarCuadricula(fila, columna, num);

            } else {
                resultado = false;
            }
        } else {
            resultado = false;
        }

        return resultado;
    }

    private boolean validarFila(int fila, int num, int col) {
        boolean resultado;
        if (col >= tamano) {
            resultado = true;
        } else {
            if (tablero[fila][col] == num) {
                resultado = false;
            } else {
                resultado = validarFila(fila, num, col + 1);
            }
        }
        return resultado;
    }

    private boolean validarColumna(int columna, int num, int fila) {
        boolean resultado;
        if (fila >= tamano) {
            resultado = true;
        } else {
            if (tablero[fila][columna] == num) {
                resultado = false;
            } else {
                resultado = validarColumna(columna, num, fila + 1);
            }
        }
        return resultado;

    }

    private boolean validarCuadricula(int fila, int columna, int num) {
        int inicioFila = (fila / 3) * 3;
        int inicioColumna = (columna / 3) * 3;
        return validarCuadriculaRecursivo(inicioFila, inicioColumna, num, 0);
    }

    private boolean validarCuadriculaRecursivo(int inicioF, int inicioC, int num, int pos) {
        boolean resultado;

        if (pos >= 9) {
            resultado = true;
        } else {
            int f = inicioF + (pos / 3);
            int c = inicioC + (pos % 3);

            if (tablero[f][c] == num) {
                resultado = false;
            } else {
                resultado = validarCuadriculaRecursivo(inicioF, inicioC, num, pos + 1);
            }
        }

        return resultado;
    }

    public void imprimir() {
        imprimirRecursivo(0, 0);
    }

    private void imprimirRecursivo(int i, int j) {
        if (i < tamano) {
            if (j == 0) {
                if (i % 3 == 0 && i != 0) {
                    System.out.println("------+-------+------");
                }
            }

            if (j < tamano) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print(tablero[i][j] + " ");
                imprimirRecursivo(i, j + 1);
            } else {
                System.out.println();
                imprimirRecursivo(i + 1, 0);
            }
        }
    }

    public static void main(String[] args) {
        Sudoku sudoku = new Sudoku();

        System.out.println("Tablero inicial");
        sudoku.imprimir();

        boolean resuelto = sudoku.resolverSudoku();

        if (resuelto) {
            System.out.println("\nSolucion encontrada!\n");
            sudoku.imprimir();
        } else {
            System.out.println("No hay solucion");
        }
    }

}
