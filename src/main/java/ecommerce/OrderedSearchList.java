package ecommerce;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderedSearchList {

    private static class Node {
        BigDecimal key;
        List<String> values;
        Node prev;
        Node next;

        Node(BigDecimal key, String firstValue) {
            this.key = key;
            if (firstValue != null) {
                this.values = new ArrayList<>();
                this.values.add(firstValue);
            }
        }
    }

    private final Node head;
    private final Node tail;
    private int size;

    public OrderedSearchList() {
        head = new Node(null, null);
        tail = new Node(null, null);
        head.next = tail;
        tail.prev = head;
        size = 0;
    }

    public OrderedSearchList(Product[] products) {
        this(); // OrderedSearchList constructor call
        if (products == null) {
            return;
        }

        for (Product product : products) {
            if (product != null && product.getPrice() != null && product.getId() != null) {
                put(product.getPrice(), product.getId());
            }
        }
    }
    
    //Add an item by price and id
    public void put(BigDecimal price, String id) {
        if (price == null || id == null) {
            return;
        }

        Node current = head.next;
        while (current != tail && current.key.compareTo(price) < 0) {
            current = current.next;
        }

        // Add id to node's list if price already exists
        if (current != tail && current.key.compareTo(price) == 0) {
            current.values.add(id);
            size++;
            return;
        }

        // Insert new price in order
        Node newNode = new Node(price, id);
        newNode.prev = current.prev;
        newNode.next = current;
        current.prev.next = newNode;
        current.prev = newNode;
        size++;
    }
    
    // Find items with a specific price
    public List<String> get(BigDecimal price) {
        Node node = findNode(price);
        return (node != null) ? new ArrayList<>(node.values) : Collections.emptyList();
    }
    
    // Find all items by a certain price
    public List<String> findByPriceRange(BigDecimal min, BigDecimal max) {
        if (min == null || max == null || min.compareTo(max) > 0) {
            return Collections.emptyList();
        }

        List<String> results = new ArrayList<>();
        Node current = head.next;

        // Skip nodes strictly less than min
        while (current != tail && current.key.compareTo(min) < 0) {
            current = current.next;
        }

        // Collect all product IDs in range
        while (current != tail && current.key.compareTo(max) <= 0) {
            results.addAll(current.values);
            current = current.next;
        }

        return results;
    }
    
    //Return size of inventory;
    public int size() {
        return size;
    }
    
    // Helper method to retrieve prices
    private Node findNode(BigDecimal price) {
        if (price == null) {
            return null;
        }

        Node current = head.next;
        while (current != tail) {
            int compare = current.key.compareTo(price);
            if (compare == 0) {
                return current;
            } else if (compare > 0) {
                break;
            }
            current = current.next;
        }
        return null;
    }
}