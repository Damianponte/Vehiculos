public class Moto extends Vehiculo implements Vendible{
    //📌 Clase Moto (hereda de Vehiculo e implementa Vendible):
    // atributos → private int cilindrada, private boolean deportiva;

    // métodos → Constructor(marca, modelo, precioBase, cilindrada, deportiva),
    // calcularPrecioFinal(), mostrarDetalles();

    private int cilindrada;
    private boolean deportiva;

    public Moto(String marca, String modelo, double precioBase, int cilindrada, boolean deportiva) {

        super(marca, modelo, precioBase);
        if (precioBase < 0) {
            throw new IllegalArgumentException("la cilindrada no puede ser negativo");
        }
        this.cilindrada = cilindrada;
        this.deportiva = deportiva;

    }

    @Override
    public double calcularPrecioFinal() {

        double precioFinal = getPrecioBase();

        if (deportiva) {
            precioFinal += 2000;
        }

        // Según cilindrada
        if (cilindrada > 500) {
            precioFinal += 1000;
        } else if (cilindrada < 125) {
            precioFinal -= 500;
        }

        return precioFinal;
    }


    @Override
    public  void mostrarDetalles(){
        System.out.println("la moto de la marca: " + getMarca() +
                " modelo: " + getModelo()  +
                " con : " + cilindrada + " de cilindrada" +
                " cuesta: " + calcularPrecioFinal());

    }




}
