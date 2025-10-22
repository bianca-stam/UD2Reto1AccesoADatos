package Ejercicio;

/*Clase main con las opciones CRUD por la CLI*/

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		OperacionesCRUD operacion = new OperacionesCRUD();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n-------- Opciones --------");
            System.out.println("1. Listar todos");
            System.out.println("2. Buscar por matrícula");
            System.out.println("3. Insertar");
            System.out.println("4. Actualizar");
            System.out.println("5. Eliminar");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 : {
                    System.out.println("Opción 1 elegida");
                    List<Automovil> recuperarAutos = operacion.obtenerTodos(); // Devuelve el array
                    for (Automovil autos : recuperarAutos) {
                    	System.out.println(autos);
                    }
                    break;
                }
				case 2 : {
					System.out.println("Opción 2 elegida\nIntroduce matricula a buscar:");
					String matricula = sc.next();
					
					System.out.println(operacion.obtenerPorMatricula(matricula)); 
					
					break;
				}
				case 3 : {
                    System.out.println("Opción 3 elegida");
                    System.out.println("Inserta un nuevo vehículo...");
                    
                    System.out.println("Introduce matricula: ");
                    String matricula = sc.nextLine();
                    
                    System.out.println("Introduce la fecha del permiso de circulación (YYYY-MM-DD): ");
                    Date fecha = Date.valueOf(sc.nextLine());
                    
                    System.out.println("Introduce marca: ");
                    String marca = sc.nextLine();
                    
                    System.out.println("Introduce modelo: ");
                    String modelo = sc.nextLine();
                    
                    Automovil nuevoAuto = new Automovil(matricula, fecha, marca, modelo);
                    operacion.insertar(nuevoAuto);
                    
                    break;
                }
				case 4 : {
					System.out.println("Opción 4 elegida");
					
					System.out.println("Introduce la matricula del coche modificada:");
					String matricula = sc.nextLine();
					
                    System.out.println("Introduce la nueva fecha del permiso de circulación: ");
                    Date fecha = Date.valueOf(sc.nextLine());
                    
                    System.out.println("Introduce la nueva marca: ");
                    String marca = sc.nextLine();
                    
                    System.out.println("Introduce el nueva modelo: ");
                    String modelo = sc.nextLine();
                    
                    Automovil autoModificado = new Automovil(matricula, fecha, marca, modelo);
                    operacion.actualizar(autoModificado);
					
					break;
				}
				case 5 : {
                    System.out.println("Opción 5 elegida");
                    
                    System.out.println("Introduce la matricula del coche a eliminar:");
					String matricula = sc.nextLine();
					
                    System.out.println("Introduce la fecha del permiso de circulación a eliminar: ");
                    Date fecha = Date.valueOf(sc.nextLine());
                    
                    System.out.println("Introduce marca a eliminar: ");
                    String marca = sc.nextLine();
                    
                    System.out.println("Introduce modelo a eliminar: ");
                    String modelo = sc.nextLine();
                    
                    Automovil autoEliminado = new Automovil(matricula, fecha, marca, modelo);
                    operacion.actualizar(autoEliminado);
                    break;
                }
            }
        } while (opcion != 0);

        sc.close();
    }

}
