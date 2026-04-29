package steps;

import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class SauceDemoSteps {

    private final LoginPage loginPage = new LoginPage();
    private final ProductsPage productsPage = new ProductsPage();
    private final CartPage cartPage = new CartPage();
    private final CheckoutPage checkoutPage = new CheckoutPage();

    @Given("I access the SauceDemo login page")
    public void iAccessTheSauceDemoLoginPage() {
        loginPage.accessLoginPage();
    }

    @When("I login with username {string} and password {string}")
    public void iLoginWithUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("I should be redirected to the products page")
    public void iShouldBeRedirectedToTheProductsPage() {
        assertThat(productsPage.getPageTitle(), equalTo("Products"));
    }

    @Then("I should see the products page title {string}")
    public void iShouldSeeTheProductsPageTitle(String expectedTitle) {
        assertThat(productsPage.getPageTitle(), equalTo(expectedTitle));
    }

    @Then("I should see the login error message {string}")
    public void iShouldSeeTheLoginErrorMessage(String expectedMessage) {
        assertThat(loginPage.getErrorMessage(), equalTo(expectedMessage));
    }

    @Then("I should see the products page")
    public void iShouldSeeTheProductsPage() {
        assertThat(productsPage.getPageTitle(), equalTo("Products"));
    }

    @Then("I should see at least one product listed")
    public void iShouldSeeAtLeastOneProductListed() {
        assertThat(productsPage.getProductsCount(), greaterThan(0));
    }

    @When("I add the backpack product to the cart")
    public void iAddTheBackpackProductToTheCart() {
        productsPage.addBackpackToCart();
    }

    @When("I remove the backpack product from the cart")
    public void iRemoveTheBackpackProductFromTheCart() {
        productsPage.removeBackpackFromCart();
    }

    @Then("the cart badge should show {string}")
    public void theCartBadgeShouldShow(String expectedQuantity) {
        assertThat(productsPage.getCartBadgeText(), equalTo(expectedQuantity));
    }

    @Then("the cart badge should not be displayed")
    public void theCartBadgeShouldNotBeDisplayed() {
        assertThat(productsPage.isCartBadgeDisplayed(), is(false));
    }

    @When("I access the shopping cart")
    public void iAccessTheShoppingCart() {
        productsPage.accessCart();
    }

    @When("I proceed to checkout")
    public void iProceedToCheckout() {
        cartPage.proceedToCheckout();
    }

    @When("I fill checkout information with first name {string}, last name {string} and postal code {string}")
    public void iFillCheckoutInformationWithFirstNameLastNameAndPostalCode(String firstName, String lastName, String postalCode) {
        checkoutPage.fillCheckoutInformation(firstName, lastName, postalCode);
    }

    @When("I finish the checkout")
    public void iFinishTheCheckout() {
        checkoutPage.finishCheckout();
    }

    @Then("I should see the checkout success message {string}")
    public void iShouldSeeTheCheckoutSuccessMessage(String expectedMessage) {
        assertThat(checkoutPage.getSuccessMessage(), equalTo(expectedMessage));
    }

    @Then("I should see the product {string} in the cart")
    public void iShouldSeeTheProductInTheCart(String expectedProductName) {
        assertThat(cartPage.isProductDisplayedInCart(expectedProductName), is(true));
    }

    @When("I continue checkout without filling customer information")
    public void iContinueCheckoutWithoutFillingCustomerInformation() {
        checkoutPage.continueWithoutCustomerInformation();
    }

    @Then("I should see the checkout error message {string}")
    public void iShouldSeeTheCheckoutErrorMessage(String expectedMessage) {
        assertThat(checkoutPage.getErrorMessage(), equalTo(expectedMessage));
    }
}