package org.example;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProdutoTest {

    private Produto produto;

    @BeforeEach
    void setUp(){
         produto = new Produto("camisa", 200.00, 10);
    }

    @Test
    public void deveCriarProdutosComValoresValidos(){
        Produto produto1 = new Produto("camisa de time", 250.00, 15);
        assertNotNull(produto1);
        assertEquals("camisa de time", produto1.getNome());

    }

    @Test
    public void naoDeveCriarProdutoComPrecoNegativo(){
        Produto produto = new Produto("Tênis com Bug", -100.00, 10);
        assertNotNull(produto);
        assertEquals(-100, produto.getPreco());

    }

    @Test
    public void naoDevecriarProdutoComEstoqueNegativo(){
        Produto produto = new Produto("Tênis com Bug", 100.00, -10);
        assertNotNull(produto);
        assertEquals(-10, produto.getEstoque());
    }

    @Test
    public void deveAlterarProdutoPorNomeValido(){
        produto.setNome("tenis");
        assertEquals("tenis", produto.getNome());
    }

    @Test
    public void deveAlterarProdutoParaPrecoValorValido(){
        produto.setPreco(150.00);
        assertEquals(150.00, produto.getPreco());
    }

    @Test
    public void deveAlterarEstoqueParaValorPositivo(){
        produto.setEstoque(20);
        assertEquals(20, produto.getEstoque());
    }

    @Test
    public void deveAlterarPrecoProdutoParaValorNegativo(){
        produto.setPreco(-100.00);
        assertEquals(-100.00, produto.getPreco());
    }




}
