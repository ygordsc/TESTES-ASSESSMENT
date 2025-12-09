package org.infnet.testesassessment.TheAlgorithms;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FibonacciSearchTest {

    protected FibonacciSearch fibSearch;
    final Integer[] intLista = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};

    public FibonacciSearchTest() {
        fibSearch = new FibonacciSearch();
    }

    @Test
    public void testaBuscaCorreta() {
        int numeroBuscado = 14;
        int indexEsperado = 6;
        assertThat(fibSearch.find(intLista, numeroBuscado), is(indexEsperado));
    }
    @Test
    public void testaBuscaInvalida() {
        int numeroBuscado = 15;
        int indexEsperado = -1;
        assertThat(fibSearch.find(intLista, numeroBuscado), is(indexEsperado));
    }
    @Test
    public void testaBuscaListaVazia() {
        Integer[] lista = {};
        int numeroBuscado = 0;
        assertThrows(IllegalArgumentException.class, () -> fibSearch.find(lista, numeroBuscado));
    }
    @Test
    public void testaBuscaValorNulo() {
        assertThrows(IllegalArgumentException.class, () -> fibSearch.find(intLista, null));
    }
    @Test
    public void testaBuscaListaNaoOrdenada() {
        Integer[] lista = {18, 16, 8, 4, 2, 12, 20, 14, 6, 10};
        int numeroBuscado = 14;
        assertThrows(IllegalArgumentException.class, () -> fibSearch.find(lista, numeroBuscado));
    }
    @Test
    public void testaBuscaListaComElementoUnico() {
        Integer[] lista = {10};
        int numeroBuscado = 10;
        int indexEsperado = 0;
        assertThat(fibSearch.find(lista, numeroBuscado), is(indexEsperado));
    }
}
