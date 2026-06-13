import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Swag_labs_test {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        WebElement Login = driver.findElement(By.xpath("//*[@id=\"user-name\"]"));
        Login.sendKeys("standard_user");

        WebElement Pass = driver.findElement(By.xpath("//*[@id=\"password\"]"));
        Pass.sendKeys("secret_sauce");

        WebElement Btn = driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
        Btn.click();


WebElement product_list = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span"));
    String title = product_list.getText();
    if(title.contains("Products")){
        Thread.sleep(2000);
        WebElement Product_Add_To_cart = driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt"));
        Product_Add_To_cart.click();
        String ProductName = Product_Add_To_cart.getText();

Thread.sleep(2000);
        WebElement cart = driver.findElement(By.className("shopping_cart_link"));
        cart.click();
        Thread.sleep(2000);
        WebElement Cart_prod = driver.findElement(By.id("remove-sauce-labs-bolt-t-shirt"));
        String cartTitle = Cart_prod.getText();

        if(cartTitle.equals("Sauce Labs Bolt T-Shirt")){
            System.out.println("Product added to cart and the name is "+cartTitle);
        }
    }else{
        System.out.println("failed Test");
    }
    driver.findElement(By.id("remove-sauce-labs-bolt-t-shirt")).click();
    driver.quit();
    }
}
