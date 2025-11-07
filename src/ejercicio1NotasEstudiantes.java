import java.util.Scanner;

public class ejercicio1NotasEstudiantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //Leer datos del teclado con Scanner
        double[] notas = new double[5]; //Vector para las notas: Un vector (array) es una estructura que guarda varios valores del mismo tipo en una sola variable.
        double suma = 0;
        int aprobados = 0, reprobados = 0;

        //Ingresar las notas de los 5 estudiantes
        for (int i = 0; i < notas.length; i++) { //notas.length devuelve el tamaño del vector
            System.out.print("Ingrese la nota del estudiante " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
            suma += notas[i]; //para calcular el promedio

            //Contar aprobados y reprobados
            if (notas[i] >= 60) {
                aprobados++;
            } else {
                reprobados++;
            }
        }

        //Calcular y mostrar el promedio
        double promedio = suma / notas.length;
        System.out.println("\nPromedio del grupo: " + promedio);

        //Mostrar aprobados y reprobados
        System.out.println("Cantidad de estudiantes que aprobaron: " + aprobados);
        System.out.println("Cantidad de estudiantes que reprobaron: " + reprobados);

        sc.close();
    }
}
