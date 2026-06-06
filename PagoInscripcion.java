package utng.gtid2.dab.abstractas_interfaces;

public class PagoInscripcion extends Pago {

    private int cuatrimestre;

    public PagoInscripcion(String concepto, String fecha, int cuatrimestre) {
        super(concepto, fecha);
        this.cuatrimestre = cuatrimestre;
    }

    // Si el cuatrimestre es 1, 2 o 3 cobra 2500
    // Si es mayor a 3 cobra 3200
    @Override
    public double total() {
        if (cuatrimestre <= 3) {
            return 2500.0;
        } else {
            return 3200.0;
        }
    }

    @Override
    public String toString() {
        return "Pago de inscripcion | Cuatrimestre: " + cuatrimestre
                + " | Total: " + Procesable.formatearMonto(total());
    }
}