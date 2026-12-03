/* PROBLEMA 2.13
* Construya un diagrama de flujo tal que dado como datos la matricula de un
* alumno, la carrera en la que esta inscrito, su semestre y su promedio;
* determine si el mismo es apto para pertenecer a alguna de las facultades
* menores que tiene la universidad. Si el alumno es aceptado teniendo en cuenta
* las especificaciones que se listan abajo, se debe imprimir su matricula,
* carrera y la palabra "aceptado"
*
* ------------- ESPECIFICACIONES
* Especificaciones para pertenecer a las facultades menores:
* Economia: Semestre >= 6 y promedio >= 8.8
* Computacion: Semestre > 6 y promedio > 8.5
* Administracion: Semestre > 5 y promedio > 8.5
* Contabilidad: Semestre > 5 y promedio > 8.5
* */

public class Problema2_13 {
    public static void main(String[] args) { // INICIO
        int matricula = 19255245;
        String carrera = "Computacion";
        int semestre = 7;
        double promedio = 8.2;

        switch (carrera){
            case "Economia":
                if (semestre >= 6 && promedio >= 8.8){
                    System.out.println(matricula + ", " + carrera + ". ACEPTADO");
                }
                break;
            case "Computacion":
                if (semestre > 6 && promedio > 8.5){
                    System.out.println(matricula + ", " + carrera + ". ACEPTADO");
                }
                break;
            case "Contabilidad":
            case "Administracion":
                if (semestre > 5 && promedio > 8.5){
                    System.out.println(matricula + ", " + carrera + ". ACEPTADO");
                }
                break;
        }
    } // FIN

}
