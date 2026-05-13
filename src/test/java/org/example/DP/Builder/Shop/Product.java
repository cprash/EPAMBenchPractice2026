package org.example.DP.Builder.Shop;

/*
* Create a Class with data members both required and optional.
* Create Getters and Setters for each of them as well as override the toString method
* Create a private constructor of the outer class with Builder as argument ,
* assign current object values from the builder object;
*
* Now create a static inner Builder inner class .
* And copy the similar data member as in outer class .
* Create a constructor for required data members and setter methods for optional ones.
* Create a build method which will create a new Product object and pass the current object as parameter
* to Outer class private constructor
* */
public class Product {
    private String name;
    private double price;
    private String description;
    private String category;
    private double discount;
    private boolean freeShipping;
    private int stock;

    private Product(ProductBuilder pb) {
        this.name = pb.name;
        this.price = pb.price;
        this.category = pb.category;
        this.description = pb.description;
        this.discount = pb.discount;
        this.freeShipping = pb.freeShipping;
        this.stock = pb.stock;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public boolean isFreeShipping() {
        return freeShipping;
    }

    public void setFreeShipping(boolean freeShipping) {
        this.freeShipping = freeShipping;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", description='" + description + '\'' +
                ", category='" + category + '\'' +
                ", discount=" + discount +
                ", freeShipping=" + freeShipping +
                ", stock=" + stock +
                '}';
    }

     public static class ProductBuilder{
         private String name;
         private double price;
         private String description;
         private String category;
         private double discount;
         private boolean freeShipping;
         private int stock;

         public ProductBuilder(String name, double price) {
             this.name = name;
             this.price = price;
         }

         public ProductBuilder setDescription(String description) {
             this.description = description;
             return this;
         }

         public ProductBuilder setCategory(String category) {
             this.category = category;
             return this;
         }

         public ProductBuilder setFreeShipping(boolean freeShipping) {
             this.freeShipping = freeShipping;
             return this;
         }

         public ProductBuilder setDiscount(double discount) {
             this.discount = discount;
             return this;
         }

         public ProductBuilder setStock(int stock) {
             this.stock = stock;
             return this;
         }

         public Product build(){
             return new Product(this);
         }
     }
}
