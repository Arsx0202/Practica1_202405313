/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package buscaminas_202405313;

import java.util.Scanner;
/**
 *
 * @author celad
 */
public class Buscaminas_202405313 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        Interfaz_202405313.mostrarBienvenida(sc);

        int opcion;
        do {
            opcion = Interfaz_202405313.mostrarMenu(
                    sc);

            switch (opcion) {
                case 1:
                    System.out.println("Iniciando nivel Principiante (4x4, 4 minas)...");
                    Partida_202405313.jugarPartida(sc, 4, 4);

                    break;
                case 2:
                    System.out.println("Iniciando nivel Intermedio (6x6, 8 minas)...");
                    Partida_202405313.jugarPartida(sc, 6, 8);

                    break;
                case 3:
                    System.out.println("Iniciando nivel Experto (8x8, 12 minas)...");
                    Partida_202405313.jugarPartida(sc, 8, 12);
                            

                    break;
                case 4:
                    System.out.println("Saliendo del juego...");
                    System.exit(0);
                    break;
            }
        } while (opcion != 4);

        sc.close();
    }

}
