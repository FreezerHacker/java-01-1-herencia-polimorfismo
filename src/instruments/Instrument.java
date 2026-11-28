package instruments;

public abstract class Instrument {


    protected float price;
    protected String name;


    public Instrument(float price, String name) {

        this.name = name;
        this.price = price;


    }

    public abstract void play();


}
