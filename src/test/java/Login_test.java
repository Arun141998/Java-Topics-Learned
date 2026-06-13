import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login_test {
public static void main (String[]args) throws InterruptedException {

    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    Thread.sleep(3000);
    driver.get("https://www.amazon.in");
    Thread.sleep(3000);


    WebElement SearchBox= driver.findElement(By.id("twotabsearchtextbox"));
    SearchBox.sendKeys("Phone");
    driver.findElement(By.id("nav-search-submit-button")).click();
    String title = driver.getTitle();
    System.out.println(title);
    if(title.contains("Phone")){
System.out.println("true");
driver.findElement(By.xpath("//*[@id=\"a-autoid-0-announce\"]/span[2]")).click();
driver.findElement(By.xpath("//*[@id=\"s-result-sort-select_2\"]")).click();
    }else{
        System.out.println("false");
    }


    driver.navigate().back();

   // Thread.sleep(5000);
   // driver.quit();
}
}