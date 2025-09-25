package stepsforbackground;

import io.cucumber.java.en.*;

public class BackGroundPractice {
	@Given("User is on login page")
	public void user_is_on_login_page() {
	   System.out.println("User is on Login Psage");
	}

	@When("User Enters data is Username and passowrd textfeild \\{Username: {string},Password:{string}}")
	public void user_enters_data_is_username_and_passowrd_textfeild_password(String string, String string2) {
	    System.out.println("User entered data in username and password textfeild");
	}

	@Then("User Click on Login button")
	public void user_click_on_login_button() {
	   System.out.println("User clicked on login button");
	}

	@Given("User is on homepage")
	public void user_is_on_homepage() {
	   System.out.println("User is on home page");
	}

	@When("User Click on MEN link")
	public void user_click_on_men_link() {
	    System.out.println("User clicked on Men link");
	}

	@Then("User Should navigate to Men Page")
	public void user_should_navigate_to_men_page() {
		 System.out.println("User is on men page");
	}

	@When("User Click on WOMEN link")
	public void user_click_on_women_link() {
		 System.out.println("User clicked on WoMen link");
	}
	@Then("User Should navigate to Women Page")
	public void user_should_navigate_to_women_page() {
		 System.out.println("User is on men page");
	}

}
