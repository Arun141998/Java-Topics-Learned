import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Internet_page {
    public static void main(String[] args){
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");

        WebElement Username = driver.findElement(By.id("username"));
        Username.sendKeys("tomsmith");

        WebElement Password = driver.findElement(By.id("password"));
        Password.sendKeys("SuperSecretPassword!");

        WebElement LoginBTN = driver.findElement(By.xpath("//*[@id=\"login\"]/button"));
        LoginBTN.isDisplayed();
        LoginBTN.click();

        WebElement message = driver.findElement(By.xpath("//*[@id=\"flash\"]"));

        String title = message.getText();
                System.out.println(title);
        if( title.contains("You logged into a secure area!")) {
            System.out.println("Login Successful");
        }else{
            System.out.println("Login Failed");
        }
    driver.quit();
    }

}
