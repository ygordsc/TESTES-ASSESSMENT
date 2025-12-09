package org.infnet.testesassessment.AutomationExercise.tests;

import org.infnet.testesassessment.AutomationExercise.core.BaseTest;
import org.infnet.testesassessment.AutomationExercise.pages.SignUpPage;
import org.junit.jupiter.api.Test;

public class SignUpTest extends BaseTest {
    @Test
    public void testaCriacaoDeUsuarioCorreta() {
        new SignUpPage(driver)
                .abrir()
                .preencherUsuarioCadastro("usuarioteste2")
                .preencherEmailCadastro("usuarioteste2@email.com")
                .submeterUsuario()
                .preencherSenha("senha")
                .preencherNome("usuario")
                .preencherSobrenome("teste")
                .preencherEndereco("Rua Machado de Assis, 123")
                .preencherPais("New Zealand")
                .preencherEstado("Ilha Norte")
                .preencherCidade("Auckland")
                .preencherCep("01001000")
                .preencherTelefone("(11)99123-4321")
                .criarConta();
    }
}
