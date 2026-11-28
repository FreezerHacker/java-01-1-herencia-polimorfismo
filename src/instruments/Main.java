package instruments;

public class Main {
    public static void main(String[] args) {

        StringInstrument.info();
    Instrument miPercussionInstrument = new PercussionInstrument(18.99f, "Drum");
        Instrument otroTambor = new PercussionInstrument(25.5f, "Bongo");
    Instrument miStringInstrument = new StringInstrument(29.25f, "Guitar");
    Instrument miWindInstrument = new WindInstrument(999.7f, "Flute");


        miPercussionInstrument.play();
        miStringInstrument.play();
        miWindInstrument.play();

        }




    }



