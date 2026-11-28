package instruments;


public class WindInstrument extends Instrument {

    static {
        System.out.println("Clase WindInsdturment cargada");

    }

    public WindInstrument(float price, String name) {

        super (price, name);


    }


    @Override
    public void play() {


        System.out.println("Està sonant un instrument de vienmto");

    }



}