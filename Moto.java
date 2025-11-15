package prototypeVehicle;

public class Moto extends Vehiculo {
    private String tipoManillar;

    public Moto(String marca, String modelo, String tipoMotor, String tipoManillar) {
        super(marca, modelo, tipoMotor);
        this.tipoManillar = tipoManillar;
    }

    @Override
    public Vehiculo clonar() {
        return new Moto(this.marca, this.modelo, this.tipoMotor, this.tipoManillar);
    }

    public void setTipoManillar(String tipoManillar) {
        this.tipoManillar = tipoManillar;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("   MOTO");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Tipo de Motor: " + tipoMotor);
        System.out.println("Tipo de Manillar: " + tipoManillar);
        System.out.println();
    }
}