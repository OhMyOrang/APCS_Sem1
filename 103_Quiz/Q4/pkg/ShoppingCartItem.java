package pkg;
import java.util.*;

public class ShoppingCartItem {
        private String itemName = "Nothing";
        private double itemCost = 0;
        private int itemAmt = 0;
        
        public ShoppingCartItem() {
            itemName = "Nothing";
            itemCost = 0;
            itemAmt = 0;
        }
        
        public ShoppingCartItem(String itemName, double itemCost, int itemAmt) {
            this.itemName = itemName;
            this.itemCost = itemCost;
            this.itemAmt = itemAmt;
        }
        
        public void cartToString() {
            System.out.println("You have " + itemAmt + " of " + itemName + " for $" + itemCost + " each.");
        }
        
        public String getItemName() {
            return itemName;
        }
        public double getQuantity() {
            return itemAmt;
        }
        public double getTotalCost() {
            return itemAmt*itemCost;
        }
        public double getTotalWithTax() {
            return getTotalCost()*1.12;
        }
        public double quantityToCostCalculator(int itemAmt) {
            return this.itemCost*itemAmt;
        }
        
        public boolean compareItemCost(ShoppingCartItem outsider) {
            if (itemCost < outsider.itemCost) {
                return true;
            } else {
                return false;
            }
        }
        
        public ShoppingCartItem copyCart() {
            return this;
        }
}
