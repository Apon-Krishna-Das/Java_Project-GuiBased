package entities;

public class PriceCalculator extends ProductList {

    @Override
    public String calculateWithCategory(int quantity, String productName, String selectedCategory) {

        for (int i = 0; i < rows.length; i++) {
            String currentProductName = rows[i][0];
            String currentCategory = rows[i][1];
            String currentPrice = rows[i][2];

            if (currentProductName.equalsIgnoreCase(productName)) {
                if (currentCategory.equalsIgnoreCase(selectedCategory)) {
                    int pricePerUnit = Integer.parseInt(currentPrice);
                    int totalPrice = pricePerUnit * quantity;

                    return "Product Name : " + currentProductName + "\n"
                            + "Unit Price : " + currentPrice + " TK\n"
                            + "Total Price : " + totalPrice + " TK\n"
                            + "Product Category : " + currentCategory + "\n";
                } else {
                    return "Category Missmatched";
                }
            }
        }
        return "Product not found";
    }
}
