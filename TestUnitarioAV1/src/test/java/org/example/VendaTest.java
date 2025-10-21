package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VendaTest {


    private Produto produto;
    private Produto produto1;



    @BeforeEach
    void setUp(){
        produto = new Produto ("camisa", 150.00, 20 );
        produto1 = new Produto("tenis", 500, 10);

    }

    @Test
    public void deveTestarVendaComQuantidadeMenorQueEstoqueDisponivel(){
        Venda venda1 = new Venda(produto, 5);
        assertTrue(venda1.realizarVenda());

    }

    @Test
    public void deveTestarVendaComQuantidadeIgualEstoque(){
        Venda venda1 = new Venda(produto, 20);
        assertTrue(venda1.realizarVenda());
    }

    @Test
    public void deveTestarVendaComQuantidadeMaiorQueEstoque() {
        Produto produto = new Produto("Mouse Gamer", 150.0, 5);
        Venda venda = new Venda(produto, 10);
        boolean resultado = venda.realizarVenda();

        assertFalse(resultado);
        assertEquals(5, produto.getEstoque());
    }

    @Test
    public void deveTestarCalculoTotalVendaCorreto() {
        Produto produto = new Produto("Teclado Mecânico", 100.0, 10);
        Venda venda = new Venda(produto, 3);

        boolean resultado = venda.realizarVenda();

        assertTrue(resultado);
        assertEquals(300.0, venda.getTotalVenda());
        assertEquals(7, produto.getEstoque());
    }

    @Test
    public void deveTestarAumentodeEstoquedoProdutoAposVenda(){
        Venda venda = new Venda(produto, 5);
        boolean resultado = venda.realizarVenda();
        assertTrue(resultado);
        assertEquals(15, produto.getEstoque());
        produto.aumentarEstoque(2);
        assertEquals(17, produto.getEstoque());
    }

    @Test
    public void deveTestarDimuinuicaoNoEstoqueAposVendaBemSucedida(){
        Venda venda = new Venda(produto, 10);

        boolean resultado = venda.realizarVenda();

        assertTrue(resultado);
        assertEquals(10, produto.getEstoque());
    }

    @Test
    public void deveTestarVendaDeProdutoInexistente(){
        Venda venda = new Venda(null, 1);

        boolean resultado = venda.realizarVenda();

        assertFalse(resultado);
    }

    @Test
    public void deveTestarCriacaoDaVendaComQuantidadeNegativa(){
        Venda venda = new Venda(produto, -5);

        boolean resultado = venda.realizarVenda();

        assertFalse(resultado);
    }

    @Test
    public void deveTestarAlteracaoEstoqueAposVendaComEstoqueInsuficiente(){
        int estoqueInicial = produto.getEstoque();
        Venda venda = new Venda(produto, 21);
        boolean resultado = venda.realizarVenda();

        assertFalse(resultado);
        assertEquals(estoqueInicial, produto.getEstoque());

    }

    @Test
    public void deveTestarCriacaoDeVariosProdutoeRealizarvendasComEstoqueCompartilhado(){
        Venda venda = new Venda(produto, 10);
        Venda venda1 = new Venda(produto1, 5);

        boolean resultado = venda.realizarVenda();
        boolean resultado1 = venda1.realizarVenda();

        assertTrue(resultado);
        assertTrue(resultado1);
        assertEquals(10, produto.getEstoque());
        assertEquals(5, produto1.getEstoque());
    }

    @Test
    public void deveTestarCalculoTotalDeVendaQuandoOPrecoForAlteradoAntesDaVenda(){
        produto.setPreco(100);
        Venda venda = new Venda(produto, 2);

        boolean resultado = venda.realizarVenda();

        assertTrue(resultado);
        assertEquals(200, venda.getTotalVenda());
    }

    @Test
    public void deveTestarComportamentoVendaComEstoqueInicialZerado(){
        Produto produto2 = new Produto("Celular", 1000, 0);
        Venda venda = new Venda(produto2, 1);

        boolean resultado = venda.realizarVenda();
        assertFalse(resultado);
        assertEquals(0, produto2.getEstoque());
    }

    @Test
    void deveTestarAumentoEstoqueEAposVendaBemSucedida(){
        Venda venda = new Venda(produto, 10);

        boolean resultado = venda.realizarVenda();
        assertTrue(resultado);
        assertEquals(10, produto.getEstoque());

        produto.aumentarEstoque(15);
        assertEquals(25, produto.getEstoque());
    }
}
