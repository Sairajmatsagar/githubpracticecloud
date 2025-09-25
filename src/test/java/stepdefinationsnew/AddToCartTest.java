package stepdefinationsnew;

import io.cucumber.java.en.*;

public class AddToCartTest  {

@Given("User is on products page")
public void user_is_on_products_page() {
    System.out.println("inside add tocart test inside given");
}

@When("User click on add to cart button")
public void user_click_on_add_to_cart_button() {
	System.out.println("inside add tocart test inside when");
   
}

@Then("Product should move to cart")
public void product_should_move_to_cart() {
	System.out.println("inside add tocart test inside Then");
}

}
