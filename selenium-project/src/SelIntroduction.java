public class SelIntroduction {
    public static void main(String[] args) {
        System.out.println("Welcome to Selenium Project!");

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.example.com");
        System.out.println("Page title is: " + driver.getTitle());
        driver.quit();

    }
}