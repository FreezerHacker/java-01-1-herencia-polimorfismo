package instruments;

public class Main {
    public static void main(String[] args) {

    Instrument miPercussionInstrument = new PercussionInstrument(18.99f, "Drum");
    Instrument miStringInstrument = new StringInstrument(29.25f, "Guitar");
    Instrument miWindInstrument = new WindInstrument(999.7f, "Flute");


        miPercussionInstrument.play();
        miStringInstrument.play();
        miWindInstrument.play();

        }




    }



