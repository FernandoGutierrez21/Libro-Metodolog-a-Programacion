/* PROBLEMA 2.14
* En un hospital se ha hecho un estudio sobre los pacientes registrados
* durante los ultimos 10 anios, con el objeto de hacer una aproximacion
* de los costos de internacion por paciente. Se obtuvo un costo promedio
* diario segun el tipo de enfermedad que aqueja al paciente. Ademas se
* pudo determinar que en promedio todos los pacientes con edad entre 14
* y 22 anios implican un costo adicional del 10%. La siguiente tabla
* expresa los costos diarios, segun el tipo de enfermedad.
*
 * +---------------------+----------------------+
 * | TIPO DE ENFERMEDAD  | COSTO/PACIENTE/DIA   |
 * +---------------------+----------------------+
 * |          1          |          25          |
 * |          2          |          16          |
 * |          3          |          20          |
 * |          4          |          32          |
 * +---------------------+----------------------+
 *
 * Construya un diagrama de flujo que calcule e imprima el costo total
 * que representa un paciente.
* */


public class Problema2_14 {
    public static void main(String[] args) {
        int tipoEnfermedad = 4;
        int edad = 16;
        int dias = 8;
        double costoTotal = 0;

        switch (tipoEnfermedad){
            case 1:
                costoTotal = dias * 25;
                break;
            case 2:
                costoTotal = dias * 16;
                break;
            case 3:
                costoTotal = dias * 20;
                break;
            case 4:
                costoTotal = dias * 32;
                break;
        }

        if (edad >= 14 && edad <= 22){
            costoTotal = costoTotal * 1.10;
        }

        System.out.println("Costo total: " + costoTotal);
    }

}
