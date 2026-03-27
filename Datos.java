import java.util.HashMap;

public class Datos {
    public static void main(String[] args) {

        HashMap<String, Integer> estudiantes = new HashMap<>();

        estudiantes.put("Juan", 85);
        estudiantes.put("Maria", 90);
        estudiantes.put("Pedro", 75);

        System.out.println("Lista de estudiantes y notas:");
        for (String nombre : estudiantes.keySet()) {
            System.out.println(nombre + " - " + estudiantes.get(nombre));
        }

        System.out.println("\nNota de Maria:");
        System.out.println(estudiantes.get("Maria"));

        estudiantes.remove("Pedro");

        System.out.println("\nLista actualizada:");
        for (String nombre : estudiantes.keySet()) {
            System.out.println(nombre + " - " + estudiantes.get(nombre));
        }
    }
}