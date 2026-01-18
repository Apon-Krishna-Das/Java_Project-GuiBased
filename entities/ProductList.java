package entities;

public abstract class ProductList {
    protected String[] type = { "Electronic", "Accessories", "Software", "Online services" };
    protected String[] col = { "Product Name", "Category", "Price" };
    protected String[][] rows = {
            { "Laptop Charger", "Electronic", "1500" },
            { "USB Cable", "Accessories", "300" },
            { "Mouse", "Accessories", "450" },
            { "Keyboard", "Accessories", "900" },
            { "Antivirus", "Software", "1200" },
            { "MS Office", "Software", "2500" },
            { "Online Repair", "Online services", "800" },
            { "Cloud Storage", "Online services", "999" },
            { "Headphones", "Accessories", "1200" },
            { "Webcam", "Accessories", "1800" },
            { "Power Bank", "Electronic", "2200" },
            { "Laptop Stand", "Accessories", "750" },
            { "Printer", "Electronic", "8500" },
            { "Video Editing Tools", "Software", "3000" },
            { "VPN Service", "Online services", "1500" },
            { "Website Hosting", "Online services", "2500" }
    };

    public abstract String calculateWithCategory(int quantity, String productName, String selectedCategory);

    public String[] getType() {
        return type;
    }

    public String[] getCol() {
        return col;
    }

    public String[][] getRows() {
        return rows;
    }
}