/* PROBLEMA 2.12
* Escriba un diagrama de flujo que permita calcular lo que hay que
* pagarle a un trabajador teniendo en cuenta su sueldo y las horas
* extras trabajadas. Para el pago de horas extras se toma en cuenta
* la categoría del trabajador.
*
* +-----------+--------------------+
* | CATEGORIA | PRECIO HORA EXTRA  |
* +-----------+--------------------+
* |     1     |       $ 30         |
* |     2     |       $ 38         |
* |     3     |       $ 50         |
* |     4     |       $ 70         |
* +-----------+--------------------+
*
* Cada trabajador puede tener como máximo 30 horas extras, si tienen
* más solo se le pagarán 30. A los trabajadores con categoría mayor a
* 4 no debemos pagarle horas extras
* */

/* CONSIDERACIONES
*
* */

public class Problema2_12 {
    public static void main(String[] args) { // INICIO
        // Datos;
        double sueldo = 980;
        int categoria = 1;
        int horasExtra = 15;
        int precioHoraExtra = 0;
        double nuevoSueldo = 0;

        switch (categoria){
            case 1:
                precioHoraExtra = 30;
                break;
            case 2:
                precioHoraExtra = 38;
                break;
            case 3:
                precioHoraExtra = 50;
                break;
            case 5:
                precioHoraExtra = 70;
                break;
            default:
                precioHoraExtra = 0;
                break;
        }

        if (horasExtra > 30){
            nuevoSueldo = sueldo + 30 * precioHoraExtra;
        } else  {
            nuevoSueldo = sueldo + horasExtra * precioHoraExtra;
        }

        System.out.println("Nuevo Sueldo: " + nuevoSueldo);
    } // FIN

}
