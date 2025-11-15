package prototypeVehicle;

public class FabricaVehiculos {
    public static void main(String[] args) {

        Auto prototipo1 = new Auto("Toyota", "Corolla", "Gasolina 1.8L", 4);
        System.out.println("Prototipo Original de Auto:");
        prototipo1.mostrarInfo();

        Auto clon1 = (Auto) prototipo1.clonar();
        clon1.setMarca("Mazda");
        System.out.println("Clon 1 - Marca modificada:");
        clon1.mostrarInfo();

        Auto clon2 = (Auto) prototipo1.clonar();
        clon2.setModelo("Camry");
        System.out.println("Clon 2 - Modelo modificado:");
        clon2.mostrarInfo();

        Auto clon3 = (Auto) prototipo1.clonar();
        clon3.setTipoMotor("Híbrido 2.0L");
        System.out.println("Clon 3 - Tipo de motor modificado:");
        clon3.mostrarInfo();

        Moto prototipo2 = new Moto("Yamaha", "MT-07", "Bicilindrico 689cc", "Deportivo");
        System.out.println("Prototipo Original de Moto:");
        prototipo2.mostrarInfo();

        Moto clonMoto1 = (Moto) prototipo2.clonar();
        clonMoto1.setMarca("Kawasaki");
        System.out.println("Clon 1 - Marca modificada:");
        clonMoto1.mostrarInfo();

        Moto clonMoto2 = (Moto) prototipo2.clonar();
        clonMoto2.setModelo("R6");
        System.out.println("Clon 2 - Modelo modificado:");
        clonMoto2.mostrarInfo();

        Moto clonMoto3 = (Moto) prototipo2.clonar();
        clonMoto3.setTipoManillar("Touring");
        System.out.println("Clon 3 - Tipo de manillar modificado:");
        clonMoto3.mostrarInfo();

        Camion prototipo3 = new Camion("Volvo", "FH16", "Diesel Turbo 16L", 25.5);
        System.out.println("Prototipo Original de Camion:");
        prototipo3.mostrarInfo();

        Camion clonCamion1 = (Camion) prototipo3.clonar();
        clonCamion1.setMarca("Scania");
        System.out.println("Clon 1 - Marca modificada:");
        clonCamion1.mostrarInfo();

        Camion clonCamion2 = (Camion) prototipo3.clonar();
        clonCamion2.setModelo("Actros");
        System.out.println("Clon 2 - Modelo modificado:");
        clonCamion2.mostrarInfo();

        Camion clonCamion3 = (Camion) prototipo3.clonar();
        clonCamion3.setCapacidadCarga(30.0);
        System.out.println("Clon 3 - Capacidad de carga modificada:");
        clonCamion3.mostrarInfo();
    }
}