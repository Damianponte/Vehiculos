public abstract class Vehiculo {
    //Clase Vehiculo:
    // atributos → protected String marca, protected String modelo,
    // protected double precioBase, protected final int matricula (no cambia),
    // private static int contador;

    // métodos → Constructor(marca, modelo, precioBase),
    // getMarca(), getModelo(), getPrecioBase(), getMatricula(), abstract mostrarDetalles();


    private String marca;
    private String modelo;
    private double precioBase;
    private final int matricula;
    private static int contador=0;


    public Vehiculo(String marca, String modelo, double precioBase) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio base no puede ser negativo");
        }

        this.marca = marca;
        this.modelo = modelo;
        this.precioBase = precioBase;

        contador++;
        this.matricula = contador;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getMatricula() {
        return matricula;
    }

    public static int getContador() {
        return contador;
    }

    public abstract void mostrarDetalles();


}
