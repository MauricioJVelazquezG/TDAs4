import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
public class Ejercicio4 {
    public static void main(String[] args) throws Exception {
        Queue<String> documento = new ArrayDeque<>();
        documento.offer("Tarea 1");
        documento.offer("Tarea 2");
        documento.offer("Tarea 3");
        
        //En el ejercicio anterior no recuerdo porque usamos la linea "System.out.println(fila.poll());"
        //NOTA: Preguntar la siguiente clase

        //Lista
        System.out.println("----------------------------------");
        for(String d : documento) {
            System.out.println(d);
        }

        //Atiende el primero
        System.out.println("----------------------------------");
        System.out.println("Usando el documento: " + documento.poll());

        //Agrega otro documento al final
        System.out.println("----------------------------------");
        documento.offer("Tarea 4");

        //Lista otra vez
        System.out.println("----------------------------------");
        for(String d : documento) {
            System.out.println(d);
        }
        System.out.println("----------------------------------");
        //Parecido a las filas que vimos en clase

    }
}