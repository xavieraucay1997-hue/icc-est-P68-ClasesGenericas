package models;

public class Caja<T> {
    private T objeto;

    public void guardar(T objeto) {
        this.objeto = objeto; 
    }

    public T obtener() {
        return this.objeto;
    }

    @Override
    public String toString() {
        return "Caja de " + objeto + " = ";
    }

    
}