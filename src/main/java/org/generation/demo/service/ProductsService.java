package org.generation.demo.service;

import org.generation.demo.model.Products;
import org.generation.demo.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductsService {

    private final ProductsRepository productsRepository;

    // Inyección de dependencias
    @Autowired
    public ProductsService(ProductsRepository productsRepository) {
        this.productsRepository = productsRepository;
    }

    // Obtener todos los productos
    public List<Products> getAllProducts() {
        return productsRepository.findAll();
    }

    // Obtener producto por ID
    public Products getProductById(Long id) {
        return productsRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("El producto con el id: " + id + " no existe")
        );
    }

    // Crear producto
    public Products addProduct(Products product) {
        return productsRepository.save(product);
    }

    // Actualizar producto
    public Products updateProduct(Long id, Products updatedProduct) {
        Optional<Products> optionalProduct = productsRepository.findById(id);
        if (!optionalProduct.isPresent()) {
            throw new IllegalArgumentException("El producto con el id: " + id + " no existe");
        }

        // Obteniendo el producto de la BD
        Products productoDB = optionalProduct.get();

        if (updatedProduct.getName() != null) {
            productoDB.setName(updatedProduct.getName());
        }
        if (updatedProduct.getDescription() != null) {
            productoDB.setDescription(updatedProduct.getDescription());
        }
        if (updatedProduct.getQuantity() != null) {
            productoDB.setQuantity(updatedProduct.getQuantity());
        }

        return productsRepository.save(productoDB);
    }

    // Eliminar producto
    public Products deleteProductById(Long id) {
        Products tmp = null;
        if (!productsRepository.existsById(id)) {
            return tmp;
        }
        tmp = productsRepository.findById(id).get();
        productsRepository.deleteById(id);
        return tmp;
    }
}

