
public class ProblemaMochila {

    private int pesoMax = 10;
    private int[] valores = {3, 5, 2, 1, 6, 9};
    private int[] pesos = {4, 2, 8, 3, 5, 7};

    public ProblemaMochila() {
    }

    public int llenarMochila(int valorAcumulado, int pesoAcumulado, boolean[] seIncluye, int cursor) {
        int resultado;
        //caso base si ya reviso todos los objetos
        if (cursor >= valores.length) {
            resultado = (pesoAcumulado <= pesoMax) ? valorAcumulado : 0;

        } else if (pesoAcumulado > pesoMax) {
            resultado = 0;
        } else {
            //opcion 1 no incluye el objeto actual

            int valorSinIncluir = llenarMochila(valorAcumulado, pesoAcumulado, seIncluye, cursor + 1);

            seIncluye[cursor] = true;
            int valorConIncluir = llenarMochila(valorAcumulado + valores[cursor], pesoAcumulado + pesos[cursor], seIncluye, cursor + 1);
            seIncluye[cursor] = false; //backtracking
            //devuelve el maximo entre ambas opciones
            resultado = (valorSinIncluir > valorConIncluir) ? valorSinIncluir : valorConIncluir;

        }
        return resultado;
    }

    public static void main(String args[]) {
        ProblemaMochila problema = new ProblemaMochila();
        boolean[] seIncluye = new boolean[6];

        int resultado = problema.llenarMochila(0, 0, seIncluye, 0);

        System.out.println("Valor maximo: " + resultado);

    }

}
