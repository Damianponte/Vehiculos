public class Coche extends Vehiculo implements  Vendible{

// atributos → private int numeroPuertas, private boolean electrico;
// métodos → Constructor(marca, modelo, precioBase, numeroPuertas, electrico),
// calcularPrecioFinal(), mostrarDetalles();

    private int numeroPuertas;
    private boolean electrico;


    public Coche(String marca, String modelo, double precioBase, int numeroPuertas, boolean electrico) {
        super(marca, modelo, precioBase);
        this.numeroPuertas = numeroPuertas;
        this.electrico = electrico;
    }
    @Override
    public double calcularPrecioFinal(){
        double precioFinal = getPrecioBase();


        if (numeroPuertas > 3) {
            precioFinal += 1000;
        }

        if (electrico) {
            precioFinal -= 2000;
        }

        return precioFinal;

    }

    @Override
    public  void mostrarDetalles(){
        System.out.println("el vehiculo de la marca: " + getMarca() +
           " modelo: " + getModelo()  +
                " cuesta: " + calcularPrecioFinal());

    }
}
