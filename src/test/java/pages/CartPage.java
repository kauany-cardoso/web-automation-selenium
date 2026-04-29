package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public CartPage() {
        super();
        PageFactory.initElements(driver, this);
    }

    public boolean isProductDisplayedInCart(String expectedProductName) {
        return productNames
                .stream()
                .anyMatch(product -> product.getText().equals(expectedProductName));
    }

    public void proceedToCheckout() {
        click(checkoutButton);
    }
}