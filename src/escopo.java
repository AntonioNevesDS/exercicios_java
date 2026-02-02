public class escopo {
    public static void main(String[] args) {
        
        double price = 400.0;

        double discount;

        if(price < 200.0){
            discount = price * 0.1;
        }else{
            discount = 0;
        }
        
        System.out.println("Discount: " + discount);


    }
}
