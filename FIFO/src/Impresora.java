import java.util.Stack;

public class Impresora {

    Stack<Documento> colaImpresion1 = new Stack<>();
    Stack<Documento> colaImpresion2 = new Stack<>();

    public void AgregarCola(Documento documento){
        colaImpresion1.push(documento);
    }
    public void Ordenar(){
        colaImpresion2.push(colaImpresion1.pop());
    }

    public void Impresion(String nombreDoc){

        colaImpresion2.pop();
        System.out.println("Se ha impreso el doc: "+nombreDoc);

    }
    public void Estado(String nombreOG){

        System.out.println("El ultimo es: "+nombreOG);

    }
}
