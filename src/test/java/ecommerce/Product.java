package ecommerce;

import java.math.BigDecimal;

//Gives every product 3 attributes; price and rating are random while id is incremental
class Product{
    String id;
    BigDecimal price;
    BigDecimal rating;

     public Product(String id, BigDecimal price, BigDecimal rating){
        this.id = id;
        this.price = price;
        this.rating = rating;
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        if (id != null && !id.isEmpty()) {
            this.id = id;
        }
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    
    public BigDecimal getRating() {
        return rating;
    }
    
    public void setRating(BigDecimal rating) {
        this.rating = rating;
    } 
}