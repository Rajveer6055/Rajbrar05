/*
 * Name: Rajveer Singh Brar
 * Date: July 24, 2026
 * Description: PerishableProduct class inherits from Product.
 * Adds expiry date information for products that can expire.
 */

import java.time.LocalDate;


public class PerishableProduct extends Product {

    private LocalDate expiryDate;


    // Default constructor
    public PerishableProduct() {

        super();

        this.expiryDate = LocalDate.now();
    }


    // Parameterized constructor
    public PerishableProduct(String sku, String productName,
                             double unitCost, double salePrice,
                             int quantityOnHand, int quantityNeeded,
                             String specialInstructions,
                             LocalDate expiryDate) {

        super(sku, productName, unitCost, salePrice,
                quantityOnHand, quantityNeeded,
                specialInstructions);

        setExpiryDate(expiryDate);
    }


    // Getter for expiry date
    public final LocalDate getExpiryDate() {

        return expiryDate;
    }


    // Setter for expiry date
    public final void setExpiryDate(LocalDate expiryDate) {

        if (expiryDate != null) {

            this.expiryDate = expiryDate;

        } else {

            throw new IllegalArgumentException(
                    "Expiry date cannot be empty.");
        }
    }


    // Overridden display function
    @Override
    public String toString() {

        return super.toString()
                + "\nExpiry Date: " + expiryDate;
    }
}