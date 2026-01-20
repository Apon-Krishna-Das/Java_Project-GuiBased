package entities;

public abstract class ProductList {
    protected String[] type = { "Electronic", "Accessories", "Software", "E-Services" };
    protected String[] col = { "Name", "Category", "Price", "Quantity" };
    protected String[][] rows = {
            { "PC Charger", "Electronic", "1500", "1000" },
            { "USB Cable", "Accessories", "300", "1000" },
            { "Mouse", "Accessories", "450", "1000" },
            { "Keyboard", "Accessories", "900", "1000" },
            { "Antivirus", "Software", "1200", "1000" },
            { "MS Office", "Software", "2500", "1000" },
            { "Remote Fix", "E-Services", "800", "1000" },
            { "Web Storage", "E-Services", "999", "1000" },
            { "Headphones", "Accessories", "1200", "1000" },
            { "Webcam", "Accessories", "1800", "1000" },
            { "Power Bank", "Electronic", "2200", "1000" },
            { "Laptop Stand", "Accessories", "750", "1000" },
            { "Printer", "Electronic", "8500", "1000" },
            { "Editing Tools", "Software", "3000", "1000" },
            { "VPN Service", "E-Services", "1500", "1000" },
            { "Web Hosting", "E-Services", "2500", "1000" }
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