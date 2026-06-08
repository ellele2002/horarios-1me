package horario;

public class Horario {
    public static void main(String[] args) {

        String[] horas = {
            "13:05-13:50",
            "13:50-14:35",
            "14:40-15:25",
            "15:25-16:10",
            "16:15-17:00",
            "17:00-17:45",
            "17:50-18:35",
            "18:35-19:20"
        };

        String[] dias = {
            "Lunes", "Martes", "Miércoles", "Jueves", "Viernes"
        };

        String[][] horario = {
            {"Lengua",      "ElectrotechLab", "T.O",             "Biología",          "Historia"},
            {"Lengua",      "ElectrotechLab", "Física",          "Lengua",            "Historia"},
            {"Biología",    "Historia",       "Física",          "Física",            "Matemática"},
            {"Biología",    "Historia",       "Ciudadanía",      "T.O",               "Matemática"},
            {"Programación","Inglés",         "Ciudadanía",      "Lógica y Métodos",  "Lengua"},
            {"Programación","Inglés",         "Soporte IT",      "Lógica y Métodos",  "Programación"},
            {"Inglés",      "Matemática",     "Soporte IT",      "Lógica y Métodos",  "Coordinación"},
            {"Inglés",      "Matemática",     "Soporte IT",      "Programación",      "Coordinación"}
        };

        System.out.printf("%-12s %-18s %-18s %-18s %-18s %-18s%n",
                "Horario", dias[0], dias[1], dias[2], dias[3], dias[4]);

        System.out.println("----------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < horas.length; i++) {
            System.out.printf("%-12s", horas[i]);

            for (int j = 0; j < dias.length; j++) {
                System.out.printf("%-18s", horario[i][j]);
            }

            System.out.println();
        }
    }
}