package level1.exercise1;
import  java.util.List;
public class SaleDemo {

    public static  void testEmptySale(){
        Sale emptySale = new Sale();

        try {
            emptySale.calculateTotal();
        }catch (EmptySaleException e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static  void testSaleWithProducts(){
        Sale sale= new Sale();
        sale.addProduct(new Product("Rice", 1.95));
        sale.addProduct(new Product("Butter",2.00));

        try {
            System.out.println("Total: " + sale.calculateTotal() +" €");
        } catch (EmptySaleException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }


    public static void testIndexOutOfBound(){
        List<String> fruits = List.of("Apple","Banana","Coconut");

        try{
            System.out.println(fruits.get(5));
        }catch (IndexOutOfBoundsException e){
            System.out.println("Error: " + e.getMessage());
        }
    }



}
