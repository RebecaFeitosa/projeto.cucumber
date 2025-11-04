package steps;

import elements.Elementos;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import metodos.Metodos;
import runner.Executa;

public class funcionalidadeLogin {

    // Tudo que for público na classe Executa, essa classe terá acesso através dessa variável de referência, como a variavel é static nao precisa
	//rever
	Executa executa = new Executa();
	Metodos metodos = new Metodos();
	Elementos elementos = new Elementos();

    @Given("que eu esteja na tela de login")
    public void que_eu_esteja_na_tela_de_login() {
        Executa.abrirNavegador();
    }

    @When("preencher os dados de login")
    public void preencher_os_dados_de_login() {
    	//no metodo criado em metodos, ele tem dois parametros que preciso passar, o elemento e o texto
    	//nesse caso o elemento é o input de username e o texto é o proprio username, para deixar organizado o elemento esta em elementos
    	metodos.inserirDados(elementos.getUsername(), "standard_user");
    	metodos.inserirDados(elementos.getPassword(), "secret_sauce");
    	metodos.clicar(elementos.getBtLogin());
    }
    
    @Then("login sera realizado com sucesso")
    public void login_sera_realizado_com_sucesso() {
        metodos.validarTexto(elementos.getTituloProdutos(), "Products");
    }
    
    
    
    //outro cenario o 2
    @When("preencher o usuario")
    public void preencher_o_usuario() {
    	metodos.inserirDados(elementos.getUsername(), "standard_user");
    }

    @When("não preencher a senha")
    public void não_preencher_a_senha() {
    	metodos.inserirDados(elementos.getPassword(), "");
    }

    @When("clicar no botao login")
    public void clicar_no_botao_login() {
    	metodos.clicar(elementos.getBtLogin());
    }

    @Then("o usuario recebera uma mensagem de erro")
    public void o_usuario_recebera_uma_mensagem_de_erro() {
        metodos.validarMsgErroSenha(elementos.getErroSemSenha(), "Epic sadface: Password is required");
    }
	
    
    
    
    //schema
    @When("informar o usuario {string}")
    public void informar_o_usuario(String usuario) { //muda pra usuario por causa da implemnetação da steps no schema do .feature
    	metodos.inserirDados(elementos.getUsername(), usuario);
    }

    @When("informar a senha {string}")
    public void informar_a_senha(String senha) {
    	metodos.inserirDados(elementos.getPassword(), senha);
    	metodos.clicar(elementos.getBtLogin());
    }

    @Then("validar a mensagem {string}")
    public void validar_a_mensagem(String mensagem) {
    	metodos.validarMsg(mensagem);
        
    }

}
