import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Internet_page_invalid_password {
public static void main( String[]args)throws InterruptedException{
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://the-internet.herokuapp.com/login");

    WebElement Username = driver.findElement(By.id("username"));
    Username.sendKeys("tomsmith");
    WebElement Password = driver.findElement(By.id("password"));
    Password.sendKeys("SuperSecretPassword!");

    WebElement LoginBTN = driver.findElement(By.xpath("//*[@id=\"login\"]/button"));
    LoginBTN.isDisplayed();
    LoginBTN.click();
    WebElement statusmessage = driver.findElement(By.xpath("//*[@id=\"flash\"]"));
    String message = statusmessage.getText();

    if(message.contains("You logged into a secure area!")){
        System.out.println("Login successful");
    }else {
        System.out.println("Invalid userid or password");
    }
Thread.sleep(3000);
    WebElement logoout = driver.findElement(By.xpath("//*[@id=\"content\"]/div/a"));
    logoout.click();
    driver.quit();
}
}
