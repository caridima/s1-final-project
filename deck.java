import java.util.ArrayList;

public class deck {
    public ArrayList<Integer> cards = new ArrayList<Integer>();
    public deck() {
        for(int i = 0; i != 4; i++) {
            for( int x = 0; x!=13; x++){
                cards.add((x+1));
            }
        }
    }
    public ArrayList<Integer> p1cards = new ArrayList<Integer>();
    public ArrayList<Integer> p2cards = new ArrayList<Integer>();
}


