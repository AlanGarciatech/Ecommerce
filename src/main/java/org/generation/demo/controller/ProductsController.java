package org.generation.demo.controller;

import org.generation.demo.model.Products;
import org.generation.demo.service.ProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/products") // http://localhost:8080/api/products
public class ProductsController {

    private final ProductsService productsService;

    @Autowired
    public ProductsController(ProductsService productsService) {
        this.productsService = productsService;
    }

    // GET - Obtener todos los productos
    @GetMapping // http://localhost:8080/api/products
    public List<Products> getAllProducts() {
        return productsService.getAllProducts();
    }

    // GET - Obtener producto por ID
    @GetMapping(path = "{productId}") // http://localhost:8080/api/products/2
    public Products getProductById(@PathVariable("productId") Long id) {
        return productsService.getProductById(id);
    }

    // POST - Crear nuevo producto
    @PostMapping // http://localhost:8080/api/products
    public Products addProduct(@RequestBody Products product) {
        return productsService.addProduct(product);
    }

    // DELETE - Eliminar producto por ID
    @DeleteMapping(path = "{productId}") // http://localhost:8080/api/products/2
    public Products deleteProductById(@PathVariable("productId") Long id) {
        return productsService.deleteProductById(id);
    }

    // PUT - Actualizar producto
    @PutMapping(path = "{productId}") // http://localhost:8080/api/products/2
    public Products updateProduct(@PathVariable("productId") Long id, @RequestBody Products product) {
        return productsService.updateProduct(id, product);
    }
}