package models;

public class Par<K, V> {

    private K clave; 
    private V valor; 

    public void establecerClave(K clave) {
        this.clave = clave;
    }
    
    public K obtenerClave() {
        return this.clave; 
    }

    public void establecerValor(V valor) {
        this.valor = valor; 
    }

    public V obtenerValor() {
        return this.valor; 
    }

    @Override
    public String toString() {
        return "Clave: " + clave + " | " + "Valor: " + valor; 
    }
    
    
}