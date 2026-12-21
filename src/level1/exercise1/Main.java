package level1.exercise1;


public class Main {
    public static void main(String[] args) {

//Product product = new Product("Rice",1.95);

    Sale emptySale = new Sale();

    try {
        emptySale.calculateTotal();
    }catch (EmptySaleException e){
        System.out.println("Error: " + e.getMessage());
    }


    Sale sale= new Sale();
    sale.addProduct(new Product("Rice", 1.95));
    sale.addProduct(new Product("Butter",2.00));
    try {
        System.out.println("Total: " + sale.calculateTotal());

    } catch (EmptySaleException e) {
        System.out.println("Error: " + e.getMessage());
    }


    }



}