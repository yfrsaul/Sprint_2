package service;

import model.Discountable;
import model.Food;
import model.constants.Colour;
import model.constants.Discount;

import static model.constants.Discount.REDDISCOUNT;

public class ShoppingCart {
    private Food[] foods;

    public ShoppingCart(Food[] foods) {
        this.foods = foods;
    }
    public double priceWithoutDiscount(){

        double price = 0;

        for (int i = 0; i < foods.length; i++) {
            price = price + foods[i].getAmount() * foods[i].getPrice();
        }

        return price;
    }


    public double priceForVegetarianFood(){

        double price = 0;

        for (int i = 0; i < foods.length; i++) {
            if(foods[i].isVegetarian()) {
                price = price + foods[i].getAmount() * foods[i].getPrice();
            }
        }
        return price;

    }

    public double priceWithDiscount(){

        double price = 0;
        double discount = REDDISCOUNT;


        for (int i = 0; i < foods.length; i++) {
            price = price + foods[i].getAmount() * foods[i].getPrice() * (1 - discount / 100.0);
        }
        return price;
    }
}
