package elements;

import org.openqa.selenium.By;

public class Elementos {
	
	//privado, não vai sair dessa classe enquanto não for autorizado, segurança
	// para permitir que esse elemento seja utilizado precisa criar uma ação getter setter
	//xpath criados, tutorial no caderno
	private By username = By.xpath("//input[@id='user-name']");
	private By password = By.xpath("//input[@id='password']");
	private By btLogin = By.xpath("//input[@id='login-button']");
	private By tituloProdutos = By.xpath("//span[@class='title']");
	private By msgErro = By.xpath("//h3[@data-test='error']");
	
	
	//é criado uma estrutura para o elemento poder ser acessado
	public By getUsername() {
		return username;
	}


	public By getPassword() {
		return password;
	}


	public By getBtLogin() {
		return btLogin;
	}


	public By getTituloProdutos() {
		return tituloProdutos;
	}


	public By getErroSemSenha() {
		return msgErro;
	}

}
