package ecommerce;

import java.math.BigDecimal;
import java.util.*;

public class OrderedSearch {

   private TreeMap<BigDecimal, String> priceMap = new TreeMap<>();
   
   public OrderedSearch(Product[] products) {
       if (products == null) {
           return;
       }
       
       for (Product product : products) {
           if (product != null && product.getPrice() != null && product.getId() != null) {
               priceMap.put(product.getPrice(), product.getId());
           }
       }
   }
   
    //Find item or return "Item not found."
   public String findByPrice(BigDecimal price) {
       return priceMap.getOrDefault(price, "Item not found.");
   }
   
    //Return the closest value above the minimum amount
   public Map.Entry<BigDecimal, String> getCeilingItem(BigDecimal minimum) {
       return priceMap.ceilingEntry(minimum);
   }
   
   //Find most expensive item available under the specified value
   public Map.Entry<BigDecimal, String> getFloorItem(BigDecimal maxBudget) {
       return priceMap.floorEntry(maxBudget);
   }
   
   //Returns all items within a price window
   public NavigableMap<BigDecimal, String> getPricesInRange(BigDecimal minPrice, 
           BigDecimal maxPrice) {
       //Parameters: lowKey, lowInclusive, highKey, highInclusive
       return priceMap.subMap(minPrice, true, maxPrice, true);
   }
   
   //Print all prices ascending
   public void printAllAscending(int limit) {
       int count = 0;
       for (Map.Entry<BigDecimal, String> entry : priceMap.entrySet()) {
           if (count >= limit) {
               break;
           }
           System.out.println(entry.getValue() + ": $" + 
               entry.getKey().toPlainString());
           count++;
       }
   }
   
   //Print all prices descending
   public void printAllDescending(int limit) {
       NavigableMap<BigDecimal, String> reverseMap = priceMap.descendingMap();
       int count = 0;
       for (Map.Entry<BigDecimal, String> entry : reverseMap.entrySet()) {
           if (count >= limit) {
               break;
           }
           System.out.println(entry.getValue() + ": $" + 
               entry.getKey().toPlainString());
           count++;
       }
   }
}