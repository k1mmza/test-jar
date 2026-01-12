package logic;

import java.util.ArrayList;

public class UnitDeck {

    private ArrayList<CardCounter> cardsInDeck = new ArrayList<CardCounter>();
    private String deckName;

    public UnitDeck(String deckName){
        this.cardsInDeck = new ArrayList<CardCounter>();
        setDeckName(deckName);
    }
    public ArrayList<CardCounter> getCardsInDeck() {
        return cardsInDeck;
    }

    public void setCardsInDeck(ArrayList<CardCounter> cardsInDeck) {
        this.cardsInDeck = cardsInDeck;
    }

    public String getDeckName() {
        return deckName;
    }

    public void setDeckName(String deckName) {
        if(!deckName.isBlank()){
            this.deckName = deckName;
        } else {
            this.deckName = "Untitled Deck";
        }
    }

    public void addCard(UnitCard newCard, int count){
        if(count <= 0 || newCard == null){
            return;
        }
        for(CardCounter cc : cardsInDeck){
            if(cc.getCard().equals(newCard)){
                cc.setCount(count + cc.getCount());
                return;
            }
        }

        CardCounter newCounter = new CardCounter(newCard, count);
        cardsInDeck.add(newCounter);
    }

    public void removeCard(UnitCard toRemove, int count){
        if(count <= 0 || toRemove == null){
            return;
        }
        if(count >= 1) {
            for(int i = 0; i < cardsInDeck.size(); i++) {
                if(cardsInDeck.get(i).getCard().equals(toRemove)) {
                    int newCount = cardsInDeck.get(i).getCount() - count;
                    if(newCount < 0) {
                        cardsInDeck.remove(cardsInDeck.get(i));
                    }else {
                        cardsInDeck.get(i).setCount(newCount);
                    }
                }
            }
            return;
        }else {
            return;
        }
    }

    public int cardCount(){
        int total = 0;
        for(int i = 0; i < cardsInDeck.size(); i++) {
            total = total + cardsInDeck.get(i).getCount();
        }
        return total;
    }

    public boolean existsInDeck(UnitCard card){
        if(cardsInDeck == null || card == null){
            return false;
        }
        for(CardCounter cc : cardsInDeck){
            if(cc.getCard().equals(card)){
                return cc.getCount() > 0;
            }
        }
        return false;
    }

    public boolean equals(UnitDeck other){
        if (other == null) {
            return false;
        }
        return this.deckName.equals(other.deckName);
    }

}
