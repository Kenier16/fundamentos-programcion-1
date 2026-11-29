public class Main {

    public static void mostrarOriginal(int calificaciones[]) {

        System.out.println("Calificaciones originales:");

        for (int i = 0; i < 10; i++) {

            System.out.println("Alumno " + (i + 1) + ": " + calificaciones[i]);
        }
    }

    public static void aplicarCurva(int calificaciones[]) {

        for (int i = 0; i < 10; i++) {

            calificaciones[i] = calificaciones[i] + 5;

            if (calificaciones[i] > 100) {
                calificaciones[i] = 100;
            }
        }
    }

    public static void mostrarModificado(int calificaciones[]) {

        System.out.println("\nCalificaciones con la curva:");

        for (int i = 0; i < 10; i++) {

            System.out.println("Alumno " + (i + 1) + ": " + calificaciones[i]);
        }
    }

    public static int contarAprobados(int calificaciones[]) {

        int aprobados = 0;

        for (int i = 0; i < 10; i++) {

            if (calificaciones[i] >= 70) {
                aprobados++;
            }
        }

        return aprobados;
    }

    public static void main(String[] args) {

        int[] calificaciones = {55, 68, 72, 90, 61, 98, 45, 77, 83, 59};

        mostrarOriginal(calificaciones);

        aplicarCurva(calificaciones);

        mostrarModificado(calificaciones);

        int aprobados = contarAprobados(calificaciones);

        System.out.println("\nAprobados despues de la curva: " + aprobados);
    }
}
