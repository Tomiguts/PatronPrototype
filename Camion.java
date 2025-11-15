package prototypeVehicle;

public class Camion extends Vehiculo {
    private double capacidadCarga;

    public Camion(String marca, String modelo, String tipoMotor, double capacidadCarga) {
        super(marca, modelo, tipoMotor);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public Vehiculo clonar() {
        return new Camion(this.marca, this.modelo, this.tipoMotor, this.capacidadCarga);
    }

    public void setCapacidadCarga(double capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("    CAMION ");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Tipo de Motor: " + tipoMotor);
        System.out.println("Capacidad de Carga: " + capacidadCarga + " toneladas");
        System.out.println();
    }
}