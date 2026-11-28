package instruments;


public class PercussionInstrument extends Instrument {

    static {
        System.out.println("Clase PercussionInstrument cargada");

    }

    public PercussionInstrument(float price, String name) {

        super (price, name);


    }


    @Override
    public void play() {


        System.out.println("Està sonant un instrument de percussió");

    }





}
