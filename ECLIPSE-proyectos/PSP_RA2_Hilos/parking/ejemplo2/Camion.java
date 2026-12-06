package ejemplo2;

class Camion extends Vehiculo {
    public Camion(String matricula, boolean[] plazas) {
        super(matricula, plazas);
    }

    @Override
    public void run() {
        while (true) { // Bucle infinito
            
            // 1. ENTRAR al parking
            synchronized (plazas) {
                boolean aparcado = false;
                while (!aparcado) {
                    for (int i = 0; i < plazas.length - 1; i++) {
                        if (!plazas[i] && !plazas[i + 1]) { // Dos juntas libres
                            plazas[i] = true;
                            plazas[i + 1] = true;
                            plazaAparcado = i;
                            aparcado = true;
                            System.out.println("¼️ Camión [" + matricula + "] aparca en plazas " + i + " y " + (i+1));
                            break;
                        }
                    }
                    if (!aparcado) {
                        System.out.println("⏳ ¼️ Camión [" + matricula + "] esperando 2 plazas juntas...");
                        try { plazas.wait(); } catch (InterruptedException e) {}
                    }
                }
            }

            // 2. TIEMPO APARCADO
            try { Thread.sleep(3500); } catch (InterruptedException e) {}

            // 3. SALIR del parking
            synchronized (plazas) {
                plazas[plazaAparcado] = false;
                plazas[plazaAparcado + 1] = false;
                System.out.println("✅ ¼️ Camión [" + matricula + "] sale y libera plazas " + plazaAparcado + " y " + (plazaAparcado+1));
                plazas.notifyAll();
            }

            // 4. TIEMPO EN RUTA FUERA
            try {
                System.out.println("🛣️ ¼️ Camión [" + matricula + "] haciendo ruta por carretera...");
                Thread.sleep(5000);
            } catch (InterruptedException e) {}
            
        }
    }
}
