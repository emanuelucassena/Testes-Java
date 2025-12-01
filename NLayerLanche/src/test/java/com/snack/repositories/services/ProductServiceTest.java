package com.snack.repositories.services;

import com.snack.entities.Product;
import com.snack.services.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir; // Importante!

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {

    private ProductService service;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        service = new ProductService();
        service.filePath = tempDir.toString() + File.separator;
    }

    @Test
    void deveSalvarProdutoComImagemValida() throws Exception {
        Path source = Files.createFile(tempDir.resolve("source.png"));
        Product p = new Product(1, "Coca", 5, source.toString());

        boolean result = service.save(p);

        assertTrue(result);
        assertTrue(Files.exists(tempDir.resolve("1.png")));
    }

    @Test
    void naoDeveSalvarProdutoComImagemInexistente() {
        // Usa um caminho que certamente não existe, independente do SO
        String caminhoInvalido = tempDir.resolve("naoExiste.png").toString();
        Product p = new Product(1, "Coca", 5, caminhoInvalido);

        boolean result = service.save(p);

        assertFalse(result);
    }

    @Test
    void deveAtualizarImagemDoProduto() throws Exception {
        Path imgAntiga = Files.createFile(tempDir.resolve("old.png"));
        Product p = new Product(1, "Coca", 5, imgAntiga.toString());
        service.save(p);

        Path imgNova = Files.createFile(tempDir.resolve("new.png"));
        p.setImage(imgNova.toString());

        service.update(p);

        assertTrue(Files.exists(tempDir.resolve("1.png")));
    }

    @Test
    void deveRemoverProdutoEArquivo() throws Exception {
        Path img = Files.createFile(tempDir.resolve("delete_test.png"));
        Product p = new Product(1, "Coca", 5, img.toString());
        service.save(p);


        assertTrue(Files.exists(tempDir.resolve("1.png")));

        service.remove(1);

        assertNull(service.getImagePathById(1));
        assertFalse(Files.exists(tempDir.resolve("1.png")), "O arquivo físico deveria ter sido deletado");
    }

    @Test
    void deveObterCaminhoDaImagemPorId() throws Exception {
        Path img = Files.createFile(tempDir.resolve("get_test.png"));
        Product p = new Product(1, "Coca", 5, img.toString());
        service.save(p);

        String path = service.getImagePathById(1);

        assertTrue(path.endsWith("1.png"));
    }
}