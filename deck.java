import java.util.ArrayList;

public class deck {
    public ArrayList<Integer> cards = new ArrayList<Integer>();
    public ArrayList<Integer> p1cards = new ArrayList<Integer>();
    public ArrayList<Integer> p2cards = new ArrayList<Integer>();
    public deck() {
        for(int i = 0; i != 4; i++) {
            for( int x = 0; x!=13; x++){
                cards.add((x+1));
            }
        }

    }

    public void deal(){
    
    for(int y = 0; y != 26; y++){
        //import math random
        int x= (int)(Math.random())*52-y;
        p1cards.add(cards.get(x));
        cards.remove(x);

    }
    for(int i=0; i!=26; i++){
        p1cards.add(cards.get(i));
        cards.remove(i);
    }
}
    public void war(){
        {
            
        }
    }
}

