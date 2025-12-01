package com.snack.repositories;

import com.snack.entities.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class ProductRepositoryTest {

    private ProductRepository repository;

    @BeforeEach
    void FazerConfigurarMassaDeTeste() {
        repository = new ProductRepository();
    }

    @Test
    void ValidarRepositorioIniciadoVazio() {
        assertTrue(repository.getAll().isEmpty());
    }

    @Test
    void TestarAdicionarProdutoNaLista() {
        Product product = new Product(1, "Coca", 5.0f, "img.png");

        repository.append(product);

        assertEquals(1, repository.getAll().size());
        assertEquals("Coca", repository.getAll().get(0).getDescription());
    }

    @Test
    void ValidarRecuperarProdutoPorId() {
        Product product = new Product(1, "Coca", 5f, "img.png");
        repository.append(product);

        Product result = repository.getById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
    }

    @Test
    void ValidarExistenciaDeProdutoPorId() {
        repository.append(new Product(1, "Coca", 5, "a.png"));

        assertTrue(repository.exists(1));
        assertFalse(repository.exists(2));
    }

    @Test
    void TestarRemoverProdutoDaLista() {
        repository.append(new Product(1, "Coca", 5, "a.png"));

        repository.remove(1);

        assertTrue(repository.getAll().isEmpty());
    }

    @Test
    void TratarRemocaoDeProdutoInexistente() {
        repository.append(new Product(1, "Coca", 5, "a.png"));

        repository.remove(2);

        assertEquals(1, repository.getAll().size());
    }

    @Test
    void ValidarAtualizacaoDeProdutoNaLista() {
        repository.append(new Product(1, "Coca", 5, "a.png"));
        Product atualizado = new Product(1, "Guaraná", 6, "novo.png");

        repository.update(1, atualizado);

        Product result = repository.getById(1);
        assertEquals("Guaraná", result.getDescription());
        assertEquals(6, result.getPrice());
    }

    @Test
    void TestarAtualizarProdutoInexistente() {
        repository.append(new Product(1, "Coca", 5, "a.png"));

        assertThrows(Exception.class, () -> repository.update(2, new Product(2, "x", 1, "y")));
    }

    @Test
    void ValidarNaoPermitirAdicionarIdsDuplicados() {
        repository.append(new Product(1, "Coca", 5, "a.png"));

        repository.append(new Product(1, "Guaraná", 6, "b.png"));

        assertEquals(1, repository.getAll().size());
    }

    @Test
    void TestarRecuperarTodosOsProdutos() {
        repository.append(new Product(1, "Coca", 5, "a.png"));
        repository.append(new Product(2, "Guaraná", 6, "b.png"));

        List<Product> produtos = repository.getAll();

        assertEquals(2, produtos.size());
    }
}


