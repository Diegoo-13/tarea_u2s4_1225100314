package utng.gtid2.dab.abstractas_interfaces;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Caso de prueba de la tarea
        PagoInscripcion pi = new PagoInscripcion("Inscripcion 3A", "2024-08-01", 3);

        System.out.println(pi.total());          // 2500.0
        System.out.println(pi.calcularCargo()); // 50.0

        pi.procesar("Tarjeta");

        System.out.println(pi.generarRecibo());

        System.out.println("--------------------");

        // Lista de materiales
        ArrayList<Double> listaMateriales = new ArrayList<Double>();
        listaMateriales.add(150.0);
        listaMateriales.add(200.0);
        listaMateriales.add(50.0);

        // Arreglo polimórfico: guarda distintos tipos de pagos
        Procesable[] pagos = new Procesable[5];

        pagos[0] = new PagoInscripcion("Inscripcion 1A", "2024-08-01", 1);
        pagos[1] = new PagoInscripcion("Inscripcion 5A", "2024-08-01", 5);
        pagos[2] = new PagoMaterial("Material laboratorio", "2024-08-02", listaMateriales);
        pagos[3] = new MultaBiblioteca("Multa libro Java", "2024-08-03", 10, 600.0);
        pagos[4] = new MultaBiblioteca("Multa libro POO", "2024-08-04", 20, 800.0);

        procesarTodos(pagos);
    }

    // Procesa todos los pagos del arreglo
    public static void procesarTodos(Procesable[] pagos) {

        double totalCobrado = 0;
        double totalCargos = 0;

        for (Procesable pago : pagos) {

            pago.procesar("Efectivo");

            totalCobrado = totalCobrado + pago.total();
            totalCargos = totalCargos + pago.calcularCargo();

            System.out.println("--------------------");
        }

        System.out.println("Total cobrado: " + Procesable.formatearMonto(totalCobrado));
        System.out.println("Total cargos de servicio: " + Procesable.formatearMonto(totalCargos));
    }
}