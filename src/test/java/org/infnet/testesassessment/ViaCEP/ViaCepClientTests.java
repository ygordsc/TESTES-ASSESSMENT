package org.infnet.testesassessment.ViaCEP;

import org.infnet.testesassessment.ViaCEP.client.ViaCepClient;
import org.infnet.testesassessment.ViaCEP.domain.Endereco;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ViaCepClientTests {
    ViaCepClient client = new ViaCepClient();

    @Test
    public void testaCepCorreto() throws IOException {
        Endereco endereco = client.buscarCep("79031010");

        assertEquals(endereco.getCep(), "79031-010");
        assertEquals(endereco.getLogradouro(), "Avenida Afonso Pena");
        assertEquals(endereco.getComplemento(), "de 4713 ao fim - lado ímpar");
        assertEquals(endereco.getBairro(), "Santa Fé");
        assertEquals(endereco.getLocalidade(), "Campo Grande");
        assertEquals(endereco.getUf(), "MS");
    }
    @Test
    public void testaCepIncompleto() {
        assertThrows(IllegalArgumentException.class, () -> client.buscarCep("7903101"));
    }
    @Test
    public void testaCepNulo() {
        assertThrows(NullPointerException.class, () -> client.buscarCep(null));
    }
    @Test
    public void testaCepComCaracteres() {
        assertThrows(IOException.class, () -> client.buscarCep("ABCDEFGH"));
    }
    @Test
    public void testaCepInexistente() {
        assertThrows(IllegalArgumentException.class, () -> client.buscarCep("79000000"));
    }

    @Test
    public void testaEnderecoValido() throws IOException {
        List<Endereco> enderecoList = client.buscarEndereco("MS", "Campo Grande", "Afonso Pena");
        assertEquals(enderecoList.get(24).getCep(), "79031-010");
        assertEquals(enderecoList.get(24).getLogradouro(), "Avenida Afonso Pena");
        assertEquals(enderecoList.get(24).getComplemento(), "de 4713 ao fim - lado ímpar");
        assertEquals(enderecoList.get(24).getBairro(), "Santa Fé");
        assertEquals(enderecoList.get(24).getLocalidade(), "Campo Grande");
        assertEquals(enderecoList.get(24).getUf(), "MS");
    }
    @Test
    public void testaEnderecoNaoExistente() throws IOException {
        List<Endereco> enderecoList = client.buscarEndereco("MT", "Campo Grande", "Afonso Pena");
        assertTrue(enderecoList.isEmpty());
    }
    @Test
    public void testaCidadeComTresCaracteres() {
        assertDoesNotThrow(() -> client.buscarEndereco("MS", "Cam", "Afonso Pena"));
    }
    @Test
    public void testaLogradouroComTresCaracteres() {
        assertDoesNotThrow(() -> client.buscarEndereco("MS", "Campo Grande", "Afo"));
    }
    @Test
    public void testaCidadeComMenosDeTresCaracteres() {
        assertThrows(IllegalArgumentException.class, () -> client.buscarEndereco("MS", "Ca", "Afonso Pena"));
    }
    @Test
    public void testaLogradouroComMenosDeTresCaracteres() {
        assertThrows(IllegalArgumentException.class, () -> client.buscarEndereco("MS", "Campo Grande", "Af"));
    }
    @Test
    public void testaEnderecoComNumeros() {
        assertThrows(IOException.class, () -> client.buscarEndereco("MS2", "Campo Grande", "Afonso Pena"));
    }
}
