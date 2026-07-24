/*
 * Name: Rajveer Singh Brar
 * Date: July 24, 2026
 * Description: Product class for a retail store system.
 * Stores product information and validates product data.
 */

public class Product {

    private String sku;
    private String productName;
    private double unitCost;
    private double salePrice;
    private int quantityOnHand;
    private int quantityNeeded;
    private String specialInstructions;


    // Default constructor
    public Product() {
        this.sku = "00000000";
        this.productName = "Unknown Product";
        this.unitCost = 0.0;
        this.salePrice = 0.0;
        this.quantityOnHand = 0;
        this.quantityNeeded = 0;
        this.specialInstructions = "None";
    }


    // Parameterized constructor
    public Product(String sku, String productName, double unitCost,
                   double salePrice, int quantityOnHand,
                   int quantityNeeded, String specialInstructions) {

        setSku(sku);
        setProductName(productName);
        setUnitCost(unitCost);
        setSalePrice(salePrice);
        setQuantityOnHand(quantityOnHand);
        setQuantityNeeded(quantityNeeded);
        setSpecialInstructions(specialInstructions);
    }


    // Getter and Setter for SKU
    public final String getSku() {
        return sku;
    }

    public final void setSku(String sku) {

        if (sku != null && sku.matches("\\d{8,}")) {
            this.sku = sku;
        } else {
            throw new IllegalArgumentException(
                    "SKU must contain at least 8 digits.");
        }
    }


    // Getter and Setter for Product Name
    public final String getProductName() {
        return productName;
    }


    public final void setProductName(String productName) {

        if (productName != null && !productName.trim().isEmpty()) {
            this.productName = productName;
        } else {
            throw new IllegalArgumentException(
                    "Product name cannot be blank.");
        }
    }


    // Getter and Setter for Unit Cost
    public final double getUnitCost() {
        return unitCost;
    }


    public final void setUnitCost(double unitCost) {

        if (unitCost >= 0) {
            this.unitCost = unitCost;
        } else {
            throw new IllegalArgumentException(
                    "Unit cost cannot be negative.");
        }
    }


    // Getter and Setter for Sale Price
    public final double getSalePrice() {
        return salePrice;
    }


    public final void setSalePrice(double salePrice) {

        if (salePrice >= 0) {
            this.salePrice = salePrice;
        } else {
            throw new IllegalArgumentException(
                    "Sale price cannot be negative.");
        }
    }


    // Getter and Setter for Quantity On Hand
    public final int getQuantityOnHand() {
        return quantityOnHand;
    }


    public final void setQuantityOnHand(int quantityOnHand) {

        if (quantityOnHand >= 0) {
            this.quantityOnHand = quantityOnHand;
        } else {
            throw new IllegalArgumentException(
                    "Quantity cannot be negative.");
        }
    }


    // Getter and Setter for Quantity Needed
    public final int getQuantityNeeded() {
        return quantityNeeded;
    }


    public final void setQuantityNeeded(int quantityNeeded) {

        if (quantityNeeded >= 0) {
            this.quantityNeeded = quantityNeeded;
        } else {
            throw new IllegalArgumentException(
                    "Quantity needed cannot be negative.");
        }
    }


    // Getter and Setter for Special Instructions
    public final String getSpecialInstructions() {
        return specialInstructions;
    }


    public final void setSpecialInstructions(String specialInstructions) {

        this.specialInstructions = specialInstructions;
    }


    // Display product information
    @Override
    public String toString() {

        return "SKU: " + sku +
                "\nProduct Name: " + productName +
                "\nUnit Cost: $" + unitCost +
                "\nSale Price: $" + salePrice +
                "\nQuantity on hand: " + quantityOnHand +
                "\nQuantity Needed: " + quantityNeeded +
                "\nSpecial Instructions: " + specialInstructions;
    }
}