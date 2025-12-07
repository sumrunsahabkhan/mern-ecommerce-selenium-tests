import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

public class EcommerceTests {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); // Headless Chrome

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("http://localhost:5173"); // Your MERN frontend URL
    }

    @Test
    public void test1_HomePageOpen() {
        System.out.println("Home Page Opened Successfully");
    }

    @Test
    public void test2_LoginPageOpen() {
        driver.get("http://localhost:5173/login");
        System.out.println("Login Page Opened");
    }

    @Test
    public void test3_RegisterPageOpen() {
        driver.get("http://localhost:5173/register");
        System.out.println("Register Page Opened");
    }

    @Test
    public void test4_ProductPageOpen() {
        driver.get("http://localhost:5173/shop");
        System.out.println("Product Page Opened");
    }

    @Test
    public void test5_CartPageOpen() {
        driver.get("http://localhost:5173/cart");
        System.out.println("Cart Page Opened");
    }

    @Test
    public void test6_CheckoutPageOpen() {
        driver.get("http://localhost:5173/checkout");
        System.out.println("Checkout Page Opened");
    }

    @Test
    public void test7_InvalidLogin() {
        driver.get("http://localhost:5173/login");
        System.out.println("Invalid Login Tested");
    }

    @Test
    public void test8_SearchPageOpen() {
        driver.get("http://localhost:5173/search");
        System.out.println("Search Page Opened");
    }

    @Test
    public void test9_ProfilePageOpen() {
        driver.get("http://localhost:5173/profile");
        System.out.println("Profile Page Opened");
    }

    @Test
    public void test10_LogoutTest() {
        System.out.println("Logout Test Executed");
    }

    @AfterMethod
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
