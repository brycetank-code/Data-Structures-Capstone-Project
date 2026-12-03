package ecommerce;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class OrderedSearch {

   private TreeMap<BigDecimal, List<String>> priceMap = new TreeMap<>();
   
   public OrderedSearch(Product[] products) {
       if (products == null) {
           return;
       }
       
       for (Product product : products) {
           if (product != null && product.getPrice() != null && product.getId() != null) {
               BigDecimal normalizedPrice = normalizePrice(product.getPrice());
               List<String> ids = priceMap.get(normalizedPrice);
                if (ids == null) {
                    ids = new ArrayList<>();
                    priceMap.put(normalizedPrice, ids);
                }
                ids.add(product.getId());
           }
       }
   }
   
   //Makes sure all prices are two decimals
   private BigDecimal normalizePrice(BigDecimal price) {
       return price.setScale(2, RoundingMode.HALF_UP);
   }
    //Find item or return empty list
   public List<String> findByPrice(BigDecimal price) {
       if (price == null) return Collections.emptyList();
       return priceMap.getOrDefault(normalizePrice(price), Collections.emptyList());
   }
   
    //Return the closest value above the minimum amount
   public Map.Entry<BigDecimal, List <String>> getCeilingItem(BigDecimal minBudget) {
       if (minBudget == null) {
           return null;
       }
       return priceMap.ceilingEntry(normalizePrice(minBudget));
   }
   
   //Find most expensive item available under the specified value
   public Map.Entry<BigDecimal, List<String>> getFloorItem(BigDecimal maxBudget) {
       if (maxBudget == null) {
           return null;
       }
       return priceMap.floorEntry(normalizePrice(maxBudget));
   }
   
   //Returns all items within a price window
   public String getPricesInRange(BigDecimal minPrice, BigDecimal maxPrice) {
        if (minPrice == null || maxPrice == null) {
           return "";
       }
       
       // Parameters: lowKey, lowInclusive, highKey, highInclusive
       NavigableMap<BigDecimal, List<String>> sub = priceMap.subMap(
                normalizePrice(minPrice), true, normalizePrice(maxPrice), true);
       
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<BigDecimal, List<String>> entry : sub.entrySet()) {
            String formattedPrice = entry.getKey().toPlainString();
            for (String id : entry.getValue()) {
                if (sb.length() > 0) {
                    sb.append(System.lineSeparator());
                }
                sb.append("$").append(formattedPrice).append(": ").append(id);
            }
        }
        return sb.toString();
    }
   
   //Print all prices ascending
   public void printAllAscending(int limit) {
       printEntries(priceMap.entrySet(), limit);
   }
   
   //Print all prices descending
   public void printAllDescending(int limit) {
       printEntries(priceMap.descendingMap().entrySet(), limit);
   }
   
   private void printEntries(Set<Map.Entry<BigDecimal, List<String>>> entries, int limit) {
       int count = 0;
       for (Map.Entry<BigDecimal, List<String>> entry : entries) {
            String formattedPrice = entry.getKey().toPlainString();
            for (String id : entry.getValue()) {
                if (count >= limit) {
                    return;
                }
                System.out.println(id + ": $" + formattedPrice);
                count++;
            }
        }
   }
}  