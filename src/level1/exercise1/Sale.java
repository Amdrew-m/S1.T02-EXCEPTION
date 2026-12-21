package level1.exercise1;
import java.util.ArrayList;

public class Sale {
    private ArrayList<Product> productsList = new  ArrayList<>();
    private double totalPrice;



    public Sale(){


    }
    public void addProduct(Product product) {
       productsList.add(product);
    }



    public double calculateTotal () throws EmptySaleException{

        if(productsList.isEmpty()){
            throw new EmptySaleException("Para hacer una venta primero debes añadir productos");
        }
            totalPrice = 0;
            for (Product product : productsList){

                totalPrice += product.getPrice();
            }
            return totalPrice;


    }



}
