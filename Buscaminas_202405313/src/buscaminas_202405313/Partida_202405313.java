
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

        //bucle para definir que accion tomar
        while (true) {
            Tablero_202405313.imprimirTablero(vis);
            System.out.println("Acciones: [V] Voltear | [R] Reiniciar | [S] Salir");
            System.out.print("Elige una opción: ");
            String op = sc.nextLine().trim().toUpperCase();
            
            
            if (op.equals("S")) {
                System.out.println("Saliendo al menu principal...");
                break;//Rompe el bucle y regresa al menu
            } else if (op.equals("R")) {
                System.out.println("Reiniciando partida...");
                vis = Tablero_202405313.crearVisible(n);
                mina = Tablero_202405313.crearMinas(n, totMinas);
                destapadas = 0; //Dibuja nuevamente el tablero, crea nuevas minas y regresa a 0 el contador de despatadas
            } else if (op.equals("V")) {
                int[] coord = leerCoordenada(sc, vis);
                int f = coord[0];
                int c = coord[1]; //Toma las coordenadas y las guarda

                //Muestra las coordenas y espera ola confirmacion Y/N
                if (!confirmar(sc, f + 1, c + 1)) {
                    System.out.println("Jugada cancelada");
                    continue;
                }
                //Revisa si la casilla esta libre o hay una mina
                boolean sigueVivo = Tablero_202405313.voltear(mina, vis, f, c);

                if (!sigueVivo) {
                    revelarMinas(mina, vis);
                    Tablero_202405313.imprimirTablero(vis);
                    System.out.println("¡BOOM! Fuiste DETONADO 7u7");
                    break; //Encuentra si hay mina, imprime el tablero y termina la partida
                }

                destapadas++;
                if (destapadas == meta) {
                    Tablero_202405313.imprimirTablero(vis);
                    System.out.println("NO detonaron ¡Felicidades!... creo");
                    break;//Encuentra si todas las casillas disponibles fueron volteadas(destapadas), imprime el tablero y se gana la partida
                }
            } else {
                System.out.println("Opcion invalida. Ingresa V, R o S");
            }
        }
    }
    //Metodo para leer la coordenas 
    private static int[] leerCoordenada(Scanner sc, char[][] vis) {
        int n = vis.length;
        //Bucle para validar que todo este coorrecto
        while (true) {
            System.out.print("Ingresa coordenada (Fila,Columna del 1 al " + n);
            String linea = sc.nextLine().trim();
            String[] partes = linea.split(",");
            //Pide 2 numeros sepearaos por ua coma. Ingresa los dos numeros por separado a un arrelgo.
            if (partes.length != 2) {
                System.out.println("Formato invalido. Usa Fila,Columna (ejemplo: 1,2)");
                continue;//verifica si hay dos elementos en el arreglo
            }

            try {
                int fila1 = Integer.parseInt(partes[0].trim());
                int col1 = Integer.parseInt(partes[1].trim());
                //Extrae los numeros del arreglo
                if (fila1 < 1 || fila1 > n || col1 < 1 || col1 > n) {
                    System.out.println("Coordenada fuera de rango. Debe estar entre 1 y " + n);
                    continue;//Si los numeros estan fuera del rango, regresa al inicio del bucle
                }
                //Toma los numeros y los transforma en coordenas empezando desde 0
                int f = fila1 - 1;
                int c = col1 - 1;

                if (vis[f][c] != 'X') {
                    System.out.println("Esa casilla ya fue volteada. Elige otra");
                    continue;// Si la casilla muestra un numero, entonces regresa al inicio del bucle
                }
                //Si todo se cumple crea un nuveo arreglo, con los numeros tranformados en coordenas
                return new int[]{f, c};
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar numeros enteros validos");
                //Si se ingresa algo diferente a un numero, tira error y regresa al inicio del bucle
            }
        }
    }
    //Metodo para confirmar si se voltea una casilla
    private static boolean confirmar(Scanner sc, int fila1, int col1) {
        //Bucle para verificar si el usuario decide voltear una casilla
        while (true) {
            System.out.print("¿Confirmas voltear (" + fila1 + "," + col1 + ")? [Y/N]: ");
            String resp = sc.nextLine().trim().toUpperCase();
            //Si respuetas es Y retornara TRUE, si es F retornara FALSE
            if (resp.equals("Y")) {
                return true;
            } else if (resp.equals("N")) {
                return false;
            } else {
                System.out.println("Responde únicamente con Y o N");//Mensaje que se muestra si la entrada es diferente a Y o N
            }
        }
    }
    //Metodo para revelar las minas en el tablero
    private static void revelarMinas(boolean[][] mina, char[][] vis) {
        int n = mina.length;
        for (int f = 0; f < n; f++) {
            for (int c = 0; c < n; c++) {
                if (mina[f][c]) {
                    vis[f][c] = '*';/*Si en la matriz mina la coordena es true, entonces cambiara en esa misma coordenada
                    pero en la matriz vis, que luego se dibujara.
                    */
                }
            }
        }
    }
}
