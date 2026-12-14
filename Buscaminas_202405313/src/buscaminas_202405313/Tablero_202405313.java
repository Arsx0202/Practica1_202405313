
package buscaminas_202405313;

import java.util.Random;

/**
 *
 * @author celad
 */
public class Tablero_202405313 {

    //Metodo para crear la matriz visible
    public static char[][] crearVisible(int n) {
        char[][] vis = new char[n][n];
        for (int f = 0; f < n; f++) {
            for (int c = 0; c < n; c++) {
                vis[f][c] = 'X';
            }
        }
        return vis;
    }

    //Metodo para crear minas en una matriz de tipo booleana
    public static boolean[][] crearMinas(int n, int totMinas) {
        boolean[][] mina = new boolean[n][n];
        Random rand = new Random();
        int puestas = 0;

        while (puestas < totMinas) {
            int f = rand.nextInt(n);
            int c = rand.nextInt(n);

            //Si el espacio en la matriz es falso, entonces crea un espacio para la mina
            if (!mina[f][c]) {
                mina[f][c] = true;
                puestas++;
            }
        }
        return mina;
    }

    //Imprime el tablero y le da numeracion a la filas y columnas
    public static void imprimirTablero(char[][] vis) {
        int n = vis.length;

        System.out.print("   ");
        for (int c = 0; c < n; c++) {
            System.out.print((c+1) + " ");
        }
        System.out.println();

        for (int f = 0; f < n; f++) {
            System.out.print((f+1)+ "  ");
            for (int c = 0; c < n; c++) {
                System.out.print(vis[f][c] + " ");
            }
            System.out.println();
        }
    }
    
    public static int contarVecinas(boolean[][] mina, int f, int c) {
        int n = mina.length;
        int cnt = 0;

        //recrea un movimiento 3x3
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) {
                    continue;
                }

                //Genera una coordenada, que luego sera analizada en el if
                int fv = f + df;
                int cv = c + dc;

                if (fv >= 0 && fv < n && cv >= 0 && cv < n && mina[fv][cv]) {
                    cnt++;
                }
            }
        }
        return cnt;
    }
    
    public static boolean voltear(boolean[][] mina, char[][] vis, int f, int c) {
        
        //Si existe una mina entocces retorna un false
        if (mina[f][c]) {
            vis[f][c] = '*';
            return false;
        }

        //Si no encuentra una mina, llama al metodo contar vecinas y luego rellena la matriz visible con el numero correspondiente
        int cnt = contarVecinas(mina, f, c);
        vis[f][c] = (char) ('0' + cnt);
        return true;
    }

}
