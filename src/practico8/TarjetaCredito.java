/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico8;

/**
 *
 * @author Pedro
 */
class TarjetaCredito implements PagoConDescuento {
    private String numeroTarjeta;
    
    public TarjetaCredito(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }
    
    @Override
    public boolean procesarPago(double monto) {
        System.out.printf("Procesando pago de $%.2f con Tarjeta de Crédito\n", monto);
        System.out.println("Tarjeta: **** **** **** " + numeroTarjeta.substring(numeroTarjeta.length() - 4));
        return true;
    }
    
    @Override
    public double aplicarDescuento(double monto) {
        double descuento = monto * 0.10; // 10% de descuento
        System.out.printf("Descuento aplicado (10%%): $%.2f\n", descuento);
        return monto - descuento;
    }
    
    @Override
    public String obtenerNombrePago() {
        return "Tarjeta de Crédito";
    }
}
