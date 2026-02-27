public class ApparelProduct extends Product implements DiscountApplicable{
    private String size;

    public ApparelProduct(String name, double price, int stock, String size) {
        super(name, price, stock);
        this.size = size;
    }

    @Override
    public void showInfo(){
        System.out.println("Apparel Product: " + getName() + "\nPrice:$" + getPrice() + "\nStock:" + getStock() + " units" + "\nWarranty Period:" + this.size);
    }

    @Override
    public double calculateDiscountedPrice(double discountRate){
        return getPrice() * (1- discountRate);
    }


}
