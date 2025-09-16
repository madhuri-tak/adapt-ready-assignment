import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class AdaptReady {
    public static void main(String[] args) throws InterruptedException {
    System.setProperty("webdriver.edge.driver","C:\\Users\\Admin\\IdeaProjects\\adapt-ready-assignment\\msedgedriver.exe");
    WebDriver driver = new EdgeDriver();
    driver.get("https://patinformed.wipo.int/");

    Thread.sleep(7000);

  System.out.println("https://patinformed.wipo.int/");

  driver.close();
  driver.quit();

}}
