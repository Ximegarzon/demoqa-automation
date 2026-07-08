package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.BookStorePage;

public class SearchSteps {

    BookStorePage bookStorePage = new BookStorePage(Hooks.driver);

    @Given("el usuario abre Book Store")
    public void abrirBookStore() {
        bookStorePage.open();
    }

    @When("busca el libro {string}")
    public void buscarLibro(String libro) {
        bookStorePage.searchBook(libro);
    }

    @Then("el libro debe aparecer en los resultados")
    public void validarLibro() {
        Assert.assertTrue(bookStorePage.bookExists("Git Pocket Guide"));
    }

    @Then("no deben aparecer resultados")
    public void validarSinResultados() {
        Assert.assertFalse(bookStorePage.bookExists("LibroInexistente123"));
    }
}