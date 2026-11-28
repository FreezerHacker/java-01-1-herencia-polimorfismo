package instruments;


public class WindInstrument extends Instrument {

    public WindInstrument(float price, String name) {

        super (price, name);


    }


    @Override
    public void play() {


        System.out.println("Està sonant un instrument de vienmto");

    }



}