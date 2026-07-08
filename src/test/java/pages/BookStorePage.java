package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookStorePage extends BasePage {

    private By txtSearch = By.id("searchBox");

    public BookStorePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/books");
    }

    public void searchBook(String bookName) {
        type(txtSearch, bookName);
    }

    public boolean bookExists(String bookName) {
        return driver.getPageSource().contains(bookName);
    }
}