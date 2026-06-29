package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;


public class App {
    public static void main(String[] args) {
        ProductBasket productbasket = new ProductBasket();

        Product product1 = new SimpleProduct("яблоко", 50);
        Product product2 = new SimpleProduct("персик", 80);
        FixPriceProduct product3 = new FixPriceProduct("помидор");
        Product product4 = new SimpleProduct("авокадо", 95);
       // Product product5= new SimpleProduct("лук", 20);
        DiscountedProduct product5 = new DiscountedProduct("dicounted лук",20,10);
       // Product product6 = new Product("jjj", 77);
        productbasket.addProduct(product1);
        productbasket.addProduct(product2);
        productbasket.addProduct(product3);
        productbasket.addProduct(product4);
        productbasket.addProduct(product5);


       // productbasket.addProduct(product6);

        productbasket.printBasket();
        System.out.println(product5.getName()+" скидка "+product5.discount+" %");
        System.out.println(product3.getName()+ " фиксированная цена "+ product3.getPrice());
        System.out.println("есть ли молоко"+ productbasket.presentsProduct("молоко"));
        productbasket.clean();
        productbasket.printBasket();


    }

}

