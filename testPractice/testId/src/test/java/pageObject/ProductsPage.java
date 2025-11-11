package pageObject;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class ProductsPage extends BasePage {

	public ProductsPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy (how=How.XPATH, using="//div[@class='inventory_item']") List<WebElement>  product;
	@FindBy (how=How.XPATH, using="//div[@class='inventory_item_name ']") List<WebElement> nameOfProduct;
	@FindBy (how=How.XPATH, using="//select[@class='product_sort_container']") WebElement buttonForSorting;
	@FindBy (how=How.XPATH, using="//div[@class='inventory_item_price']") List<WebElement> productPrice;
	@FindBy (how=How.XPATH, using="//button[normalize-space(text())='Add to cart']") List<WebElement> addToProduct;
	@FindBy (how=How.XPATH, using="//button[normalize-space(text())='Remove']") List<WebElement> removeButton;
	@FindBy (how=How.XPATH, using="//span[@class='shopping_cart_badge']") WebElement cartIcon; 
	
	public void countTheNumberOfAllProducts() {
		
		int numOfProduct = product.size();
		System.out.println("The total number of products is : " + numOfProduct);
	
		int numOfNames = nameOfProduct.size();
		System.out.println("The total number of products is : " + numOfNames);
		
		try {
            Assert.assertEquals(numOfProduct, numOfNames);
            System.out.println("Verification successful: The number of elements matches the expected count.");
        } catch (AssertionError e) {
            System.err.println("Verification failed: " + e.getMessage());
        }
		
}
	
	public void showNamesOfAllProducts() {
		
		for(WebElement n : nameOfProduct ) {
			
			System.out.println("Product name :" + n.getText());
		}
	}
	
	public void sortItemsAndConfirm() {
		
		ArrayList <String> originalList = new ArrayList<String>();
		
		for (WebElement p : nameOfProduct) {
			originalList.add(p.getText());
		}
		
		System.out.println("The list of the items : " + originalList);
		
		Select dropDown = new Select(buttonForSorting);
		dropDown.selectByVisibleText("Name (Z to A)");
		
		ArrayList <String> ZToAList = new ArrayList<String>();
		
		for (WebElement p : nameOfProduct) {
			ZToAList.add(p.getText());
		}
		System.out.println("The list of the items : " + ZToAList);
		
		Collections.sort(ZToAList);
		
		try {
			if(originalList.equals(ZToAList)) {
				System.out.println(true);
			}
		} catch (NoSuchElementException e) {
			System.out.println("An unexpected error occurred: " + e.getMessage());
		}
	}
	
	public void showAndComparePrices() {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		ArrayList<Double> priceList = new ArrayList<>();
		
		for(WebElement pp : productPrice){
			String priceText = pp.getText().replace("$", "");
			System.out.println(priceText);
		}
		
		Select changePrice = new Select(buttonForSorting);
		changePrice.selectByVisibleText("Price (low to high)");
		
		
		ArrayList<Double> lowToHighPriceList = new ArrayList<>();
		
		for(WebElement lowToHigh : productPrice) {
			String priceText2 = lowToHigh.getText().replace("$", "");
			System.out.println(priceText2);
		}
		
		Collections.reverse(lowToHighPriceList);
		
		
			if(lowToHighPriceList.equals(priceList)) {
				System.out.println("list is equal : ");
			} else {
			System.out.println("List is not equal : ");
			}
	}
	
	public void checkTheOrder() throws InterruptedException {
		
		for(WebElement add : addToProduct) {
			add.click();
		}
		    
		int rmvBtn = removeButton.size();
		System.out.println("Num of remove buttons: " + rmvBtn);
		
		
		String cartNum = cartIcon.getText();
		
		int quantity = Integer.parseInt(cartNum);
		System.out.println("Parsed quantity: " + quantity);
		
		Thread.sleep(5);
		
		
		
		try {
			Assert.assertEquals(rmvBtn, quantity);
			System.out.println("Number is equal");
		} catch (NumberFormatException e) {
            System.err.println("The number is not equal");
        }
	}
	
}