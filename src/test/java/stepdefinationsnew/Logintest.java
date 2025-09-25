package stepdefinationsnew;



import io.cucumber.java.en.*;

public class Logintest {
	
	
	@Given("User is on home page")
	public void user_is_on_home_page() {
		System.out.println("Inside login test and in Given");
	  
	}

	@When("User enter \\{usename:{string},Password:{string}}  is username and password textfeild")
	public void user_enter_password_is_username_and_password_textfeild(String string, String string2) {
		System.out.println("Inside login test and in When");
	}

	@And("User click on login page")
	public void user_click_on_login_page() {
		System.out.println("Inside login test and in And");
	    
	}

	@Then("User should navigate to homepage")
	public void user_should_navigate_to_homepage() {
		System.out.println("Inside login test and in Then");
	}

}
