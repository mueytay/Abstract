package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.searchable.SearchEngine;
import org.skypro.skyshop.searchable.Searchable;

import java.util.Arrays;


public class App {
    public static void main(String[] args) {
        ProductBasket productbasket = new ProductBasket();
        SearchEngine engine = new SearchEngine(5);

        Product product1 = new SimpleProduct("яблоко", 50);
        Product product2 = new SimpleProduct("персик", 80);
        FixPriceProduct product3 = new FixPriceProduct("помидор");
        Product product4 = new SimpleProduct("авокадо", 95);
        // Product product5= new SimpleProduct("лук", 20);
        DiscountedProduct product5 = new DiscountedProduct("dicounted лук", 20, 10);
        // Product product6 = new Product("jjj", 77);
        engine.add(new Article("как выбрать Овощи", "Смотри витрину"));
        engine.add(new Article("как выбрать арбуз", "Смотри витрину"));
        engine.add(new SimpleProduct("яблоко", 50));
        engine.add(new SimpleProduct("персик", 55));
        engine.add(new SimpleProduct("арбуз", 60));
        engine.add(new SimpleProduct("дыня", 58));
        engine.add(new SimpleProduct("авокадо", 59));

        productbasket.addProduct(product1);
        productbasket.addProduct(product2);
        productbasket.addProduct(product3);
        productbasket.addProduct(product4);
        productbasket.addProduct(product5);


        // productbasket.addProduct(product6);

        productbasket.printBasket();
        System.out.println(product5.getName() + " скидка " + product5.discount + " %");
        System.out.println(product3.getName() + " фиксированная цена " + product3.getPrice());
        System.out.println("есть ли молоко" + productbasket.presentsProduct("молоко"));
        productbasket.clean();
        productbasket.printBasket();
        System.out.println("Поиск 'яблоко'");
        Searchable[] results = engine.search("яблоко");
        int count =0;
        for (Searchable item:results){
            if(item !=null){
                System.out.println(item.getStringRepresentation());
                count++;
            }
        }

        System.out.println("Поиск 'арбуз'");
        Searchable[] results1 = engine.search("арбуз");

        for (Searchable item:results1){
            if(item !=null){
                System.out.println(item.getStringRepresentation());
                count++;
            }
        }


            }

        }



