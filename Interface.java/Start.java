class Product {

 String productName;
 double price;
 String category;

 Product() {
 productName = "Unknown";
 price = 0.0;
 category = "Unknown";
 }

 Product(String productName, double price, String category) {
 this.productName = productName;
 this.price = price;
 this.category = category;
 }

 void setProductName(String productName) {
 this.productName = productName;
 }
 void setPrice(double price) {
 this.price = price;
 }
void setCategory(String category) {
 this.category = category;
 }
 String getProductName() {
 return productName;
 }
 double getPrice() {
 return price;
 }
 String getCategory() {
 return category;
 }

 void showProductInfo() {
 System.out.println("Product Name : " + productName);
 System.out.println("Price : " + price);
 System.out.println("Category : " + category);
 }
}
class DiscountedProduct extends Product {

 double discountPercent;
 int stock;

 DiscountedProduct() {
 super();
 discountPercent = 0.0;
 stock = 0;
 }

 DiscountedProduct(String productName, double price, String category,
 double discountPercent, int stock) {
 super(productName, price, category);
 this.discountPercent = discountPercent;
 this.stock = stock;
 }
 void setDiscountPercent(double discountPercent) {
 this.discountPercent = discountPercent;
 }
 void setStock(int stock) {
 this.stock = stock;
 }

 double getDiscountPercent() {
 return discountPercent;
 }

 int getStock() {
 return stock;
 }
 double calculateDiscountPrice() {
 double discountPrice = price - (price * discountPercent / 100);
 return discountPrice;
 }
void showDiscountedProductInfo() {
 showProductInfo();
 System.out.println("Discount : " + discountPercent + "%");
 System.out.println("Stock : " + stock);
 System.out.println("Final Price : " + calculateDiscountPrice());
 }
}
public class Start {
 public static void main(String[] args) {

 DiscountedProduct p1 = new DiscountedProduct();
 p1.setProductName("Headphones");
 p1.setPrice(200.0);
 p1.setCategory("Electronics");
 p1.setDiscountPercent(10.0);
 p1.setStock(50);
 p1.showDiscountedProductInfo();

 System.out.println();

 DiscountedProduct p2 = new DiscountedProduct("T-Shirt", 50.0, "Clothing", 20.0, 
 p2.showDiscountedProductInfo();
 }
}