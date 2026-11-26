package Talleres.Taller01;
public class TestThermometer {

    public static void main(String[] args) {

        Thermometer thermometer = new Thermometer();

        System.out.println(thermometer.getTemperature());

        boolean result = thermometer.setTemperature(-60);
        if (result) {
            System.out.println("la temperatura fue registrada con exito");
        } else
            System.out.println("la temperatura no se pudo regsitrar, ERROR");
        System.out.println(thermometer.getTemperature());
    
    }
}