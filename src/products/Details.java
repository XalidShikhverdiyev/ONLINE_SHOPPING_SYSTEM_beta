package products;

public abstract class Details {
    private String productName;
    private String productCode;
    private double price;
    private double discount;
    private double finalPrice;

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(double finalPrice) {
        this.finalPrice = finalPrice;
    }

    public Details(String productName, String productCode, double price, double discount) {
        setProductName(productName);
        this.productCode = productCode;
        this.price = price;
        this.discount = discount;
    }
    public Details(){

    }
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        if(productName == null || productName.trim().length() < 6){
            throw new IllegalArgumentException("Minimum uzunlq 6 olmalıdır!");

        }
        this.productName = productName;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public abstract boolean contain();
    public abstract boolean startswith();
    public abstract double finalPrice(double discount);
}
