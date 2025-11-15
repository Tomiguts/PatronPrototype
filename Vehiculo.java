package prototypeVehicle;

public abstract class Vehiculo implements Cloneable {
    protected String marca;
    protected String modelo;
    protected String tipoMotor;

    public Vehiculo(String marca, String modelo, String tipoMotor) {
        this.marca = marca;
        this.modelo = modelo;
        this.tipoMotor = tipoMotor;
    }

    public abstract Vehiculo clonar();

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setTipoMotor(String tipoMotor) {
        this.tipoMotor = tipoMotor;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getTipoMotor() {
        return tipoMotor;
    }

    public abstract void mostrarInfo();
}