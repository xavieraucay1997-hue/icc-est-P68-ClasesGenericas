import models.Caja;
import models.Par;

public class App {
    public static void main(String[] args) throws Exception {

        System.out.println("PRACTICA DE CLASES GENÉRICAS ");
        System.out.println("Uso de Caja<T>");
        
        Caja<String> texto = new Caja<>();
        texto.guardar("texto");
        System.out.println(texto + "Hola mundo");

        Caja<Integer> numero = new Caja<>();
        numero.guardar(100);
        System.out.println(numero + "entero");

        Caja<Double> decimal = new Caja<>();
        decimal.guardar(9.75);
        System.out.println(decimal + "decimal");

        boolean textoEstaVacia = (texto.obtener() == null);
        System.out.println("¿La caja de texto esta vacia?: " + textoEstaVacia);
        System.out.println();
        System.out.println("Uso de Par<K, V> ");
        
        Par<Integer, String> par1 = new Par<>();
        par1.establecerClave(1);
        par1.establecerValor("Juan Pérez");
        System.out.println(par1);

        Par<String, Integer> par2 = new Par<>();
        par2.establecerClave("Edad");
        par2.establecerValor(20);
        System.out.println(par2);

        Par<String, Double> par3 = new Par<>();
        par3.establecerClave("Promedio");
        par3.establecerValor(8.75);
        System.out.println(par3); 
    }
}


