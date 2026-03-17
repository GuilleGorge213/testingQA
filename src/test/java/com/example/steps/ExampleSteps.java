package com.example.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import static org.junit.Assert.assertEquals;

public class ExampleSteps {

    private static WebDriver driver;

    @Given("que navego a la página {string}")
    public void que_navego_a_la_pagina(String url) {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
        driver.get(url);
    }

    @Then("el título de la página debería ser {string}")
    public void el_titulo_de_la_pagina_deberia_ser(String tituloEsperado) {
        String tituloActual = driver.getTitle();
        assertEquals("El título no coincide", tituloEsperado, tituloActual);
        driver.quit();
        driver = null;
    }

    @Given("que abro Google")
    public void que_abro_google() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
        driver.get("https://www.google.com");
    }

    @Given("busco {string} en Google")
    public void busco_en_google(String textoBusqueda) {
        driver.findElement(By.name("q")).sendKeys(textoBusqueda + Keys.ENTER);
    }

    @Then("el título de la página debe contener {string}")
    public void el_titulo_de_la_pagina_debe_contener(String textoEsperado) {
        String tituloActual = driver.getTitle();
        assertEquals("El título no contiene el texto esperado", true, tituloActual.contains(textoEsperado));
        driver.quit();
        driver = null;
    }
}
