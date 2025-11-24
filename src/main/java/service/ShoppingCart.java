package service;

import model.Discountable;
import model.Food;
import model.constants.Colour;
import model.constants.Discount;

import static model.constants.Discount.RED_DISCOUNT;

public class ShoppingCart {
    private Food[] foods;

    public ShoppingCart(Food[] foods) {
        this.foods = foods;
    }

    public double priceWithoutDiscount() {

        double price = 0;

        for (Food i : foods) {
            price += i.getAmount() * i.getPrice();
        }
        return price;
    }

    public double priceForVegetarianFood(){

        double price = 0;

        for (Food i : foods) {
            if(i.isVegetarian()) {
                price += i.getAmount() * i.getPrice();
            }
        }
        return price;

    }

    public double priceWithDiscount(){

        double price = 0;

        for (Food i : foods) {
            double discount = i.getDiscount();
            price += i.getAmount() * i.getPrice() * (1 - discount / 100.0);
        }
        return price;
    }
}
