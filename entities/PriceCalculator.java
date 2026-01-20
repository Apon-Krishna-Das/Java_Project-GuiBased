package entities;

public class PriceCalculator extends ProductList {

    @Override
    public String calculateWithCategory(int quantity, String productName, String selectedCategory) {
        for (int i = 0; i < rows.length; i++) {
            if (rows[i][0].toUpperCase().equals(productName.trim().toUpperCase())) {
                if (rows[i][1].toUpperCase().equals(selectedCategory.trim().toUpperCase())) {
                    int pricePerUnit = Integer.parseInt(rows[i][2]);
                    int totalPrice = pricePerUnit * quantity;

                    return "  Product Name : " + rows[i][0] + "\n"
                            + "  Unit Price : " + rows[i][2] + " TK\n"
                            + "  Total Price : " + totalPrice + " TK\n"
                            + "  Product Category : " + rows[i][1] + "\n";
                } else {
                    return "Category Missmatched";
                }
            }
        }
        return "";
    }

    public boolean reduceStock(String productName, int quantity) {
        for (int i = 0; i < rows.length; i++) {
            if (rows[i][0].toUpperCase().equals(productName.trim().toUpperCase())) {
                int currentStock = Integer.parseInt(rows[i][3]);
                if (currentStock >= quantity) {
                    rows[i][3] = String.valueOf(currentStock - quantity);
                    return true;
                }
            }
        }
        return false;
    }

    public int getStock(String productName) {
        for (int i = 0; i < rows.length; i++) {
            if (rows[i][0].toUpperCase().equals(productName.trim().toUpperCase())) {
                return Integer.parseInt(rows[i][3]);
            }
        }
        return -1;
    }

    public void updateStock(String productName, int diff) {
        for (int i = 0; i < rows.length; i++) {
            if (rows[i][0].toUpperCase().equals(productName.trim().toUpperCase())) {
                int currentStock = Integer.parseInt(rows[i][3]);
                rows[i][3] = String.valueOf(currentStock - diff);
                break;
            }
        }
    }
}