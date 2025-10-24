/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico8;

/**
 *
 * @author Pedro
 */
class PayPal implements Pago {
    private String email;
    
    public PayPal(String email) {
        this.email = email;
    }
    
    @Override
    public boolean procesarPago(double monto) {
        System.out.printf("Procesando pago de $%.2f con PayPal\n", monto);
        System.out.println("Cuenta: " + email);
        return true;
    }
    
    @Override
    public String obtenerNombrePago() {
        return "PayPal";
    }
}
