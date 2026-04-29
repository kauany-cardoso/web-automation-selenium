package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement addBackpackButton;

    @FindBy(id = "remove-sauce-labs-backpack")
    private WebElement removeBackpackButton;

    @FindBy(className = "shopping_cart_badge")
    private List<WebElement> cartBadge;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartLink;

    public ProductsPage() {
        super();
        PageFactory.initElements(driver, this);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getProductsCount() {
        return productItems.size();
    }

    public void addBackpackToCart() {
        click(addBackpackButton);
    }

    public void removeBackpackFromCart() {
        click(removeBackpackButton);
    }

    public String getCartBadgeText() {
        return cartBadge.get(0).getText();
    }

    public boolean isCartBadgeDisplayed() {
        return !cartBadge.isEmpty() && cartBadge.get(0).isDisplayed();
    }

    public void accessCart() {
        click(cartLink);
    }
}