/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practico8;
import java.io.*;
import java.util.Scanner;

/**
 *
 * @author Pedro
 */
public class Practico8 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {        
        System.out.println("Ejercicio 1");        
        
        Cliente cliente = new Cliente("Tito Ramirez", "tito@email.com");
        
        Producto p1 = new Producto("Laptop", 45000.00);
        Producto p2 = new Producto("Mouse", 1500.00);
        Producto p3 = new Producto("Teclado", 3500.00);
        
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.agregarProducto(p1);
        pedido.agregarProducto(p2);
        pedido.agregarProducto(p3);
        
        pedido.mostrarDetalle();
        
        pedido.cambiarEstado("EN PREPARACIÓN");
        pedido.cambiarEstado("ENVIADO");
        
        PagoConDescuento tarjeta = new TarjetaCredito("1234567812345678");
        double totalConDescuento = tarjeta.aplicarDescuento(pedido.calcularTotal());
        tarjeta.procesarPago(totalConDescuento);
        
        // pedido con PayPal
        Pedido pedido2 = new Pedido();
        pedido2.agregarProducto(new Producto("Auriculares", 2500.00));
        pedido2.mostrarDetalle();
        
        Pago paypal = new PayPal("tito@email.com");
        paypal.procesarPago(pedido2.calcularTotal());
        
        pedido.cambiarEstado("ENTREGADO");
        
        System.out.println("Ejercicio 2 \n");         
        
        divisionSegura();        
        conversionCadenaNumero();
        lecturaArchivo();
        excepcionPersonalizada();
        tryWithResources();
    }
    
    public static void divisionSegura() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n DIVISION");
        
        try {
            System.out.print("Ingrese el dividendo: ");
            int dividendo = scanner.nextInt();
            
            System.out.print("Ingrese el divisor: ");
            int divisor = scanner.nextInt();
            
            int resultado = dividendo / divisor;
            System.out.println("Resultado: " + dividendo + " / " + divisor + " = " + resultado);
            
        } catch (ArithmeticException e) {
            System.err.println("ERROR: No se puede dividir por cero");
            System.err.println("Detalle: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("ERROR: Entrada inválida. Debe ingresar números enteros");
        }
    }
    
    public static void conversionCadenaNumero() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n CONVERSION");
        System.out.print("Ingrese un número: ");
        String texto = scanner.nextLine();
        
        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Conversión exitosa: " + numero);
            System.out.println("El doble del número es: " + (numero * 2));
            
        } catch (NumberFormatException e) {
            System.err.println("ERROR: '" + texto + "' no es un número válido");
            System.err.println("Detalle: " + e.getMessage());
        }
    }
    
    public static void lecturaArchivo() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\nLECTURA DE ARCHIVO");
        System.out.print("Ingrese el nombre del archivo a leer: ");
        String nombreArchivo = scanner.nextLine();
        
        BufferedReader reader = null;
        
        try {
            reader = new BufferedReader(new FileReader(nombreArchivo));
            String linea;
            int numeroLinea = 1;
            
            System.out.println("\n--- Contenido del archivo ---");
            while ((linea = reader.readLine()) != null) {
                System.out.println(numeroLinea + ": " + linea);
                numeroLinea++;
            }
            System.out.println("--- Fin del archivo ---\n");
            
        } catch (FileNotFoundException e) {
            System.err.println("ERROR: El archivo '" + nombreArchivo + "' no existe");
            System.err.println("Asegúrese de que el archivo esté en el directorio correcto");
            
        } catch (IOException e) {
            System.err.println("ERROR: No se pudo leer el archivo");
            System.err.println("Detalle: " + e.getMessage());
            
        } finally {            
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("ℹ Archivo cerrado correctamente");
                } catch (IOException e) {
                    System.err.println("⚠ Advertencia: Error al cerrar el archivo");
                }
            }
        }
    }
    
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0) {
            throw new EdadInvalidaException("La edad no puede ser negativa: " + edad);
        }
        if (edad > 120) {
            throw new EdadInvalidaException("La edad no puede ser mayor a 120 años: " + edad);
        }
        System.out.println("Edad válida: " + edad + " años");
    }
    
    public static void excepcionPersonalizada() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n EXCEPCIÓN PERSONALIZADA");
        System.out.print("Ingrese su edad: ");
        
        try {
            int edad = scanner.nextInt();
            validarEdad(edad);
            
            if (edad < 18) {
                System.out.println("Categoría: Menor de edad");
            } else if (edad < 65) {
                System.out.println("Categoría: Adulto");
            } else {
                System.out.println("Categoría: Adulto mayor");
            }
            
        } catch (EdadInvalidaException e) {
            System.err.println("ERROR DE VALIDACIÓN: " + e.getMessage());
            
        } catch (Exception e) {
            System.err.println("ERROR: Debe ingresar un número entero");
        }
    }
    
    public static void tryWithResources() {
        Scanner scanner = new Scanner(System.in);        
        System.out.println("\n TRY-WITH-RESOURCES");
        System.out.print("Ingrese el nombre del archivo a leer: ");
        String nombreArchivo = scanner.nextLine();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
            
            String linea;
            int numeroLinea = 1;
            int totalCaracteres = 0;
            int totalPalabras = 0;
            
            System.out.println("\n--- Contenido del archivo ---");
            while ((linea = reader.readLine()) != null) {
                System.out.println(numeroLinea + ": " + linea);
                totalCaracteres += linea.length();
                totalPalabras += linea.split("\\s+").length;
                numeroLinea++;
            }
            
            System.out.println("\n--- Estadísticas ---");
            System.out.println("Total de líneas: " + (numeroLinea - 1));
            System.out.println("Total de caracteres: " + totalCaracteres);
            System.out.println("Total de palabras: " + totalPalabras);           
            
        } catch (FileNotFoundException e) {
            System.err.println("ERROR: El archivo '" + nombreArchivo + "' no existe");
            
        } catch (IOException e) {
            System.err.println("ERROR: No se pudo leer el archivo");
            System.err.println("Detalle: " + e.getMessage());
        }        
    }
    
    
}
