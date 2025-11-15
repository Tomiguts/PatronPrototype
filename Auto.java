package prototypeVehicle;

public class Auto extends Vehiculo {
    private int numPuertas;

    public Auto(String marca, String modelo, String tipoMotor, int numPuertas) {
        super(marca, modelo, tipoMotor);
        this.numPuertas = numPuertas;
    }

    @Override
    public Vehiculo clonar() {
        return new Auto(this.marca, this.modelo, this.tipoMotor, this.numPuertas);
    }

    public void setNumPuertas(int numPuertas) {
        this.numPuertas = numPuertas;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("   CARRO ");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Tipo de Motor: " + tipoMotor);
        System.out.println("Numero de Puertas: " + numPuertas);
        System.out.println();
    }
}