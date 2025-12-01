package com.snack.repositories.facade;


import com.snack.applications.ProductApplication;
import com.snack.entities.Product;
import com.snack.facade.ProductFacade;
import com.snack.repositories.ProductRepository;
import com.snack.services.ProductService;
import org.junit.jupiter.api.*;

import java.nio.file.*;

import static org.junit.jupiter.api.Assertions.*;

public class ProductFacadeTest {

    private ProductFacade facade;

    @BeforeEach
    void FazerConfigurarAmbiente() throws Exception {
        ProductRepository repo = new ProductRepository();

        Path dir = Files.createTempDirectory("imgs");
        ProductService service = new ProductService();
        service.filePath = dir.toString() + "\\";

        ProductApplication app = new ProductApplication(repo, service);
        facade = new ProductFacade(app);
    }

    @Test
    void ValidarGetAll() {
        facade.append(new Product(1, "Coca", 5, "a"));
        facade.append(new Product(2, "Guaraná", 6, "b"));

        assertEquals(2, facade.getAll().size());
    }

    @Test
    void ValidarGetById() {
        facade.append(new Product(1, "Coca", 5, "a"));

        assertNotNull(facade.getById(1));
    }

    @Test
    void ValidarExists() {
        facade.append(new Product(1, "Coca", 5, "a"));

        assertTrue(facade.exists(1));
        assertFalse(facade.exists(99));
    }

    @Test
    void ValidarAppend() {
        facade.append(new Product(1, "Coca", 5, "a"));

        assertEquals(1, facade.getAll().size());
    }

    @Test
    void ValidarRemove() {
        facade.append(new Product(1, "Coca", 5, "a"));
        facade.remove(1);

        assertTrue(facade.getAll().isEmpty());
    }
}
