package utng.gtid2.dab.abstractas_interfaces;

public interface Procesable {

    // Constante: cargo del 2% por servicio
    double TASA_SERVICIO = 0.02;

    // Método que deben tener todos los pagos
    void procesar(String metodoPago);

    // Método para validar si el pago se puede procesar
    boolean validar();

    // Método para generar el recibo del pago
    String generarRecibo();

    // Método que cada pago debe calcular a su manera
    double total();

    // Método default: calcula el cargo de servicio
    default double calcularCargo() {
        return total() * TASA_SERVICIO;
    }

    // Método static: sirve para mostrar dinero con 2 decimales
    static String formatearMonto(double m) {
        return String.format("$%.2f", m);
    }
}