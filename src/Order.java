public class Order  {

    public void creatOrder(Product product, int quantity){
        if(product.getStock() < 0 || product.getStock() < quantity){
            System.out.println("Error: Not enough stock for " + product.getName());
        }else{
            product.reduceStock(quantity);
            System.out.println("Order confirmed: " + quantity  + " units of " + product.getName());
            System.out.println("Update Stock: " + product.getStock());
        }
    }


    public double calculateTotalPrice(DiscountApplicable product, int quantity, double discountRate){
        return product.calculateDiscountedPrice(discountRate) * quantity;
}


//    public double calculateTotalPrice(DiscountApplicable product, int quantity, double discountRate) {
//        double discountedPrice = product.calculateDiscountedPrice(discountRate);
//        return discountedPrice * quantity;
//    }
        }




