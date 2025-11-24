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

            double without = shoppingCart.priceWithoutDiscount();
            double vegetarian = shoppingCart.priceForVegetarianFood();
            double withDisc = shoppingCart.priceWithDiscount();

            System.out.printf("Сумма без скидки: %f %n", without);
            System.out.printf("Сумма вегетарианских продуктов: %f %n", vegetarian);
            System.out.printf("Сумма со скидкой: %f %n", withDisc);
        }

    }

