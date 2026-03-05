/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author user
 */
public class TareaSemana12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
        // 1. Crear matriz 3x4 inicializada en 0 (asientos libres)
        int[][] asientos = new int[3][4];

        // 2. Pedir fila y columna al usuario
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Ingrese el número de fila (1 a 3): ");
        int fila = scanner.nextInt() - 1; // Ajustar a índice 0
        System.out.print("Ingrese el número de columna (1 a 4): ");
        int columna = scanner.nextInt() - 1; // Ajustar a índice 0

        // 3. Marcar asiento como reservado (1)
        asientos[fila][columna] = 1;

        // 4. Mostrar matriz en formato tabla con bucles anidados
        System.out.println("\nEstado actual de la sala:");
        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}
    
    

