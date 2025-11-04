package metodos;

import static org.junit.Assert.assertEquals;

import org.openqa.selenium.By;

import driver.Driver;

public class Metodos extends Driver {
	
	String tituloEsperado = "Products";
	String msgErroSenha = "Epic sadface: Password is required";
	String msgErroUser = "Epic sadface: Username is required";
	
	public void inserirDados (By elemento, String texto) {
		//driver é o navegador, sempre antes de tudo precisa chamar ele
		//findElement porque ele precisa encontrar o elemento primeiro, e depois sendKeys para escrever
		driver.findElement(elemento).sendKeys(texto);
	}
	
	public void clicar (By elemento) {
		driver.findElement(elemento).click();
	}

	public void validarTexto (By elemento, String tituloEsperado) {
		//titulo esperado é igual ao que vou passar no metodo? ele compara titulo esperado com o elemento que ele busca
		assertEquals(tituloEsperado, driver.findElement(elemento).getText());
	}
	
	public void validarMsgErroSenha(By elemento, String msgErroSenha) {
		assertEquals(msgErroSenha, driver.findElement(elemento).getText());
	}
	
	//schema
	public void validarMsg(String msgEsperada) {
		if (msgEsperada.equals(tituloEsperado)) {
			
		}else if (msgEsperada.equals(msgErroSenha)) {
			
		}else {
			assertEquals(msgEsperada, msgErroUser);
		}
	}
}
