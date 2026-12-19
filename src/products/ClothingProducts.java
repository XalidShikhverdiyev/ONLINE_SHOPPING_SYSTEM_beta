package products;

public class ClothingProducts extends Details{
    private String size;
    private String material;

    public ClothingProducts(String productName, String productCode, double price, double discount, String size, String material) {
        super(productName, productCode, price, discount);
        this.size = size;
        this.material = material;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public boolean contain() {
        if(super.getProductName().contains("Lap")){
            return true;
        }
        return false;
    }

    @Override
    public boolean startswith() {
        if(super.getProductCode().startsWith("PRD")){
            return true;
        }
        return false;
    }

    @Override
    public double finalPrice(double discount) {
        if(super.getPrice() < discount){
            throw new IllegalArgumentException("Endirim qiymətdən yüksək olmalıdır");
        }
        return getPrice() - discount;
    }

    public boolean sizeEqual(){
        if(getSize().equalsIgnoreCase("LARGE")){
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "ClothingProducts{" +
                " Product Name " + getProductName() +
                " Product Code " + getProductCode() +
                " Price " + getPrice() +
                " Size " + getSize() +
                " Material " + getMaterial() +
                " Discount " + getDiscount() + ", Final Price ";
    }
}
