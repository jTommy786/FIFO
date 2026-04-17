import javax.tools.DocumentationTool;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Documento> cola = new ArrayList<>();
        Impresora impresora = new Impresora();

        String nombre;

        cola.add(new Documento("Doc1.pdf", 1));

        cola.add(new Documento("Doc2.pdf", 12));

        cola.get(0).nombre = "Pe1.pdf";
        cola.get(1).nombre = "Pe2.pdf";

        impresora.AgregarCola(cola.get(0));
        impresora.AgregarCola(cola.get(1));

        String nombreDoc1 = cola.get(0).nombre;
        String nombreDoc2 = cola.get(1).nombre;

        impresora.Estado(nombreDoc2);

        impresora.Ordenar();

        impresora.Impresion(nombreDoc1);
    }
}