package model;

public class Apple extends Food{

    private String colour;

    public Apple(int amount, double price, String colour){
        super(amount, price, true);
        this.colour = colour;
    }

    @Override
    public String getColour(){
        return colour;
    }

}
