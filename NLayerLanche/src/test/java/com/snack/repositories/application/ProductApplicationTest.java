package com.snack.repositories.application;


import com.snack.applications.ProductApplication;
import com.snack.entities.Product;
import com.snack.repositories.ProductRepository;
import com.snack.services.ProductService;
import org.junit.jupiter.api.*;
import java.nio.file.*;

import static org.junit.jupiter.api.Assertions.*;

public class ProductApplicationTest {

    private ProductRepository repo;
    private ProductService service;
    private ProductApplication app;
    private Path tempDir;

    @BeforeEach
    void FazerConfigurarAmbiente() throws Exception {
        repo = new ProductRepository();

        tempDir = Files.createTempDirectory("imgs");
        service = new ProductService();
        service.filePath = tempDir.toString() + "\\";

        app = new ProductApplication(repo, service);
    }

    @Test
    void ListarTodosOsProdutosDoRepositorio() {
        repo.append(new Product(1, "Coca", 5, "a"));
        repo.append(new Product(2, "Guaraná", 6, "b"));

        assertEquals(2, app.getAll().size());
    }

    @Test
    void ObterProdutoPorIdValido() {
        repo.append(new Product(1, "Coca", 5, "a"));

        assertNotNull(app.getById(1));
    }

    @Test
    void RetornarNuloParaIdInvalido() {
        assertNull(app.getById(999));
    }

    @Test
    void ValidarProdutoExistente() {
        repo.append(new Product(1, "Coca", 5, "a"));

        assertTrue(app.exists(1));
        assertFalse(app.exists(99));
    }

    @Test
    void AdicionarProdutoESalvarImagem() throws Exception {
        Path img = Files.createTempFile("a", ".png");

        Product p = new Product(1, "Coca", 5, img.toString());
        app.append(p);

        assertTrue(Files.exists(tempDir.resolve("1.png")));
    }

    @Test
    void RemoverProdutoEExcluirImagem() throws Exception {
        Path img = Files.createTempFile("a", ".png");

        Product p = new Product(1, "Coca", 5, img.toString());
        app.append(p);

        app.remove(1);

        assertNull(service.getImagePathById(1));
    }

    @Test
    void NaoAlterarAoTentarRemoverIdInexistente() {
        repo.append(new Product(1, "Coca", 5, "a"));

        app.remove(999);

        assertEquals(1, repo.getAll().size());
    }

    @Test
    void AtualizarProdutoETrocarImagem() throws Exception {
        Path img1 = Files.createTempFile("old", ".png");
        Product p = new Product(1, "Coca", 5, img1.toString());
        app.append(p);

        Path img2 = Files.createTempFile("new", ".png");
        p.setImage(img2.toString());
        app.update(1, p);

        assertTrue(Files.exists(tempDir.resolve("1.png")));
    }
}
