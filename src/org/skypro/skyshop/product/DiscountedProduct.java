package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    public double basePrice;
    public int discount;

    public DiscountedProduct(String name) {
        super(name);
    }

    public DiscountedProduct(String name, double basePrice, int discount) {
        super(name);
        this.basePrice = basePrice;
        this.discount = discount;

    }
    @Override
    public boolean isSpecial(){
        return true;
    }

    @Override
    public int getPrice() {
        return (int) (basePrice - (basePrice * discount / 100.0));

    }


}
  //  }
//}
