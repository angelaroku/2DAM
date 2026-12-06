package parking;

public class Vehiculo extends Thread {
    private String matricula;
    private ControlParking parking;
    private boolean esCamion; // true = camión (2 plazas), false = coche (1 plaza)
    private int plazaAparcado = -1; // Guardamos dónde aparca para luego poder salir

    public Vehiculo(String matricula, ControlParking parking, boolean esCamion) {
        this.matricula = matricula;
        this.parking = parking;
        this.esCamion = esCamion;
    }

    @Override
    public void run() {
        // 1. ENTRAR AL PARKING
        synchronized (parking) {
            boolean sitióEncontrado = false;

            while (!sitióEncontrado) {
                if (esCamion) {
                    // Lógica de camión: buscar dos posiciones 'false' juntas
                    for (int i = 0; i < parking.plazas.length - 1; i++) {
                        if (!parking.plazas[i] && !parking.plazas[i + 1]) {
                            parking.plazas[i] = true;
                            parking.plazas[i + 1] = true;
                            plazaAparcado = i; // Guarda la primera de las dos plazas
                            sitióEncontrado = true;
                            System.out.println("🚛 Camión [" + matricula + "] aparca en plazas " + i + " y " + (i+1));
                            break; // Rompe el bucle for
                        }
                    }
                } else {
                    // Lógica de coche: buscar una posición 'false'
                    for (int i = 0; i < parking.plazas.length; i++) {
                        if (!parking.plazas[i]) {
                            parking.plazas[i] = true;
                            plazaAparcado = i;
                            sitióEncontrado = true;
                            System.out.println("🚗 Coche [" + matricula + "] aparca en la plaza " + i);
                            break; // Rompe el bucle for
                        }
                    }
                }

                // Si recorrió todo el parking y no encontró sitio adecuado, espera
                if (!sitióEncontrado) {
                    System.out.println("⏳ [" + matricula + "] no encuentra sitio libre. Esperando en la cola...");
                    try {
                        parking.wait(); // Espera a que otro vehículo salga y haga notifyAll()
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        } // Libera el cerrojo de 'parking'

        // 2. TIEMPO APARCADO (Fuera del synchronized)
        try {
            Thread.sleep(3000); // Se quedan dentro del parking 3 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 3. SALIR DEL PARKING
        synchronized (parking) {
            if (esCamion) {
                // Libera las dos plazas contiguas
                parking.plazas[plazaAparcado] = false;
                parking.plazas[plazaAparcado + 1] = false;
                System.out.println("✅ 1🚛 Camión [" + matricula + "] sale y libera plazas " + plazaAparcado + " y " + (plazaAparcado+1));
            } else {
                // Libera su única plaza
                parking.plazas[plazaAparcado] = false;
                System.out.println("✅ 🚗 Coche [" + matricula + "] sale y libera plaza " + plazaAparcado);
            }

            // Despertamos a todos los vehículos que estaban esperando en el wait()
            parking.notifyAll();
        }
    }
}