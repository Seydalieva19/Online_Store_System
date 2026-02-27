public class ElectronicProduct extends Product implements DiscountApplicable{
    private String warrantyPeriod;

    public ElectronicProduct(String name,double price, int stock,String warranty){
        super(name,price,stock);
        this.warrantyPeriod =warranty;

    }

    @Override
    public void showInfo(){
        System.out.println("Electronic Product: " + getName() + "\nPrice:$" + getPrice() + "\nStock:" + getStock() + " units" + "\nWarranty Period:" + this.warrantyPeriod);
    }

    @Override
    public double calculateDiscountedPrice(double discountRate){
        return getPrice() * (1- discountRate);
    }


}
