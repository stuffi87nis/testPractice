package testCases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageObject.ProductsPage;
import testBase.SetUpClass;

public class TC002_PrintNamesOfAllProductsTest extends SetUpClass {

ProductsPage ProductsPage;
	
	@BeforeMethod
	public void setup() {
		ProductsPage = new ProductsPage(driver); // Instantiate LoginPage
    }
	
	@Test(priority=2)
	public void showTheNamesOfAllProducts() {
		ProductsPage.showNamesOfAllProducts();
	}
}
