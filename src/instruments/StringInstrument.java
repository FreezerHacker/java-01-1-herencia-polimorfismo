package instruments;


public class StringInstrument extends Instrument {

    static {
        System.out.println("Clase StringInstrument cargada");

    }

    public StringInstrument(float price, String name) {

        super (price, name);


    }


    @Override
    public void play() {


        System.out.println("Està sonant un instrument de cuerda");

    }

    public static void info() {
        System.out.println("Info de StringInstrument");
    }



}