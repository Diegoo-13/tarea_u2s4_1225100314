package utng.gtid2.dab.abstractas_interfaces;

import java.util.ArrayList;

public class PagoMaterial extends Pago {

    private ArrayList<Double> materiales;

    public PagoMaterial(String concepto, String fecha, ArrayList<Double> materiales) {
        super(concepto, fecha);
        this.materiales = materiales;
    }

    // Suma todos los precios de la lista de materiales
    @Override
    public double total() {
        double suma = 0;

        for (Double monto : materiales) {
            suma = suma + monto;
        }

        return suma;
    }

    @Override
    public String toString() {
        return "Pago de material | Total: " + Procesable.formatearMonto(total());
    }
}
