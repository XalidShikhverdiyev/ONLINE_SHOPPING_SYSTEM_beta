package products;

public class ElectronicsProduct extends Details{
    private double warranty;

    public ElectronicsProduct(String productName, String productCode, double price, double warranty, double discount) {
        super(productName, productCode, price , discount);
        this.warranty = warranty;
    }

    public double getWarranty() {
        return warranty;
    }

    public void setWarranty(double warranty) {
        this.warranty = warranty;
    }


    @Override
    public boolean contain(){
        if(super.getProductName().contains("Lap")){
            return true;
        }
        return false;
    }

    @Override
    public boolean startswith(){
        if(super.getProductCode().startsWith("PRD")){
            return true;
        }
        return false;
    }

    @Override
    public double finalPrice(double discount){
        if(getPrice() < discount){
            throw new IllegalArgumentException("Endirim qiymətdən yüksək olmalıdır");
        }
        return getPrice() - discount;
    }

    @Override
    public String toString() {
        return "ElectronicsProduct{" +
                " Product Name: " + getProductName() + "," +
                " Product Code: " + getProductCode() + "," +
                " Price: " + getPrice() + "," +
                " Warranty: " + getWarranty() + " years" + "," +
                " Discount: " + getDiscount() +  ", Final Price ";
    }
}
