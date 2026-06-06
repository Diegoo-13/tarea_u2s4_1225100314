package utng.gtid2.dab.abstractas_interfaces;

public abstract class Pago implements Procesable {

    // Atributos que heredarán las clases hijas
    protected String folio;
    protected String concepto;
    protected String fecha;
    protected boolean pagado = false;

    // Contador para generar folios automáticos
    private static int contadorFolios = 0;

    // Constructor de la clase abstracta Pago
    public Pago(String concepto, String fecha) {
        this.concepto = concepto;
        this.fecha = fecha;

        contadorFolios = contadorFolios + 1;

        // Genera folios tipo PAG-001, PAG-002, etc.
        if (contadorFolios < 10) {
            this.folio = "PAG-00" + contadorFolios;
        } else if (contadorFolios < 100) {
            this.folio = "PAG-0" + contadorFolios;
        } else {
            this.folio = "PAG-" + contadorFolios;
        }
    }

    // Método abstracto: cada hijo calculará el total diferente
    public abstract double total();

    // Valida si el pago aún no ha sido pagado
    @Override
    public boolean validar() {
        return !pagado;
    }

    // Genera el recibo del pago
    @Override
    public String generarRecibo() {
        return folio + " | " + concepto + " | " + Procesable.formatearMonto(total());
    }

    // Procesa el pago
    @Override
    public void procesar(String metodoPago) {
        if (validar()) {
            pagado = true;
            System.out.println("Pago procesado con: " + metodoPago);
            System.out.println(generarRecibo());
        } else {
            throw new IllegalStateException("Este pago ya fue procesado.");
        }
    }

    // Getters
    public String getFolio() {
        return folio;
    }

    public String getConcepto() {
        return concepto;
    }

    public String getFecha() {
        return fecha;
    }

    public boolean isPagado() {
        return pagado;
    }
}
