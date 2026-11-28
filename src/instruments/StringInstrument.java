package instruments;


public class StringInstrument extends Instrument {

    public StringInstrument(float price, String name) {

        super (price, name);


    }


    @Override
    public void play() {


        System.out.println("Està sonant un instrument de cuerda");

    }



}