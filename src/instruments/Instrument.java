package instruments;

public abstract class Instrument {
    private float price;
    private String name;

    public Instrument(float price, String name) {
        this.name = name;
        this.price = price;


    }
    public abstract void play();
}
