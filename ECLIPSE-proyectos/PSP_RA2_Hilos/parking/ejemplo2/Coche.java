package ejemplo2;

class Coche extends Vehiculo {
    public Coche(String matricula, boolean[] plazas) {
        super(matricula, plazas);
    }

    @Override
    public void run() {
        while (true) { // Bucle infinito
            
            // 1. ENTRAR al parking
            synchronized (plazas) {
                boolean aparcado = false;
                while (!aparcado) {
                    for (int i = 0; i < plazas.length; i++) {
                        if (!plazas[i]) { // Plaza libre
                            plazas[i] = true;
                            plazaAparcado = i;
                            aparcado = true;
                            System.out.println("🚗 Coche [" + matricula + "] aparca en plaza " + i);
                            break;
                        }
                    }
                    if (!aparcado) {
                        System.out.println("⏳ Coche [" + matricula + "] esperando sitio...");
                        try { plazas.wait(); } catch (InterruptedException e) {}
                    }
                }
            }

            // 2. TIEMPO APARCADO
            try { Thread.sleep(2000); } catch (InterruptedException e) {}

            // 3. SALIR del parking
            synchronized (plazas) {
                plazas[plazaAparcado] = false;
                System.out.println("✅ 🚗 Coche [" + matricula + "] sale de la plaza " + plazaAparcado);
                plazas.notifyAll(); // Avisa a los que esperan (coches o camiones)
            }

            // 4. TIEMPO CONDUCIENDO FUERA
            try {
                System.out.println("🛣️ Coche [" + matricula + "] conduciendo por la ciudad...");
                Thread.sleep(4000);
            } catch (InterruptedException e) {}
            
        }
    }
}