/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemasclientescrud; 

import java.io.FileReader;
import java.io.BufferedReader;


   
/**
 *
 * @author shdez
 */
public class GestionClientes {
    private static final String ARCHIVO = "clientes.txt";
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int opcion;
    do {

System.out.println("\n---CRUD DE CLIENTES (TXT) ---");
System.out.println("1.Registrar Cliente (Create)");
System.out.println("2.Consultar Clientes (Read)");
System.out.println("3.Actualizar Cliente(Update)");
System.out.println("4.Eliminar Cliente (Delete)");
System.out.println("5.Salir");

opcion = sc.nextInt();
sc.nextLine(); //Limpiar el buffer

switch (opcion) {
    case 1 -> crearCliente(sc);
    case 2 -> leerClientes();
    case 3 -> actualizarCliente(sc);
    case 4 -> eliminarCliente(sc);
}
} while (opcion != 5);
    }
    // CREATE: Registro
    public static void crearCliente(Scanner sc) {
         
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO, true))) {
            System.out.print("No. Cliente: ");
            int id = sc.nextInt(); sc.nextLine();
            System.out.print("Nombre: ");
            String nom = sc.nextLine();
            System.out.print("Tipo de Cliente: ");
            String tipo = sc.nextLine();
            System.out.print("Razón Social: ");
            String rs = sc.nextLine();

            Cliente c = new Cliente(id, nom, tipo, rs);
            pw.println(c.toString());
            System.out.println("¡Cliente registrado con éxito!");
        } catch (IOException e) {
            System.out.println("Error al escribir: " + e.getMessage());
        }
    }

    }

    //READ: consulta
    public static void leerClientes() {
        String ARCHIVO = null;
       try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            System.out.println("\n--- LISTA DE CLIENTES ---");
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(",");
                System.out.println("ID: " + d[0] + " | Nombre: " + d[1] + " | Tipo: " + d[2] + " | R. Social: " + d[3]);
            }
        } catch (IOException e) {
            System.out.println("Archivo no encontrado o vacío.");
        }
    }

    // UPDATE & DELETE: logica de lista temporal
    public static void actualizarCliente(Scanner sc) {
        modificarArchivo(sc, true);
    }

    public static void eliminarCliente(Scanner sc) {
        modificarArchivo(sc, false);
    }

        private static void modificarArchivo(Scanner sc, boolean esUpdate) {
        List<String> lineas = new ArrayList<>();
        System.out.print("Ingrese el no. de Cliente a " + (esUpdate ? "modificar" : "eliminar") + ": ");
        String idBuscado = sc.nextLine();
        boolean encontrado = false;
    String ARCHIVO = null;
        
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.startsWith(idBuscado + ",")) {
                    encontrado = true;
                    if (esUpdate) {
                        System.out.println("Ingrese nuevos datos:");
                        System.out.print("Nuevo Nombre: "); String nom = sc.nextLine();
                        System.out.print("Nuevo Tipo: "); String tipo = sc.nextLine();
                        System.out.print("Nueva R. Social: "); String rs = sc.nextLine();
                        lineas.add(idBuscado + "," + nom + "," + tipo + "," + rs);
                    }
                } else {
                    lineas.add(linea);
                }
            }
        } catch (IOException e) { System.out.println(e.getMessage()); }

        if (encontrado) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
                for (String l : lineas) pw.println(l);
                System.out.println("Operación realizada con éxito.");
            } catch (IOException e) { System.out.println(e.getMessage()); }
        } else {
            System.out.println("Cliente no encontrado.");
        }
    }


        
    