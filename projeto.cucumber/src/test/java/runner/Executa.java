package runner;

import org.junit.runner.RunWith;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import driver.Driver;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src/test/resources/features",   //caminho onde a tag vai ser encontrada
		glue = "steps",   //aonde a step definition esta arquitetada, implementada
		dryRun = false,  //projeto ta na parte de planejamento ou execução, por isso false, porque nao esta em planejamento
		tags = "@regressivo",   //a tag que quero que execute dentro da feature
		monochrome = false,   //melhorar no console caracterres espeicias e console colorido
		plugin = {"pretty", "html:target/cucumber-report.html"}  //gera estatus reporte, quando os testes forem executados vai gera um link em  html com status reporte e passamos a pasta target que e onde vai ser armazendo e o nome
		) 


public class Executa extends Driver {

	public static void abrirNavegador(){

        String site = "https://www.saucedemo.com/";
        String navegador = "Chrome";

        // Se o navegador for igual a Chrome, abre o Chrome, se não, abre o Edge. O equalsIgnoreCase compara textos
        if (navegador.equalsIgnoreCase("Chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();

        }else {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }
        driver.get(site);  
        driver.manage().window().maximize();  
	}
}