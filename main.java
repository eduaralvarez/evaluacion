

import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<personaje> personajes = new ArrayList<>();

        System.out.println("===  Creacion personajes ===");

    
        System.out.println("\n Crear arquero:");
        System.out.print("Nombre: ");
        String nombreA = sc.nextLine();
        System.out.print("Nivel: ");
        int nivelA = sc.nextInt();
        System.out.print("Salud: ");
        int saludA = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Secreto: ");
        String secretoA = sc.nextLine();
        System.out.print("Llave secreta: ");
        String llaveA = sc.nextLine();
        System.out.print("Precisión: ");
        int precision = sc.nextInt();
        sc.nextLine();
        personajes.add(new arquero(nombreA, nivelA, saludA, secretoA, llaveA, precision));

 
        System.out.println("\n Crear bestia:");
        System.out.print("Nombre: ");
        String nombreB = sc.nextLine();
        System.out.print("Nivel: ");
        int nivelB = sc.nextInt();
        System.out.print("Salud: ");
        int saludB = sc.nextInt();
        sc.nextLine();
        System.out.print("Secreto: ");
        String secretoB = sc.nextLine();
        System.out.print("Llave secreta: ");
        String llaveB = sc.nextLine();
        System.out.print("Ferocidad: ");
        int ferocidad = sc.nextInt();
        sc.nextLine();
        personajes.add(new Bestia(nombreB, nivelB, saludB, secretoB, llaveB, ferocidad));

  
        System.out.println("\n===  personajes creados===");
        personajes.forEach(System.out::println);

  
        System.out.println("\n===  acciones ===");
        personajes.forEach(personaje::actuar);

 
        System.out.println("\n===  revelar secretos ===");
        for (personaje p : personajes) {
            System.out.print("Llave para " + p.getNombre() + ": ");
            String llave = sc.nextLine();
            System.out.println(p.revelarSecreto(llave));
        }

        sc.close();
    }
}
