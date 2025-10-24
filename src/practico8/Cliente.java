/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico8;

/**
 *
 * @author Pedro
 */
class Cliente implements Notificable {
    private String nombre;
    private String email;
    
    public Cliente(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }
    
    @Override
    public void notificar(String mensaje) {
        System.out.println("\n📧 Notificación para " + nombre + " (" + email + "):");
        System.out.println("   " + mensaje);
    }
    
    public String getNombre() {
        return nombre;
    }
}
