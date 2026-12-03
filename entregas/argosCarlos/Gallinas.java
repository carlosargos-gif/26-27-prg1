
import java.util.Scanner;

public class Gallinas {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[][] mundo = {
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 1, 4, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1 },
                { 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1 },
                { 1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }
        };

        String[] mosaicos = { " . ", "[#]", "^Y^", "~~~", "(U)" };

        int filaCampesino = 7;
        int columnaCampesino = 11;

        int[][] gallinas = {
                { 3, 4 },
                { 1, 19 },
                { 10, 2 },
                { 12, 15 },
                { 9, 15 }
        };

        final int NUM_GALLINAS = 5;

        int capturadas = 0;
        int turno = 0;
        char tecla;

        int filaBoca1 = -1;
        int columnaBoca1 = -1;
        int filaBoca2 = -1;
        int columnaBoca2 = -1;

        for (int f = 0; f < mundo.length; f++) {
            for (int c = 0; c < mundo[f].length; c++) {

                if (mundo[f][c] == 4) {

                    if (filaBoca1 == -1) {
                        filaBoca1 = f;
                        columnaBoca1 = c;
                    } else {
                        filaBoca2 = f;
                        columnaBoca2 = c;
                    }
                }
            }
        }

        do {

            limpiarPantalla();

            dibujarMundo(mundo, mosaicos, filaCampesino,
                    columnaCampesino, gallinas);

            System.out.println("Turno " + turno
                    + " | Gallinas capturadas: "
                    + capturadas + "/" + NUM_GALLINAS);

            System.out.print("WASD (Q para salir) > ");

            tecla = teclado.next().toUpperCase().charAt(0);

            if (tecla != 'Q') {

                int nuevaFila = filaCampesino;
                int nuevaColumna = columnaCampesino;

                if (tecla == 'W') {
                    nuevaFila--;
                } else if (tecla == 'S') {
                    nuevaFila++;
                } else if (tecla == 'A') {
                    nuevaColumna--;
                } else if (tecla == 'D') {
                    nuevaColumna++;
                }

                if (mundo[nuevaFila][nuevaColumna] == 0
                        || mundo[nuevaFila][nuevaColumna] == 4) {

                    filaCampesino = nuevaFila;
                    columnaCampesino = nuevaColumna;
                }

                for (int i = 0; i < gallinas.length; i++) {

                    if (gallinas[i][0] == filaCampesino
                            && gallinas[i][1] == columnaCampesino) {

                        gallinas[i][0] = -1;
                        gallinas[i][1] = -1;

                        capturadas++;
                    }
                }

                for (int i = 0; i < gallinas.length; i++) {

                    if (gallinas[i][0] != -1) {

                        int movimiento = (int) (Math.random() * 5);

                        int filaNueva = gallinas[i][0];
                        int columnaNueva = gallinas[i][1];

                        if (movimiento == 0) {
                            filaNueva--;
                        } else if (movimiento == 1) {
                            filaNueva++;
                        } else if (movimiento == 2) {
                            columnaNueva--;
                        } else if (movimiento == 3) {
                            columnaNueva++;
                        }

                        if (mundo[filaNueva][columnaNueva] == 0
                                || mundo[filaNueva][columnaNueva] == 3
                                || mundo[filaNueva][columnaNueva] == 4) {

                            boolean ocupada = false;

                            if (filaNueva == filaCampesino
                                    && columnaNueva == columnaCampesino) {
                                ocupada = true;
                            }

                            for (int j = 0; j < gallinas.length; j++) {

                                if (j != i && gallinas[j][0] == filaNueva
                                        && gallinas[j][1] == columnaNueva) {
                                    ocupada = true;
                                }
                            }

                            if (!ocupada) {

                                gallinas[i][0] = filaNueva;
                                gallinas[i][1] = columnaNueva;

                                if (mundo[filaNueva][columnaNueva] == 4) {

                                    int destinoFila;
                                    int destinoColumna;

                                    if (filaNueva == filaBoca1
                                            && columnaNueva == columnaBoca1) {

                                        destinoFila = filaBoca2;
                                        destinoColumna = columnaBoca2;

                                    } else {

                                        destinoFila = filaBoca1;
                                        destinoColumna = columnaBoca1;
                                    }

                                    boolean salidaOcupada = false;

                                    if (destinoFila == filaCampesino
                                            && destinoColumna == columnaCampesino) {
                                        salidaOcupada = true;
                                    }

                                    for (int j = 0; j < gallinas.length; j++) {

                                        if (j != i
                                                && gallinas[j][0] == destinoFila
                                                && gallinas[j][1] == destinoColumna) {
                                            salidaOcupada = true;
                                        }
                                    }

                                    if (!salidaOcupada) {
                                        gallinas[i][0] = destinoFila;
                                        gallinas[i][1] = destinoColumna;
                                    }
                                }
                            }
                        }
                    }
                }

                turno++;
            }

        } while (tecla != 'Q' && capturadas < NUM_GALLINAS);

        limpiarPantalla();

        dibujarMundo(mundo, mosaicos, filaCampesino,
                columnaCampesino, gallinas);

        if (capturadas == NUM_GALLINAS) {
            System.out.println("Todas las gallinas capturadas en "
                    + turno + " turnos.");
        } else {
            System.out.println("Partida abandonada.");
        }

        teclado.close();
    }

    static void dibujarMundo(int[][] mundo, String[] mosaicos,
            int filaCampesino, int columnaCampesino, int[][] gallinas) {

        for (int f = 0; f < mundo.length; f++) {

            for (int c = 0; c < mundo[f].length; c++) {

                boolean dibujado = false;

                if (f == filaCampesino && c == columnaCampesino) {

                    System.out.print("_O_");
                    dibujado = true;
                }

                for (int i = 0; i < gallinas.length; i++) {

                    if (gallinas[i][0] == f && gallinas[i][1] == c) {

                        System.out.print(" G ");
                        dibujado = true;
                    }
                }

                if (!dibujado) {
                    System.out.print(mosaicos[mundo[f][c]]);
                }
            }

            System.out.println();
        }
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
