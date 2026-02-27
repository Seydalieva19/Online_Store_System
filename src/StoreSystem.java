public class StoreSystem {
    static void main(){

        ElectronicProduct electronic = new ElectronicProduct("Laptop",2599.0, 7,"1 year");
        ApparelProduct cloth = new ApparelProduct("T-shirt",39.90,13,"L");
        Product book = new Product("Book",12.99,3);

        Product polyPhone = new ElectronicProduct("Phone",1799.0,9,"2 years");//polimorphism
        Product polyshirt = new ApparelProduct("Shirt",27.99,5,"M");//polimorphism


        Product[] products = {electronic,polyPhone, cloth,polyshirt, book};



        Order order = new Order();

        System.out.println("      PRODUCTS       ");
        electronic.showInfo();
        System.out.println("--------------------------------");
        cloth.showInfo();
        System.out.println("--------------------------------");
        book.showInfo();
        System.out.println();

        System.out.println("      Product order and stock update    ");
        System.out.println();
        order.creatOrder(electronic, 1);
        System.out.println();
        order.creatOrder(cloth,3);
        System.out.println();
        order.creatOrder(book,3);

        System.out.println();
        System.out.println("      Products Discount    ");
        System.out.println("Total discounted price is $" + order.calculateTotalPrice(electronic,1,0.10));
        System.out.println("Total discounted price is $" + order.calculateTotalPrice(cloth,3,0.25));

        System.out.println();
        System.out.println("    The concept of polymorphism     ");
        polyPhone.showInfo();
        System.out.println("---------------------");
        polyshirt.showInfo();

        System.out.println();
        System.out.println("     With Array     ");
        for(Product product : products ){
            product.showInfo();
            System.out.println();
        }





    }


}
