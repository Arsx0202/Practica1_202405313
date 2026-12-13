package buscaminas_202405313;

import java.util.Scanner;
/**
 *
 * @author celad
 */
public class Interfaz_202405313 {
    
    //Metodo para mostrar la bienvenida
    public static void mostrarBienvenida(Scanner sc){
      System.out.println("==========================================");
        System.out.println("Nombre: Kevy Osmarny Celada Lopez");
        System.out.println("Carnet: 202405313");
        System.out.println("Curso: IPC1 A - Practica 1");
        System.out.println("BUSCAMINAS!!!!");
        System.out.println("==========================================");
        System.out.println();
        System.out.print("Presione ENTER para continuar...");
        sc.nextLine();
    }
    
    //Metodo para mostrar el Menu Principal luego de la bienvendida
    public static int mostrarMenu(Scanner sc){
        
        int opcion = 0;
        
        while (opcion < 1 || opcion > 4) {
            System.out.println("------------------------------------------");
            System.out.println("              BUSCAMINAS!!!");
            System.out.println("1. Principiante");
            System.out.println("2. Intermedio");
            System.out.println("3. Experto");
            System.out.println("4. Salir");
            System.out.println("------------------------------------------");
            System.out.print("Ingrese Opcion: ");

            
            String entrada = sc.nextLine().trim();
            
            try {
                opcion = Integer.parseInt(entrada);
                if (opcion < 1 || opcion > 4){
                    System.out.println("Opcion invalida. Elija entre 1 y 4");
                }
            } catch(NumberFormatException e){
                System.out.println("Entrada invalida. Ingrese un numero del 1 al 4");
            }
        }
        return opcion;
    }
}
