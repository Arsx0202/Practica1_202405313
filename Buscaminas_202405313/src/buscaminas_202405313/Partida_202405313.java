
package buscaminas_202405313;
import java.util.Scanner;


/**
 *
 * @author celad
 */
public class Partida_202405313 {
    
    
    //Metodo principal en donde se manaje la logica dle juego
    public static void jugarPartida(Scanner sc, int n, int totMinas) {
        char[][] vis = Tablero_202405313.crearVisible(n);
        boolean[][] mina = Tablero_202405313.crearMinas(n, totMinas);
        int destapadas = 0;
        int meta = (n * n) - totMinas;

        
        while (true) {
            Tablero_202405313.imprimirTablero(vis);
            System.out.println("Acciones: [V] Voltear | [R] Reiniciar | [S] Salir");
            System.out.print("Elige una opción: ");
            String op = sc.nextLine().trim().toUpperCase();

            if (op.equals("S")) {
                System.out.println("Saliendo al menu principal...");
                break;
            } else if (op.equals("R")) {
                System.out.println("Reiniciando partida...");
                vis = Tablero_202405313.crearVisible(n);
                mina = Tablero_202405313.crearMinas(n, totMinas);
                destapadas = 0;
            } else if (op.equals("V")) {
                int[] coord = leerCoordenada(sc, vis);
                int f = coord[0];
                int c = coord[1];

                if (!confirmar(sc, f + 1, c + 1)) {
                    System.out.println("Jugada cancelada");
                    continue;
                }

                boolean sigueVivo = Tablero_202405313.voltear(mina, vis, f, c);

                if (!sigueVivo) {
                    revelarMinas(mina, vis);
                    Tablero_202405313.imprimirTablero(vis);
                    System.out.println("¡BOOM! Fuiste DETONADO 7u7");
                    break;
                }

                destapadas++;
                if (destapadas == meta) {
                    Tablero_202405313.imprimirTablero(vis);
                    System.out.println("NO detonaron ¡Felicidades!... creo");
                    break;
                }
            } else {
                System.out.println("Opcion invalida. Ingresa V, R o S");
            }
        }
    }

    private static int[] leerCoordenada(Scanner sc, char[][] vis) {
        int n = vis.length;

        while (true) {
            System.out.print("Ingresa coordenada (Fila,Columna del 1 al " + n);
            String linea = sc.nextLine().trim();
            String[] partes = linea.split(",");

            if (partes.length != 2) {
                System.out.println("Formato invalido. Usa Fila,Columna (ejemplo: 1,2)");
                continue;
            }

            try {
                int fila1 = Integer.parseInt(partes[0].trim());
                int col1 = Integer.parseInt(partes[1].trim());

                if (fila1 < 1 || fila1 > n || col1 < 1 || col1 > n) {
                    System.out.println("Coordenada fuera de rango. Debe estar entre 1 y " + n);
                    continue;
                }

                int f = fila1 - 1;
                int c = col1 - 1;

                if (vis[f][c] != 'X') {
                    System.out.println("Esa casilla ya fue volteada. Elige otra");
                    continue;
                }

                return new int[]{f, c};
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar numeros enteros validos");
            }
        }
    }

    private static boolean confirmar(Scanner sc, int fila1, int col1) {
        while (true) {
            System.out.print("¿Confirmas voltear (" + fila1 + "," + col1 + ")? [Y/N]: ");
            String resp = sc.nextLine().trim().toUpperCase();

            if (resp.equals("Y")) {
                return true;
            } else if (resp.equals("N")) {
                return false;
            } else {
                System.out.println("Responde únicamente con Y o N");
            }
        }
    }

    private static void revelarMinas(boolean[][] mina, char[][] vis) {
        int n = mina.length;
        for (int f = 0; f < n; f++) {
            for (int c = 0; c < n; c++) {
                if (mina[f][c]) {
                    vis[f][c] = '*';
                }
            }
        }
    }
}
