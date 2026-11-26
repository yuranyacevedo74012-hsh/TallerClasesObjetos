package Talleres.Taller01;
public class Thermometer {

    private float temperature;

    public Thermometer() {
        temperature = 0;
    }

    public float getTemperature() {
        return temperature;
    }

    public boolean setTemperature(float  newTemperature) {

        if ( newTemperature >= -50 && newTemperature <= 100) {
            temperature =  newTemperature;
            return true;
        }
        return false;
    }
}
