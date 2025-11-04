


Feature: Funcionalidade Login
  Como usuario do site sauce demo
  Quero informar os dados de acesso
  Para poder acessar a area logada
  
Background: Acessar tela de login
    Given que eu esteja na tela de login
    
@positivo
  Scenario: Login valido
    When preencher os dados de login
    Then login sera realizado com sucesso
    
@negativo @lento
  Scenario: Login valido
    When preencher o usuario
    And não preencher a senha
    And clicar no botao login
    Then o usuario recebera uma mensagem de erro


