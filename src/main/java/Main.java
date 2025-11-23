import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {
        public static void main(String[] args) {
            Food meat = new Meat(5,100);
            Apple redApple = new Apple(10, 50, Colour.RED);
            Apple greenApple = new Apple(8, 60, Colour.GREEN);

            Food[] foods = {meat, redApple, greenApple};
            ShoppingCart shoppingCart = new ShoppingCart(foods);

            System.out.println("Сумма без скидки: " + shoppingCart.priceWithoutDiscount());
            System.out.println("Сумма вегетарианских без скидки: " + shoppingCart.priceForVegetarianFood());
            System.out.println("Сумма со скидкой: " + shoppingCart.priceWithDiscount());
        }

    }

