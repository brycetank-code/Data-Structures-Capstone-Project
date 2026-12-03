package ecommerce;

import java.util.Arrays;
import java.util.Random;

//Created a binary search tree to find products by their ID; used to compare against the hash table in ProductCatalog
public class ProductCatalogBST{
    Node root;
    int size = 0;

    //Each node holds one product, with its ID as the key, and links to its left and right children
    private static class Node{
        String id;
        Product product;
        Node left;
        Node right;

        Node(String id, Product product){
            this.id = id;
            this.product = product;
        }
    }

    /*
    Copies the products and shuffles them before building the tree. generateData makes
    the IDs in order (AAA-00, AAA-01, ...), and if we inserted them in that order, every
    product would go to the right of the last one, and the tree would just turn into a
    linked list. Shuffling them first keeps the tree close to balanced
    */
    ProductCatalogBST(Product[] allProducts){
        Product[] products = Arrays.copyOf(allProducts, allProducts.length);
        shuffle(products);

        for (int i = 0; i < products.length; i++){
            Product p = products[i];
            if (p != null && p.getId() != null){
                insert(p.getId().trim().toUpperCase(), p);
            }
        }
    }

    /*
    Shuffles the products by going from the back of the array to the front and swapping
    each product with a random product at or before its position. Every order is equally
    likely this way. I did have to look this algorithm up (Fisher-Yates shuffle)
    */
    private void shuffle(Product[] products){
        Random rand = new Random();
        for (int i = products.length - 1; i > 0; i--){
            int randomPosition = rand.nextInt(i + 1);
            Product temp = products[i];
            products[i] = products[randomPosition];
            products[randomPosition] = temp;
        }
    }

    /*
    When adding a product, we start at the root and compare its ID with the current node's ID.
    If it is smaller, we go left, and if it is larger, we go right. We keep doing this until
    we find an empty spot, and that is where the new product goes. If the ID is already in the
    tree, we just replace the product
    */
    private void insert(String id, Product product){
        if (root == null){
            root = new Node(id, product);
            size++;
            return;
        }

        Node current = root;
        while (true){
            int comparison = id.compareTo(current.id);

            if (comparison == 0){
                current.product = product;
                return;
            }

            else if (comparison < 0){
                if (current.left == null){
                    current.left = new Node(id, product);
                    size++;
                    return;
                }
                current = current.left;
            }

            else{
                if (current.right == null){
                    current.right = new Node(id, product);
                    size++;
                    return;
                }
                current = current.right;
            }
        }
    }

    /*
    Searching follows the same path as inserting. We start at the root and go left if the ID
    is smaller and right if it is larger, cutting out one side of the tree with every comparison.
    If we reach an empty spot, then the product is not in the tree
    */
    Product findById(String id){
        if (id == null){
            throw new ProductNotFoundException("null");
        }

        String cleaned = id.trim().toUpperCase();
        Node current = root;

        while (current != null){
            int comparison = cleaned.compareTo(current.id);

            if (comparison == 0){
                return current.product;
            }

            else if (comparison < 0){
                current = current.left;
            }

            else{
                current = current.right;
            }
        }

        throw new ProductNotFoundException(cleaned);
    }

    //Returns the height of the tree, which shows how close to balanced the tree is (around log n is ideal)
    int height(){
        return height(root);
    }

    //Used for seeing which Big-O complexity the tree is closer to (log n or n). If the tree is balanced, it will be around log n, and if it is unbalanced, it will be closer to n
    private int height(Node node){
        if (node == null){
            return 0;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }
}