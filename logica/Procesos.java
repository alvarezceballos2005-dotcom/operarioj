package logica;

public class Procesos {

    public void calcularSueldoNuevo(Operario op) {

        double sueldo = op.getSueldo();
        int antiguedad = op.getAntiguedad();

        double aumento = 0;
        double sueldoNuevo = sueldo;

        if (sueldo < 500 && antiguedad >= 10) {
            aumento = 20;
            sueldoNuevo = sueldo + (sueldo * 0.20);

        } else if (sueldo < 500 && antiguedad < 10) {
            aumento = 5;
            sueldoNuevo = sueldo + (sueldo * 0.05);

        } else if (sueldo >= 500) {
            aumento = 0;
            sueldoNuevo = sueldo;
        }

        op.setAumento(aumento);
        op.setSueldoNuevo(sueldoNuevo);
    }
}
