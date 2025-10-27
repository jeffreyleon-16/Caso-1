/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package caso1;
import java.util.Scanner;

public class Caso1 {
    public static void main(String[] args) {
        // Crear objeto Scanner para leer desde el teclado
        Scanner sc = new Scanner(System.in);

        // Solicitar datos al usuario
        System.out.println("=== LECTURA DE DATOS SIMPLES ===");

        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();

        System.out.print("Ingrese su altura (en metros): ");
        double altura = sc.nextDouble();

        // Mostrar los datos ingresados
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Altura: " + altura + " m");

        // Cerrar el Scanner
        sc.close();
    }
}