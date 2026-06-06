package utng.gtid2.dab.abstractas_interfaces;

public class MultaBiblioteca extends Pago {

    private int diasRetraso;
    private double precioLibro;

    public MultaBiblioteca(String concepto, String fecha, int diasRetraso, double precioLibro) {
        super(concepto, fecha);
        this.diasRetraso = diasRetraso;
        this.precioLibro = precioLibro;
    }

    // Cada día de retraso cuesta 5 pesos
    // Si son más de 15 días, se agrega 10% del precio del libro
    @Override
    public double total() {
        double multa = diasRetraso * 5.0;

        if (diasRetraso > 15) {
            multa = multa + (precioLibro * 0.10);
        }

        return multa;
    }

    @Override
    public String toString() {
        return "Multa biblioteca | Dias retraso: " + diasRetraso
                + " | Total: " + Procesable.formatearMonto(total());
    }
}