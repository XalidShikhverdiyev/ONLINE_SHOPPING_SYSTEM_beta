import jdk.swing.interop.SwingInterOpUtils;
import products.ClothingProducts;
import products.ElectronicsProduct;

void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("======Clothing Products=======");
    System.out.println("Enter Name of product");
    String productNameOfElecPro = scanner.next();
    System.out.println("Enter Code of product");
    String productCodeOfElecPro = scanner.next();
    System.out.println("Enter Price of product");
    double priceOfElecPro = scanner.nextDouble();
    System.out.println("Enter Warranty of product");
    double warranty = scanner.nextDouble();
    System.out.println("Enter Discount of product");
    double discountofElecPro = scanner.nextDouble();

    ElectronicsProduct electronicsProduct = new ElectronicsProduct(productNameOfElecPro , productCodeOfElecPro , priceOfElecPro , warranty , discountofElecPro);
    System.out.print(electronicsProduct.toString());
    System.out.println(electronicsProduct.finalPrice(electronicsProduct.getDiscount()) + " }");

    System.out.println("Contains Lap: ");
    System.out.println(electronicsProduct.contain());
    System.out.println("StartWith PRD");
    System.out.println(electronicsProduct.startswith());



    System.out.println("======Clothing Products=======");
    System.out.println("Enter Name of Cloth product");
    String productNameOfClothPro = scanner.next();
    System.out.println("Enter Code of Cloth product");
    String productCodeOfClothPro = scanner.next();
    System.out.println("Enter Price of Cloth product");
    double priceOfClothPro = scanner.nextDouble();
    System.out.println("Enter Size of Cloth product");
    String  size = scanner.next();
    System.out.println("Enter Material of Cloth product");
    String material = scanner.next();
    System.out.println("Enter Discount of Cloth product");
    double discountofClothPro = scanner.nextDouble();

    ClothingProducts clothingProducts = new ClothingProducts(productNameOfClothPro , productCodeOfClothPro , priceOfClothPro ,discountofClothPro , size , material);
    System.out.print(clothingProducts.toString());

    System.out.println(clothingProducts.finalPrice(clothingProducts.getDiscount()) + " }");


    System.out.println("Contains Lap: ");
    System.out.println(clothingProducts.contain());
    System.out.println("StartWith PRD");
    System.out.println(clothingProducts.startswith());
    System.out.println("Size equal LARGE?");
    System.out.println(clothingProducts.sizeEqual());
}
