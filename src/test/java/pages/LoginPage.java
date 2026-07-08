package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By txtUserName = By.id("userName");
    private By txtPassword = By.id("password");
    private By btnLogin = By.id("login");
    private By lblUserName = By.id("userName-value");
    private By lblError = By.id("name");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/login");
    }

    public void enterUsername(String username) {
        type(txtUserName, username);
    }

    public void enterPassword(String password) {
        type(txtPassword, password);
    }

    public void clickLogin() {
        click(btnLogin);
    }

    public boolean isLoggedIn() {
        return isDisplayed(lblUserName);
    }

    public boolean isErrorDisplayed() {

        try {
            return driver.switchTo().alert().getText().contains("Invalid username or password");
        } catch (Exception e) {
            return driver.getPageSource().contains("Invalid username or password");
        }



    }
}