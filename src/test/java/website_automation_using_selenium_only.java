import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class website_automation_using_selenium_only {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebElement loginPage = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span"));
String Page_title =loginPage.getText();
if(Page_title.equals("Products")){   //Login Validation
    //Select "Price (low to high)" from dropdown
     WebElement dropdownFilter = driver.findElement(By.className("product_sort_container"));
     Select dropdown = new Select(dropdownFilter);
     dropdown.selectByVisibleText("Price (low to high)");
//Add 2–3 items (e.g., cheapest ones)
    WebElement product1 = driver.findElement(By.name("add-to-cart-sauce-labs-onesie"));
    product1.click();
    WebElement product2 =driver.findElement(By.name("add-to-cart-sauce-labs-bolt-t-shirt"));
    product2.click();
    WebElement product3 = driver.findElement(By.name("add-to-cart-sauce-labs-bike-light"));
    product3.click();
    //Click cart icon
    WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"shopping_cart_container\"]/a")));
    element.click();
   // driver.findElement(By.className("shopping_cart_link")).click();
    //Ensure correct items are present

    //checkout

    WebElement element2 = wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
    element2.click();
    WebElement checkoutpage = driver.findElement(By.xpath("//span[@class='title']"));
    String checkout = checkoutpage.getText();
    if(checkout.contains("Your Information")){
        //fill the details
        WebElement firstName = driver.findElement(By.id("first-name"));
        firstName.isDisplayed();
    firstName.sendKeys("Arun");
    //Lastname
    driver.findElement(By.id("last-name")).sendKeys("User");
    //Postcode
    driver.findElement(By.id("postal-code")).sendKeys("123456");
    driver.findElement(By.id("continue")).click();
//Finish button
    driver.findElement(By.id("finish")).click();

    //Confirm order completion text is displayed
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement confirmdetails = driver.findElement(By.xpath("//*[@id=\"checkout_complete_container\"]/h2"));
        String orderconfirm = confirmdetails.getText();
        if(orderconfirm.equals("Thank you for your order!")){
            System.out.println("The order is confirmed");
        }else{
            System.out.println("Your order is not confirmed");
        }
    }

}else{
    System.out.println("Login Unsuccessful");
}
driver.quit();
    }
}
