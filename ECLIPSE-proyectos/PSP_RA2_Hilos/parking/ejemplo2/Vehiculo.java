package ejemplo2;

class Vehiculo extends Thread {
    protected String matricula;
    protected boolean[] plazas; // Referencia al array del main
    protected int plazaAparcado = -1;

    public Vehiculo(String matricula, boolean[] plazas) {
        this.matricula = matricula;
        this.plazas = plazas;
    }
}
